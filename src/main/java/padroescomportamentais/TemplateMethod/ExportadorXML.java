// ExportadorXML.java
package padroescomportamentais.TemplateMethod;

public class ExportadorXML extends ExportadorDados {

    @Override
    protected String formatarSaida(String tabela) {
        StringBuilder xml = new StringBuilder();
        xml.append("<dados>\n");

        String[] linhas = tabela.split("\n");
        if (linhas.length > 1) {
            String[] cabecalhos = linhas[0].split("\\|");

            for (int i = 1; i < linhas.length; i++) {
                String[] valores = linhas[i].split("\\|");
                xml.append("  <registro>\n");

                for (int j = 0; j < cabecalhos.length && j < valores.length; j++) {
                    xml.append("    <").append(cabecalhos[j]).append(">")
                            .append(valores[j])
                            .append("</").append(cabecalhos[j]).append(">\n");
                }

                xml.append("  </registro>\n");
            }
        }

        xml.append("</dados>");
        return xml.toString();
    }

    @Override
    protected String realizarExportacao(String saida) {
        return "XML:\n" + saida;
    }
}
