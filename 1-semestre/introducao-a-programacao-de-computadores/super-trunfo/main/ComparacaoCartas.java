import java.util.List;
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

    public void populacao() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).populacao > cartas.get(i + 1).populacao) {
                resultadosPorAtributo.put("População - " + cartas.get(i).nome, Integer.valueOf(cartas.get(i).populacao));
            }

            if (cartas.get(i).populacao < cartas.get(i + 1).populacao) {
                resultadosPorAtributo.put("População - " + cartas.get(i + 1).nome, Integer.valueOf(cartas.get(i + 1).populacao));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nPopulação: %d%n%n", resultadosPorAtributo.get(0), resultadosPorAtributo.getValue(0));
    }

    public void area() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).area > cartas.get(i + 1).area) {
                resultadosPorAtributo.put("Área - " + cartas.get(i).nome, Double.valueOf(cartas.get(i).area));
            }

            if (cartas.get(i).area < cartas.get(i + 1).area) {
                resultadosPorAtributo.put("Área - " + cartas.get(i + 1).nome, Double.valueOf(cartas.get(i + 1).area));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nÁrea: %.6f%n%n", resultadosPorAtributo.get(1), resultadosPorAtributo.getValue(1));
    }

    public void pib() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).pib > cartas.get(i + 1).pib) {
                resultadosPorAtributo.put("PIB - " + cartas.get(i).nome, Double.valueOf(cartas.get(i).pib));
            }

            if (cartas.get(i).pib < cartas.get(i + 1).pib) {
                resultadosPorAtributo.put("PIB - " + cartas.get(i + 1).nome, Double.valueOf(cartas.get(i + 1).pib));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nPIB: %.6f%n%n", resultadosPorAtributo.get(2), resultadosPorAtributo.getValue(2));
    }

    public void pontosTuristicos() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).pontosTuristicos > cartas.get(i + 1).pontosTuristicos) {
                resultadosPorAtributo.put("Pontos Turísticos - " + cartas.get(i).nome, Integer.valueOf(cartas.get(i).pontosTuristicos));
            }

            if (cartas.get(i).pontosTuristicos < cartas.get(i + 1).pontosTuristicos) {
                resultadosPorAtributo.put("Pontos Turísticos - " + cartas.get(i + 1).nome,
                        Integer.valueOf(cartas.get(i + 1).pontosTuristicos));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nPontos Turísticos: %d%n%n", resultadosPorAtributo.get(3), resultadosPorAtributo.getValue(3));
    }

    public void densidadePopulacional() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).densidadePopulacional() < cartas.get(i + 1).densidadePopulacional()) {
                resultadosPorAtributo.put("Densidade Demográfica - " + cartas.get(i).nome,
                        Double.valueOf(cartas.get(i).densidadePopulacional()));
            }

            if (cartas.get(i).densidadePopulacional() > cartas.get(i + 1).densidadePopulacional()) {
                resultadosPorAtributo.put("Densidade Demográfica - " + cartas.get(i + 1).nome,
                        Double.valueOf(cartas.get(i + 1).densidadePopulacional()));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nDensidade Demográfica: %.2f%n%n", resultadosPorAtributo.get(4), resultadosPorAtributo.getValue(4));
    }

    public void pibPercapita() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).perCapita() > cartas.get(i + 1).perCapita()) {
                resultadosPorAtributo.put("PIB per Capita - " + cartas.get(i).nome, Double.valueOf(cartas.get(i).perCapita()));
            }

            if (cartas.get(i).perCapita() < cartas.get(i + 1).perCapita()) {
                resultadosPorAtributo.put("PIB per Capita - " + cartas.get(i + 1).nome,
                        Double.valueOf(cartas.get(i + 1).perCapita()));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nPIB per Capita: %.2f%n%n", resultadosPorAtributo.get(5), resultadosPorAtributo.getValue(5));
    }
}
