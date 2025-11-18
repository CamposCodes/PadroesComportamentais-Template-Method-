// ExportadorDados.java
package padroescomportamentais.TemplateMethod;

public abstract class ExportadorDados {

    private String[][] dados;
    private String[] cabecalhos;

    public String[][] getDados() {
        return dados;
    }

    public void setDados(String[][] dados) {
        this.dados = dados;
    }

    public String[] getCabecalhos() {
        return cabecalhos;
    }

    public void setCabecalhos(String[] cabecalhos) {
        this.cabecalhos = cabecalhos;
    }

    // Template Method - define o fluxo padrão
    public final String exportar() {
        buscarDados();
        String tabela = montarTabela();
        String saida = formatarSaida(tabela);
        return realizarExportacao(saida);
    }

    protected void buscarDados() {
        // Dados já definidos via setters
    }

    protected String montarTabela() {
        StringBuilder tabela = new StringBuilder();

        // Adiciona cabeçalhos
        if (cabecalhos != null && cabecalhos.length > 0) {
            for (int i = 0; i < cabecalhos.length; i++) {
                tabela.append(cabecalhos[i]);
                if (i < cabecalhos.length - 1) {
                    tabela.append("|");
                }
            }
            tabela.append("\n");
        }

        // Adiciona dados
        if (dados != null) {
            for (String[] linha : dados) {
                for (int i = 0; i < linha.length; i++) {
                    tabela.append(linha[i]);
                    if (i < linha.length - 1) {
                        tabela.append("|");
                    }
                }
                tabela.append("\n");
            }
        }

        return tabela.toString();
    }

    protected String formatarSaida(String tabela) {
        return tabela;
    }

    // Método abstrato - subclasses definem a exportação
    protected abstract String realizarExportacao(String saida);
}
