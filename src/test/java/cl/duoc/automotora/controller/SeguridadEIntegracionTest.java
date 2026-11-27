package cl.duoc.automotora.controller;
import cl.duoc.automotora.dto.LoginRequest; import cl.duoc.automotora.dto.ProductoRequest; import cl.duoc.automotora.dto.RefreshRequest; import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc; import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType; import org.springframework.test.context.ActiveProfiles; import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*; import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test")
class SeguridadEIntegracionTest {
    @Autowired MockMvc mvc; @Autowired ObjectMapper mapper;
    private String login(String correo, String pass, String campo) throws Exception {
        String body = mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(new LoginRequest(correo, pass))))
            .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        return mapper.readTree(body).get(campo).asText();
    }
    @Test void loginYProteccion401() throws Exception {
        mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(new LoginRequest("admin@duoc.cl", "admin123"))))
            .andExpect(status().isOk()).andExpect(jsonPath("$.token").isNotEmpty()).andExpect(jsonPath("$.refreshToken").isNotEmpty());
        mvc.perform(get("/api/v1/usuarios")).andExpect(status().isUnauthorized());
    }
    @Test void credencialesInvalidasDan401() throws Exception {
        mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(new LoginRequest("admin@duoc.cl", "incorrecta"))))
            .andExpect(status().isUnauthorized());
    }
    @Test void catalogoEsPublico() throws Exception {
        mvc.perform(get("/api/v1/productos")).andExpect(status().isOk());
    }
    @Test void vendedorVeBoletasPeroNoCreaProductos() throws Exception {
        String t = login("vendedor@duoc.cl", "vendedor123", "token");
        mvc.perform(get("/api/v1/boletas").header("Authorization", "Bearer " + t)).andExpect(status().isOk());
        mvc.perform(get("/api/v1/usuarios").header("Authorization", "Bearer " + t)).andExpect(status().isForbidden());
        mvc.perform(post("/api/v1/productos").header("Authorization", "Bearer " + t).contentType(MediaType.APPLICATION_JSON)
            .content(mapper.writeValueAsString(new ProductoRequest("Auto de prueba", "desc", 1000L, null, 1, null, 1L)))).andExpect(status().isForbidden());
    }
    @Test void clienteNoAccedeAUsuariosNiModificaCatalogo() throws Exception {
        String t = login("cliente@duoc.cl", "cliente123", "token");
        mvc.perform(get("/api/v1/usuarios").header("Authorization", "Bearer " + t)).andExpect(status().isForbidden());
        mvc.perform(delete("/api/v1/productos/1").header("Authorization", "Bearer " + t)).andExpect(status().isForbidden());
    }
    @Test void adminAccedeATodo() throws Exception {
        String t = login("admin@duoc.cl", "admin123", "token");
        mvc.perform(get("/api/v1/usuarios").header("Authorization", "Bearer " + t)).andExpect(status().isOk());
    }
    @Test void refreshEntregaNuevoParDeTokens() throws Exception {
        String refresh = login("admin@duoc.cl", "admin123", "refreshToken");
        mvc.perform(post("/api/v1/auth/refresh").contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(new RefreshRequest(refresh))))
            .andExpect(status().isOk()).andExpect(jsonPath("$.token").isNotEmpty());
    }
    @Test void refreshTokenNoSirveComoAccessToken() throws Exception {
        String refresh = login("admin@duoc.cl", "admin123", "refreshToken");
        mvc.perform(get("/api/v1/usuarios/me").header("Authorization", "Bearer " + refresh)).andExpect(status().isUnauthorized());
    }
    @Test void refreshConTokenInvalidoDa401() throws Exception {
        mvc.perform(post("/api/v1/auth/refresh").contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(new RefreshRequest("token.falso.xyz"))))
            .andExpect(status().isUnauthorized());
    }
}
