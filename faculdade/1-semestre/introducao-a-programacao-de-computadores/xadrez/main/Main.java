import java.util.*;
import com.github.bhlangonijr.chesslib.Board;
import com.github.bhlangonijr.chesslib.move.Move;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        Scanner entrada = new Scanner(System.in);

        
        while (!(board.isMated()) || board.isDraw()) {
            System.out.print(board.toString().replaceAll(".", "$0 ").trim() + "\nLance: ");

            String lance = entrada.nextLine().replace(" ", "");
            
            if (board.isMoveLegal(new Move(lance, board.getSideToMove()), true)) {
                board.doMove(new Move(lance, board.getSideToMove()));
            } else {
                System.out.println("Movimento Invalido");
            }

            System.out.println();
        }

        entrada.close();
    }
}
