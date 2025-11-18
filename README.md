# Template Method — Sistema de Exportação de Dados

<p align="center">
  <a href="https://www.ufjf.br/" rel="noopener">
    <img width=261 height=148 src="https://upload.wikimedia.org/wikipedia/commons/thumb/7/71/Logo_da_UFJF.png/640px-Logo_da_UFJF.png" alt="Logo UFJF">
  </a>
</p>

<h3 align="center">DCC078-2025.3-A — Aspectos Avançados em Engenharia de Software (UFJF/ICE)</h3>

---

## 📝 Sumário
- [Sobre](#sobre)
- [Diagrama Nível de Projeto](#diagrama)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Exemplo de Uso](#exemplo)
- [Como Executar e Testes](#testes)
- [Autor](#autor)

## 🧐 Sobre <a name="sobre"></a>
> **Disciplina:** DCC078 – Aspectos Avançados em Engenharia de Software   </br>
> **Projeto:** Sistema de Exportação de Dados - Template Method   </br>
> **Docente:** Prof. Marco Antônio Pereira Araújo  </br>
> **Data de entrega:** 18/11/2025   </br>
> **Aluno:** [Gabriel Campos Lima Alves](#autor)  </br>

### Padrão Template Method
Implementação do padrão **Template Method** para exportação de dados em diferentes formatos.
O **Template Method** é um padrão comportamental que define o esqueleto de um algoritmo em uma classe base, permitindo que subclasses redefinam etapas específicas sem alterar a estrutura geral, demonstrando:
- Definição de um fluxo padrão de exportação em uma classe abstrata
- Algoritmo de exportação com etapas fixas e variáveis
- Flexibilidade para adicionar novos formatos de exportação (CSV, JSON, XML, HTML)
- Reutilização de código comum entre diferentes exportadores
- Inversão de controle: a classe base chama os métodos das subclasses
- Garantia de que todas as exportações seguem o mesmo fluxo

## 📐 Diagrama de Classe <a name="diagrama"></a>
O diagrama abaixo representa a arquitetura do projeto, destacando a aplicação do padrão **Template Method** no sistema de exportação de dados:

<p align="center">
  <img src="./TemplateMethod.png" alt="Diagrama de Classe - Template Method" width="800"/>
</p>


## 🚀 Funcionalidades <a name="funcionalidades"></a>
### Sistema de Exportação de Dados Implementado
- **ExportadorDados**: Classe abstrata que define o template method `exportar()`
- **ExportadorCSV**: Implementação para exportação em formato CSV
- **ExportadorJSON**: Implementação para exportação em formato JSON
- **ExportadorXML**: Implementação para exportação em formato XML
- **ExportadorHTML**: Implementação para exportação em formato HTML (tabela)

### Recursos
- ✅ Template Method `exportar()` define o fluxo padrão de exportação
- ✅ Cada formato implementa sua própria formatação de saída
- ✅ Método `montarTabela()` reutilizado por todas as subclasses
- ✅ Método abstrato `realizarExportacao()` implementado pelas subclasses
- ✅ Hook method `formatarSaida()` permite customização da formatação
- ✅ Suporte a dados tabulares com cabeçalhos
- ✅ Fácil extensão para adicionar novos formatos de exportação
- ✅ Cobertura completa de testes com JUnit 5

##  Tecnologias <a name="tecnologias"></a>
- **Java 11+**
- **JUnit 5** - Framework de testes
- **Maven** - Gerenciamento de dependências
- **Git** - Controle de versão


## 📊 Exemplo de Uso <a name="exemplo"></a>
```java
// Exportando para CSV
ExportadorCSV exportadorCSV = new ExportadorCSV();
exportadorCSV.setCabecalhos(new String[]{"Nome", "Idade", "Cidade"});
exportadorCSV.setDados(new String[][]{
    {"João", "25", "São Paulo"},
    {"Maria", "30", "Rio de Janeiro"}
});
String resultadoCSV = exportadorCSV.exportar();
System.out.println(resultadoCSV);
// Output:
// CSV:
// Nome,Idade,Cidade
// João,25,São Paulo
// Maria,30,Rio de Janeiro

// Exportando para JSON
ExportadorJSON exportadorJSON = new ExportadorJSON();
exportadorJSON.setCabecalhos(new String[]{"Nome", "Idade"});
exportadorJSON.setDados(new String[][]{
    {"João", "25"},
    {"Maria", "30"}
});
String resultadoJSON = exportadorJSON.exportar();
System.out.println(resultadoJSON);
// Output:
// JSON:
// [
//   {
//     "Nome": "João",
//     "Idade": "25"
//   },
//   {
//     "Nome": "Maria",
//     "Idade": "30"
//   }
// ]

// Exportando para XML
ExportadorXML exportadorXML = new ExportadorXML();
exportadorXML.setCabecalhos(new String[]{"Produto", "Preco"});
exportadorXML.setDados(new String[][]{
    {"Notebook", "3000"}
});
String resultadoXML = exportadorXML.exportar();
System.out.println(resultadoXML);
// Output:
// XML:
// <dados>
//   <registro>
//     <Produto>Notebook</Produto>
//     <Preco>3000</Preco>
//   </registro>
// </dados>

// Exportando para HTML
ExportadorHTML exportadorHTML = new ExportadorHTML();
exportadorHTML.setCabecalhos(new String[]{"ID", "Nome"});
exportadorHTML.setDados(new String[][]{
    {"1", "Carlos"}
});
String resultadoHTML = exportadorHTML.exportar();
System.out.println(resultadoHTML);
// Output:
// HTML:
// <table>
//   <thead>
//     <tr>
//       <th>ID</th>
//       <th>Nome</th>
//     </tr>
//   </thead>
//   <tbody>
//     <tr>
//       <td>1</td>
//       <td>Carlos</td>
//     </tr>
//   </tbody>
// </table>
```

## 🧪 Como Executar e Testes <a name="testes"></a>
### Cobertura de Testes
- ✅ **Testes de Exportação CSV**: Validam formatação com vírgula e múltiplas linhas
- ✅ **Testes de Exportação JSON**: Verificam estrutura de objetos e arrays
- ✅ **Testes de Exportação XML**: Confirmam tags e hierarquia XML
- ✅ **Testes de Exportação HTML**: Validam estrutura de tabela HTML
- ✅ **Testes com Cabeçalhos**: Verificam exportação com e sem cabeçalhos
- ✅ **Testes com Uma Linha**: Testam casos extremos de dados mínimos
- ✅ **Testes com Múltiplas Colunas**: Validam exportação de dados complexos

### Pré-requisitos
- Java 11 ou superior
- Maven 3.6+

### Comandos
```bash
# Compilar o projeto
mvn clean compile

# Executar testes
mvn test

# Executar teste específico
mvn test -Dtest=ExportadorCSVTest#deveExportarCSVComCabecalho

# Empacotar
mvn package
```

## 👨‍💻 Autor <a name="autor"></a>
**Gabriel Campos Lima Alves**
Matrícula: 202176005
Email: campos.gabriel@estudante.ufjf.br
GitHub: [@CamposCodes](https://github.com/CamposCodes)

---

*Projeto de uso acadêmico exclusivo para a disciplina DCC078 - UFJF*
