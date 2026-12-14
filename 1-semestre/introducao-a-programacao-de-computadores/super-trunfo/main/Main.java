import java.io.IOException;

public class Main {
    public static void main(String[] args) throws NumberFormatException, IOException {
        Carta carta1 = new Carta();
        Carta carta2 = new Carta();
        
        System.out.println("// Cadastro De Cartas //");
        carta1.cadastroCarta();
        System.out.println();
        carta2.cadastroCarta();
        
        System.out.println("Informações Das Cartas");
        carta1.imprimir();
        System.out.println();
        carta2.imprimir();
    }
}
