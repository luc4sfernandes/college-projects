import java.util.Scanner;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws NumberFormatException, IOException {
        Scanner entrada = new Scanner(System.in);
        List<Carta> cartas = new ArrayList<>();
        
        System.out.println("Quantas Deseja Criar ?");
        int quantidade = entrada.nextInt();

        for(int i = 0; i < quantidade; i++){
            cartas.add(new Carta(String.format("Carta %d", i + 1))); // O %d serve como um "alvo" para o número inteiro
            cartas.get(i).cadastroCarta(); // "Puxa" o objeto e cadastra os elementos dessa carta
        }
        
        System.out.println();

        for(Carta ind : cartas){
            ind.imprimir();
            System.out.println();
        }
        
        entrada.close();
    }
}
