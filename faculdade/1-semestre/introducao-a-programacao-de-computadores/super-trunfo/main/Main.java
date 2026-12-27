import java.util.Scanner;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.apache.commons.collections4.map.LinkedMap;

public class Main {

    public static void main(String[] args) throws NumberFormatException, IOException {
        
        Scanner entrada = new Scanner(System.in);
        List<Carta> cartas = new ArrayList<>();
        LinkedMap<String, Object> resultadosPorAtributo = new LinkedMap<>();

        System.out.println("Quantas Deseja Criar ?");
        int quantidadeCartas = entrada.nextInt(); // Bug: quebra tudo se escolher menos que 2

        for (int i = 0; i < quantidadeCartas; i++) {
            cartas.add(new Carta(String.format("Carta %d", i + 1)));
            cartas.get(i).cadastroCarta();
        }

        System.out.println();

        cartas.forEach((carta) -> {carta.imprimir(); System.out.println();});

        ComparacaoCartas comparacao = new ComparacaoCartas(resultadosPorAtributo, cartas, quantidadeCartas);
        comparacao.populacao();
        comparacao.area();
        comparacao.pib();
        comparacao.pontosTuristicos();
        comparacao.densidadePopulacional();
        comparacao.pibPercapita();

        entrada.close();
    }
}
