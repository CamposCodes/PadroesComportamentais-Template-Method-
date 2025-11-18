// ExportadorJSONTest.java
package padroescomportamentais.TemplateMethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExportadorJSONTest {

    @Test
    void deveExportarJSON() {
        ExportadorJSON exportador = new ExportadorJSON();
        exportador.setCabecalhos(new String[]{"Nome", "Idade"});
        exportador.setDados(new String[][]{
                {"João", "25"},
                {"Maria", "30"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("JSON:"));
        assertTrue(resultado.contains("\"Nome\": \"João\""));
        assertTrue(resultado.contains("\"Idade\": \"25\""));
        assertTrue(resultado.contains("\"Nome\": \"Maria\""));
        assertTrue(resultado.contains("\"Idade\": \"30\""));
    }

    @Test
    void deveExportarJSONComUmRegistro() {
        ExportadorJSON exportador = new ExportadorJSON();
        exportador.setCabecalhos(new String[]{"ID", "Descricao"});
        exportador.setDados(new String[][]{
                {"1", "Produto"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("JSON:"));
        assertTrue(resultado.contains("\"ID\": \"1\""));
        assertTrue(resultado.contains("\"Descricao\": \"Produto\""));
    }

    @Test
    void deveExportarJSONComMultiplosCampos() {
        ExportadorJSON exportador = new ExportadorJSON();
        exportador.setCabecalhos(new String[]{"Nome", "Email", "Telefone", "Cidade"});
        exportador.setDados(new String[][]{
                {"Ana", "ana@email.com", "1234-5678", "Brasília"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("\"Nome\": \"Ana\""));
        assertTrue(resultado.contains("\"Email\": \"ana@email.com\""));
        assertTrue(resultado.contains("\"Telefone\": \"1234-5678\""));
        assertTrue(resultado.contains("\"Cidade\": \"Brasília\""));
    }
}
