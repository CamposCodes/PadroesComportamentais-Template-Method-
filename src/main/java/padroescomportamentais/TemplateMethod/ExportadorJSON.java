// ExportadorJSON.java
package padroescomportamentais.TemplateMethod;

public class ExportadorJSON extends ExportadorDados {

    @Override
    protected String formatarSaida(String tabela) {
        StringBuilder json = new StringBuilder();
        json.append("[\n");

        String[] linhas = tabela.split("\n");
        if (linhas.length > 1) {
            String[] cabecalhos = linhas[0].split("\\|");

            for (int i = 1; i < linhas.length; i++) {
                String[] valores = linhas[i].split("\\|");
                json.append("  {\n");

                for (int j = 0; j < cabecalhos.length && j < valores.length; j++) {
                    json.append("    \"").append(cabecalhos[j]).append("\": \"")
                            .append(valores[j]).append("\"");
                    if (j < cabecalhos.length - 1 && j < valores.length - 1) {
                        json.append(",");
                    }
                    json.append("\n");
                }

                json.append("  }");
                if (i < linhas.length - 1) {
                    json.append(",");
                }
                json.append("\n");
            }
        }

        json.append("]");
        return json.toString();
    }

    @Override
    protected String realizarExportacao(String saida) {
        return "JSON:\n" + saida;
    }
}
