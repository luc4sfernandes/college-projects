import java.util.List;
import java.util.function.Function;
import org.apache.commons.collections4.map.LinkedMap;

public class ComparacaoCartas {
    LinkedMap<String, Object> resultadosPorAtributo;
    List<Carta> cartas;
    int quantidade;

    public ComparacaoCartas(LinkedMap<String, Object> resultadosPorAtributo, List<Carta> cartas, int quantidade) {
        this.resultadosPorAtributo = resultadosPorAtributo;
        this.cartas = cartas;
        this.quantidade = quantidade;
    }

    private void comparar(String rotulo, Function<Carta, Number> valor, boolean maiorVence) {
        for (int i = 0; i < quantidade - 1; i++) {
            Number atual = valor.apply(cartas.get(i));
            Number proxima = valor.apply(cartas.get(i + 1));
            int comparacao = Double.compare(atual.doubleValue(), proxima.doubleValue());
            if (!maiorVence) {
                comparacao = -comparacao;
            }

            if (comparacao > 0) {
                resultadosPorAtributo.put(rotulo + " - " + cartas.get(i).nome, atual);
            } else if (comparacao < 0) {
                resultadosPorAtributo.put(rotulo + " - " + cartas.get(i + 1).nome, proxima);
            }

            // Não feito tratamento caso empate!!!
        }
    }

    public void populacao() {
        comparar("População", c -> c.populacao, true);
        System.out.printf("Venceu %s%nPopulação: %d%n%n", resultadosPorAtributo.get(0), resultadosPorAtributo.getValue(0));
    }

    public void area() {
        comparar("Área", c -> c.area, true);
        System.out.printf("Venceu %s%nÁrea: %.6f%n%n", resultadosPorAtributo.get(1), resultadosPorAtributo.getValue(1));
    }

    public void pib() {
        comparar("PIB", c -> c.pib, true);
        System.out.printf("Venceu %s%nPIB: %.6f%n%n", resultadosPorAtributo.get(2), resultadosPorAtributo.getValue(2));
    }

    public void pontosTuristicos() {
        comparar("Pontos Turísticos", c -> c.pontosTuristicos, true);
        System.out.printf("Venceu %s%nPontos Turísticos: %d%n%n", resultadosPorAtributo.get(3), resultadosPorAtributo.getValue(3));
    }

    public void densidadePopulacional() {
        comparar("Densidade Demográfica", Carta::densidadePopulacional, false);
        System.out.printf("Venceu %s%nDensidade Demográfica: %.2f%n%n", resultadosPorAtributo.get(4), resultadosPorAtributo.getValue(4));
    }

    public void pibPercapita() {
        comparar("PIB per Capita", Carta::perCapita, true);
        System.out.printf("Venceu %s%nPIB per Capita: %.2f%n%n", resultadosPorAtributo.get(5), resultadosPorAtributo.getValue(5));
    }
}
