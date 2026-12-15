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

        System.out.println("Uma letra de 'A' a 'H':");
        this.letra = entrada.readLine().charAt(0); // Extrai o primeiro caractere da String

        System.out.println("A letra do estado seguida de um número de 01 a 04:");
        this.codigo = entrada.readLine();

        System.out.println("Digite o nome da cidade:");
        this.cidade = entrada.readLine();

        System.out.println("Digite a população:");
        this.populacao = Integer.parseInt(entrada.readLine());

        System.out.println("Digite a área:");
        this.area = Double.parseDouble(entrada.readLine());

        System.out.println("Digite o PIB:");
        this.pib = Double.parseDouble(entrada.readLine());

        System.out.println("Digite o número de pontos turísticos:");
        this.pontosTuristicos = Integer.parseInt(entrada.readLine());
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
