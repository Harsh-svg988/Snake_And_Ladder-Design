import java.util.*;
public class SnakeAndLadderGame {
    private Board board;
    private List<Player> players;
    private DiceStrategy diceStrategy;
    private WinningStrategy winningStrategy;
    private MoveStrategy moveStrategy;
    private StartStrategy startStrategy;

    public SnakeAndLadderGame(Board board,
                              List<Player> players,
                              DiceStrategy diceStrategy,
                              WinningStrategy winningStrategy,
                              MoveStrategy moveStrategy,
                              StartStrategy startStrategy) {
        this.board = board;
        this.players = players;
        this.diceStrategy = diceStrategy;
        this.winningStrategy = winningStrategy;
        this.moveStrategy = moveStrategy;
        this.startStrategy = startStrategy;
    }

    public void start() {
        // initialize positions
        for (Player p : players) {
            p.setPosition(startStrategy.getStartPosition());
        }

        // game loop
        boolean gameOver = false;
        while (!gameOver) {
            for (Player p : players) {
                int roll = diceStrategy.roll();
                moveStrategy.move(p, board, roll);

                if (winningStrategy.isWinner(p, board)) {
                    System.out.println(p.getName() + " wins!");
                    gameOver = true;
                    break;
                }
            }
        }
    }
}
