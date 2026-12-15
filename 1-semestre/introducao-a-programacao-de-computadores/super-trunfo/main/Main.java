import java.util.Scanner;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.commons.collections4.map.LinkedMap;

public class Main {

    public static void main(String[] args) throws NumberFormatException, IOException {
        Scanner entrada = new Scanner(System.in);
        List<Carta> cartas = new ArrayList<>();
        LinkedMap<String, Object> mapa = new LinkedMap<>(); // Tabela (chave, valor) que mantém a ordem de entrada

        System.out.println("Quantas Deseja Criar ?");
        int quantidade = entrada.nextInt(); // Bug: quebra tudo se escolher menos que 2

        for (int i = 0; i < quantidade; i++) {
            cartas.add(new Carta(String.format("Carta %d", i + 1))); // O %d serve como um "alvo" para o número inteiro
            cartas.get(i).cadastroCarta(); // "Puxa" o objeto e cadastra os elementos dessa carta
        }

        System.out.println();

        for (Carta carta : cartas) {
            carta.imprimir();
            System.out.println();
        }

        // Criação no ponto certo do objeto para as comparações
        Comparacao comparacao = new Comparacao(mapa, cartas, quantidade);
        comparacao.comparacaoPopulacao();
        comparacao.comparacaoArea();
        comparacao.comparacaoPib();
        comparacao.comparacaoPontosTuristicos();
        comparacao.comparacaoDensidadePopulacional();
        comparacao.comparacaoPibPercapita();

        entrada.close();
    }
}
