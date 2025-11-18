// ExportadorCSVTest.java
package padroescomportamentais.TemplateMethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExportadorCSVTest {

    @Test
    void deveExportarCSVComCabecalho() {
        ExportadorCSV exportador = new ExportadorCSV();
        exportador.setCabecalhos(new String[]{"Nome", "Idade", "Cidade"});
        exportador.setDados(new String[][]{
                {"João", "25", "São Paulo"},
                {"Maria", "30", "Rio de Janeiro"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("CSV:"));
        assertTrue(resultado.contains("Nome,Idade,Cidade"));
        assertTrue(resultado.contains("João,25,São Paulo"));
        assertTrue(resultado.contains("Maria,30,Rio de Janeiro"));
    }

    @Test
    void deveExportarCSVSemCabecalho() {
        ExportadorCSV exportador = new ExportadorCSV();
        exportador.setDados(new String[][]{
                {"Produto1", "100"},
                {"Produto2", "200"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("CSV:"));
        assertTrue(resultado.contains("Produto1,100"));
        assertTrue(resultado.contains("Produto2,200"));
    }

    @Test
    void deveExportarCSVComUmaLinha() {
        ExportadorCSV exportador = new ExportadorCSV();
        exportador.setCabecalhos(new String[]{"ID", "Nome"});
        exportador.setDados(new String[][]{
                {"1", "Teste"}
        });
        
        String resultado = exportador.exportar();
        assertEquals("CSV:\nID,Nome\n1,Teste\n", resultado);
    }
}
