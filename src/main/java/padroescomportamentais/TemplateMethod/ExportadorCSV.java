// ExportadorCSV.java
package padroescomportamentais.TemplateMethod;

public class ExportadorCSV extends ExportadorDados {

    @Override
    protected String formatarSaida(String tabela) {
        // Converte separador | para vírgula
        return tabela.replace("|", ",");
    }

    @Override
    protected String realizarExportacao(String saida) {
        return "CSV:\n" + saida;
    }
}
