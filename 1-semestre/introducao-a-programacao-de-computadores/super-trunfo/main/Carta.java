import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Carta {
    String nome;
    String codigo;
    String cidade;
    char letra;
    int populacao;
    int pontosTuristicos;
    double area;
    double pib;

    Carta(String nome, String codigo, String cidade, char letra, int populacao, int pontosTuristicos, double area,
            double pib) {
        this.nome = nome;
        this.codigo = codigo;
        this.cidade = cidade;
        this.letra = letra;
        this.populacao = populacao;
        this.pontosTuristicos = pontosTuristicos;
        this.area = area;
        this.pib = pib;
    }

    // Método construtor criado para declarar o nome automaticamente no Main
    Carta(String nome) {
        this.nome = nome;
    }

    Carta() {
    }

    public void cadastroCarta() throws NumberFormatException, IOException {
        // Criação de um objeto para entrada de dados
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

        System.out.printf("// %s //%n", nome);

        this.letra = lerTexto(entrada, "Uma letra de 'A' a 'H':").charAt(0); // Extrai o primeiro caractere da String
        this.codigo = lerTexto(entrada, "A letra do estado seguida de um número de 01 a 04:");
        this.cidade = lerTexto(entrada, "Digite o nome da cidade:");
        this.populacao = Integer.parseInt(lerTexto(entrada, "Digite a população:"));
        this.area = Double.parseDouble(lerTexto(entrada, "Digite a área:"));
        this.pib = Double.parseDouble(lerTexto(entrada, "Digite o PIB:"));
        this.pontosTuristicos = Integer.parseInt(lerTexto(entrada, "Digite o número de pontos turísticos:"));
    }

    private String lerTexto(BufferedReader entrada, String mensagem) throws IOException {
        System.out.println(mensagem);
        return entrada.readLine();
    }

    public void imprimir() {
        System.out.printf("// %s //%n", nome);
        System.out.printf("Letra: %c%nCódigo: %s%nCidade: %s%nPopulação: %d%nÁrea: %f%nPIB: %f%nPontos Turísticos: %d%n",
                letra, codigo, cidade, populacao, area, pib, pontosTuristicos);

        System.out.printf("Densidade Populacional: %.2f%nPIB per Capita: %.2f%n", densidadePopulacional(), perCapita());
    }

    public double densidadePopulacional() {
        return populacao / area;
    }

    public double perCapita() {
        return pib / populacao;
    }

    public double superPoder() {
        return (populacao + area + pontosTuristicos + pib) + perCapita() + (1.0f + densidadePopulacional());
    }
}
