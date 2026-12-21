package br.com.pferreira.helpdesk.ticket;

import br.com.pferreira.helpdesk.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


/**
 * @author Pedro Ferreira
 */

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class TicketControllerTest {

  @Autowired
  MockMvc mockMvc;

  @Test
  void criarTicketERetornar201ComSlaCalculado() throws Exception {
    mockMvc.perform(post("/tickets")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                    {"titulo": "Erro no login", "prioridade": "CRITICA"}
                    """))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").isNumber())
            .andExpect(jsonPath("$.status").value("ABERTO"))
            .andExpect(jsonPath("$.prazoSla").exists());
  }

  @Test
  void tituloVazioRetornar400() throws Exception {

    mockMvc.perform(post("/tickets")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                    {"titulo": "", "prioridade": "ALTA"}
                    """))
            .andExpect(status().isBadRequest());
  }
}
