import java.util.*;
public class NormalMoveStrategy implements MoveStrategy {
    public void move(Player p, Board board, int steps) {
        int newPos = p.getPosition() + steps;
        if (board.getSnakes().containsKey(newPos)) {
            newPos = board.getSnakes().get(newPos);
        } else if (board.getLadders().containsKey(newPos)) {
            newPos = board.getLadders().get(newPos);
        }
        p.setPosition(newPos);
    }
}
