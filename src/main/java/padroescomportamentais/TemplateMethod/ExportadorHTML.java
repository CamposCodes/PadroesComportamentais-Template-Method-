// ExportadorHTML.java
package padroescomportamentais.TemplateMethod;

public class ExportadorHTML extends ExportadorDados {

    @Override
    protected String formatarSaida(String tabela) {
        StringBuilder html = new StringBuilder();
        html.append("<table>\n");

        String[] linhas = tabela.split("\n");

        // Cabeçalho
        if (linhas.length > 0) {
            String[] cabecalhos = linhas[0].split("\\|");
            html.append("  <thead>\n    <tr>\n");
            for (String cabecalho : cabecalhos) {
                html.append("      <th>").append(cabecalho).append("</th>\n");
            }
            html.append("    </tr>\n  </thead>\n");
        }

        // Dados
        if (linhas.length > 1) {
            html.append("  <tbody>\n");
            for (int i = 1; i < linhas.length; i++) {
                String[] valores = linhas[i].split("\\|");
                html.append("    <tr>\n");
                for (String valor : valores) {
                    html.append("      <td>").append(valor).append("</td>\n");
                }
                html.append("    </tr>\n");
            }
            html.append("  </tbody>\n");
        }

        html.append("</table>");
        return html.toString();
    }

    @Override
    protected String realizarExportacao(String saida) {
        return "HTML:\n" + saida;
    }
}
