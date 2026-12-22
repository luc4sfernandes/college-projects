import java.util.*;
import com.github.bhlangonijr.chesslib.Board;
import com.github.bhlangonijr.chesslib.Square;
import com.github.bhlangonijr.chesslib.move.Move;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        Scanner entrada = new Scanner(System.in);

        while (!(board.isMated())) {
            System.out.print(board.toString().replaceAll(".", "$0 ").trim() + "\nLance: ");

            Square origem = Square.valueOf(entrada.nextLine().toUpperCase());
            Square destino = Square.valueOf(entrada.nextLine().toUpperCase());
            
            if (board.isMoveLegal(new Move(origem, destino), true)) {
                board.doMove(new Move(origem, destino));
            } else {
                System.out.println("Movimento Invalido");
            }

        }

        entrada.close();
    }
}
