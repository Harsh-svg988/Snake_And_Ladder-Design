import java.util.*;
public class ReachEndWinningStrategy implements WinningStrategy {
    public boolean isWinner(Player p, Board board) {
        return p.getPosition() == board.getSize();
    }
}