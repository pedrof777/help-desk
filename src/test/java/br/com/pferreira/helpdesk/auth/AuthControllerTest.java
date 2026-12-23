package br.com.pferreira.helpdesk.auth;

import br.com.pferreira.helpdesk.TestcontainersConfiguration;
import br.com.pferreira.helpdesk.usuario.Usuario;
import br.com.pferreira.helpdesk.usuario.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * @author Pedro Ferreira
 */

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@Transactional
class AuthControllerTest {

  @Autowired
  MockMvc mockMvc;
  @Autowired
  UsuarioRepository usuarioRepository;
  @Autowired
  PasswordEncoder passwordEncoder;

  @Test
  void loginCorretoDevolveToken() throws Exception{
    usuarioRepository.save(
            new Usuario("ana@teste.com", passwordEncoder.encode("123456"), "ADMIN"));

    mockMvc.perform(post("/auth/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                    {"email": "ana@teste.com", "senha": "123456"}
                    """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.token").isNotEmpty());
  }

  @Test
  void senhaErradaRetorna401() throws Exception{
    usuarioRepository.save(
            new Usuario("ana@teste.com", passwordEncoder.encode("123456"), "ADMIN"));

    mockMvc.perform(post("/auth/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                    {"email": "ana@teste.com", "senha": "1234567"}
                    """))
            .andExpect(status().isUnauthorized());
  }

  @Test
  void semTokenRetorna401() throws Exception {
    mockMvc.perform(get("/tickets"))
            .andExpect(status().isUnauthorized());
  }

  @Test
  void liberaCorsParaOAngular() throws Exception {
    mockMvc.perform(options("/tickets")
                .header("Origin", "http://localhost:4200")
                .header("Access-Control-Request-Method", "GET")
                .header("Access-Control-Request-Headers", "Authorization"))
            .andExpect(status().isOk())
            .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:4200"));

  }



}
