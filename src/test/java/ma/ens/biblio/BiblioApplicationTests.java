package ma.ens.biblio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BiblioApplicationTests {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldRenderDashboardBooksAuthorsAndLoans() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Taux de Retard")));

        mockMvc.perform(get("/livres?categorie=Architecture"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Clean Code")));

        mockMvc.perform(get("/auteurs"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Robert C. Martin")));

        mockMvc.perform(get("/emprunts?statut=EN_RETARD"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("EN_RETARD")));
    }
}
