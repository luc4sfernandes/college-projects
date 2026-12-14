import java.util.Scanner;

public class Carta {
    String codigo;
    String cidade;
    char letra;
    int populacao;
    int pontosTuristicos;
    double area;
    double pib;

    Carta(String codigo, String cidade, char letra, int populacao, int pontosTuristicos, double area, double pib){
        this.codigo = codigo;
        this.cidade = cidade;
        this.letra = letra;
        this.populacao = populacao;
        this.pontosTuristicos = pontosTuristicos;
        this.area = area;
        this.pib = pib;
    }

    Carta(){

    }

    public void cadastroCarta(){
        // Criação de um objeto para entrada de dados
        Scanner entrada = new Scanner(System.in);

        System.out.println("Uma letra de 'A' a 'H': ");
        this.letra = entrada.next().charAt(0); // Extrai primeiro caractere da String

        entrada.nextLine(); // <-- LIMPA O BUFFER (consome o "\n" que sobrou
        
        System.out.println("A letra do estado seguida de um número de 01 a 04: ");
        this.codigo = entrada.nextLine();

        // entrada.nextLine(); // <-- LIMPA O BUFFER (consome o "\n" que sobrou)

        System.out.println("Digite o nome da cidade: ");
        this.cidade = entrada.nextLine();
        
        System.out.println("Digite a população: ");
        this.populacao = entrada.nextInt();
        
        System.out.println("Digite a área: ");
        this.area = entrada.nextDouble();
        
        System.out.println("Digite o PIB: ");
        this.pib = entrada.nextDouble();
        
        System.out.println("Digite o número de pontos turísticos: ");
        this.pontosTuristicos = entrada.nextInt();

        entrada.close();
    }

    public void imprimir(){
        System.out.printf("Letra: %c\nCodigo: %s\nCidade: %s\nPopulação: %d\nAréa: %f\nPIB: %f\nPontos Turisticos: %d\n", 
            letra, codigo, cidade, populacao, area, pib, pontosTuristicos
        );
    }
}
