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

        this.letra = entrada.next().charAt(0); // Extrai primeiro caractere da String
        this.codigo = entrada.nextLine();

        entrada.nextLine(); // <-- LIMPA O BUFFER (consome o "\n" que sobrou)

        this.cidade = entrada.nextLine();
        this.populacao = entrada.nextInt();
        this.area = entrada.nextDouble();
        this.pib = entrada.nextDouble();
        this.pontosTuristicos = entrada.nextInt();

        entrada.close();
    }

    public void imprimir(){
        System.out.printf("Letra: %c\nCodigo: %s\nCidade: %s\nPopulação: %d\nAréa: %f\nPIB: %f\nPontos Turisticos: %d\n", 
            letra, codigo, cidade, populacao, area, pib, pontosTuristicos
        );
    }
}
