// ExportadorHTMLTest.java
package padroescomportamentais.TemplateMethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExportadorHTMLTest {

    @Test
    void deveExportarHTML() {
        ExportadorHTML exportador = new ExportadorHTML();
        exportador.setCabecalhos(new String[]{"Nome", "Idade"});
        exportador.setDados(new String[][]{
                {"João", "25"},
                {"Maria", "30"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("HTML:"));
        assertTrue(resultado.contains("<table>"));
        assertTrue(resultado.contains("<thead>"));
        assertTrue(resultado.contains("<th>Nome</th>"));
        assertTrue(resultado.contains("<th>Idade</th>"));
        assertTrue(resultado.contains("<tbody>"));
        assertTrue(resultado.contains("<td>João</td>"));
        assertTrue(resultado.contains("<td>25</td>"));
        assertTrue(resultado.contains("<td>Maria</td>"));
        assertTrue(resultado.contains("<td>30</td>"));
        assertTrue(resultado.contains("</table>"));
    }

    @Test
    void deveExportarHTMLComUmaLinha() {
        ExportadorHTML exportador = new ExportadorHTML();
        exportador.setCabecalhos(new String[]{"Produto"});
        exportador.setDados(new String[][]{
                {"Mouse"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("<th>Produto</th>"));
        assertTrue(resultado.contains("<td>Mouse</td>"));
    }

    @Test
    void deveExportarHTMLComVariasColunas() {
        ExportadorHTML exportador = new ExportadorHTML();
        exportador.setCabecalhos(new String[]{"ID", "Nome", "Email", "Cargo"});
        exportador.setDados(new String[][]{
                {"1", "Carlos", "carlos@email.com", "Gerente"},
                {"2", "Ana", "ana@email.com", "Analista"}
        });
        
        String resultado = exportador.exportar();
        assertTrue(resultado.contains("<th>ID</th>"));
        assertTrue(resultado.contains("<th>Nome</th>"));
        assertTrue(resultado.contains("<th>Email</th>"));
        assertTrue(resultado.contains("<th>Cargo</th>"));
        assertTrue(resultado.contains("<td>1</td>"));
        assertTrue(resultado.contains("<td>Carlos</td>"));
        assertTrue(resultado.contains("<td>carlos@email.com</td>"));
        assertTrue(resultado.contains("<td>Gerente</td>"));
    }
}
