import java.util.List;
import org.apache.commons.collections4.map.LinkedMap;

public class Comparacao {
    LinkedMap<String, Object> mapa;
    List<Carta> cartas;
    int quantidade;

    public Comparacao(LinkedMap<String, Object> mapa, List<Carta> cartas, int quantidade) {
        this.mapa = mapa;
        this.cartas = cartas;
        this.quantidade = quantidade;
    }

    public void comparacaoPopulacao() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).populacao > cartas.get(i + 1).populacao) {
                mapa.put("População - " + cartas.get(i).nome, Integer.valueOf(cartas.get(i).populacao));
            }

            if (cartas.get(i).populacao < cartas.get(i + 1).populacao) {
                mapa.put("População - " + cartas.get(i + 1).nome, Integer.valueOf(cartas.get(i + 1).populacao));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nPopulação: %d%n%n", mapa.get(0), mapa.getValue(0));
    }

    public void comparacaoArea() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).area > cartas.get(i + 1).area) {
                mapa.put("Área - " + cartas.get(i).nome, Double.valueOf(cartas.get(i).area));
            }

            if (cartas.get(i).area < cartas.get(i + 1).area) {
                mapa.put("Área - " + cartas.get(i + 1).nome, Double.valueOf(cartas.get(i + 1).area));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nÁrea: %.2f%n%n", mapa.get(1), mapa.getValue(1));
    }

    public void comparacaoPib() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).pib > cartas.get(i + 1).pib) {
                mapa.put("PIB - " + cartas.get(i).nome, Double.valueOf(cartas.get(i).pib));
            }

            if (cartas.get(i).pib < cartas.get(i + 1).pib) {
                mapa.put("PIB - " + cartas.get(i + 1).nome, Double.valueOf(cartas.get(i + 1).pib));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nPIB: %.2f%n%n", mapa.get(2), mapa.getValue(2));
    }

    public void comparacaoPontosTuristicos() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).pontosTuristicos > cartas.get(i + 1).pontosTuristicos) {
                mapa.put("Pontos Turísticos - " + cartas.get(i).nome, Integer.valueOf(cartas.get(i).pontosTuristicos));
            }

            if (cartas.get(i).pontosTuristicos < cartas.get(i + 1).pontosTuristicos) {
                mapa.put("Pontos Turísticos - " + cartas.get(i + 1).nome,
                        Integer.valueOf(cartas.get(i + 1).pontosTuristicos));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nPontos Turísticos: %d%n%n", mapa.get(3), mapa.getValue(3));
    }

    public void comparacaoDensidadePopulacional() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).densidadePopulacional() > cartas.get(i + 1).densidadePopulacional()) {
                mapa.put("Densidade Demográfica - " + cartas.get(i).nome,
                        Double.valueOf(cartas.get(i).densidadePopulacional()));
            }

            if (cartas.get(i).densidadePopulacional() < cartas.get(i + 1).densidadePopulacional()) {
                mapa.put("Densidade Demográfica - " + cartas.get(i + 1).nome,
                        Double.valueOf(cartas.get(i + 1).densidadePopulacional()));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nDensidade Demográfica: %.2f%n%n", mapa.get(4), mapa.getValue(4));
    }

    public void comparacaoPibPercapita() {
        for (int i = 0; i < quantidade - 1; i++) {
            if (cartas.get(i).perCapita() > cartas.get(i + 1).perCapita()) {
                mapa.put("PIB per Capita - " + cartas.get(i).nome, Double.valueOf(cartas.get(i).perCapita()));
            }

            if (cartas.get(i).perCapita() < cartas.get(i + 1).perCapita()) {
                mapa.put("PIB per Capita - " + cartas.get(i + 1).nome,
                        Double.valueOf(cartas.get(i + 1).perCapita()));
            }

            // Não feito tratamento caso empate!!!
        }

        System.out.printf("Venceu %s%nPIB per Capita: %.2f%n%n", mapa.get(5), mapa.getValue(5));
    }
}
