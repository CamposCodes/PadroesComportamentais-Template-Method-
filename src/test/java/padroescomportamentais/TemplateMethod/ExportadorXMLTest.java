// ExportadorXMLTest.java
package padroescomportamentais.TemplateMethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExportadorXMLTest {

    @Test
    void deveExportarXML() {
        ExportadorXML exportador = new ExportadorXML();
        exportador.setCabecalhos(new String[]{"Nome", "Idade"});
        exportador.setDados(new String[][]{
                {"João", "25"},
                {"Maria", "30"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("XML:"));
        assertTrue(resultado.contains("<dados>"));
        assertTrue(resultado.contains("<registro>"));
        assertTrue(resultado.contains("<Nome>João</Nome>"));
        assertTrue(resultado.contains("<Idade>25</Idade>"));
        assertTrue(resultado.contains("<Nome>Maria</Nome>"));
        assertTrue(resultado.contains("<Idade>30</Idade>"));
        assertTrue(resultado.contains("</dados>"));
    }

    @Test
    void deveExportarXMLComUmRegistro() {
        ExportadorXML exportador = new ExportadorXML();
        exportador.setCabecalhos(new String[]{"Produto", "Preco"});
        exportador.setDados(new String[][]{
                {"Notebook", "3000"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("<Produto>Notebook</Produto>"));
        assertTrue(resultado.contains("<Preco>3000</Preco>"));
    }

    @Test
    void deveExportarXMLComMultiplosRegistros() {
        ExportadorXML exportador = new ExportadorXML();
        exportador.setCabecalhos(new String[]{"ID", "Status"});
        exportador.setDados(new String[][]{
                {"1", "Ativo"},
                {"2", "Inativo"},
                {"3", "Pendente"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("<ID>1</ID>"));
        assertTrue(resultado.contains("<Status>Ativo</Status>"));
        assertTrue(resultado.contains("<ID>2</ID>"));
        assertTrue(resultado.contains("<Status>Inativo</Status>"));
        assertTrue(resultado.contains("<ID>3</ID>"));
        assertTrue(resultado.contains("<Status>Pendente</Status>"));
    }
}
