package br.com.pferreira.helpdesk.ticket;

import br.com.pferreira.helpdesk.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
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

  @Test
  void listaTicketFiltrandoPorStatus() throws Exception {
    mockMvc.perform(post("/tickets")
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                    {"titulo": "Ticket para listar", "prioridade": "MEDIA"}
                    """))
            .andExpect(status().isCreated());

    mockMvc.perform(get("/tickets").param("status", "ABERTO"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$[0].status").value("ABERTO"));
  }

  @Test
  void filtroPorStatusSemResultadoRetornaListaVazia() throws Exception {
    mockMvc.perform(get("/tickets").param("status", "RESOLVIDO"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isEmpty());

  }

  @Test
  void statusInvalidoRetorna400() throws Exception {
    mockMvc.perform(get("/tickets").param("status", "BANANA"))
            .andExpect(status().isBadRequest());
  }

  @Test
  void mudaStatusDeAbertoParaEmAtendimento() throws Exception {
    long id = criarTicket();

    mockMvc.perform(patch("/tickets/{id}/status", id)
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                    {"status": "EM_ATENDIMENTO"}
                    """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("EM_ATENDIMENTO"));
  }

  @Test
  void naoPodePularDeAbertoParaResolvido() throws Exception {
    long id = criarTicket();

    mockMvc.perform(patch("/tickets/{id}/status", id)
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                    {"status": "RESOLVIDO"}
                    """))
            .andExpect(status().isConflict());
  }

  @Test
  void ticketInexistenteRetorna404() throws Exception {
    mockMvc.perform(patch("/ticket/{id}/status", 999999)
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                    {"status": "EM_ATENDIMENTO"}
                    """))
            .andExpect(status().isNotFound());
  }

  @Test
  void filtroRetornaSomenteTicketDoStatusPedido() throws Exception {
    criarTicket();

    mockMvc.perform(get("/tickets").param("status", "RESOLVIDO"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[?(@.status != 'RESOLVIDO')]").isEmpty());
  }


  private long criarTicket()  throws Exception {
    String json = mockMvc.perform(post("/tickets")
            .contentType(MediaType.APPLICATION_JSON)
            .content("""
                    {"titulo": "Erro no login", "prioridade": "ALTA"}
                    """))
            .andExpect(status().isCreated())
            .andReturn().getResponse().getContentAsString();
    return com.jayway.jsonpath.JsonPath.parse(json).read("$.id", Long.class);
  }
}
