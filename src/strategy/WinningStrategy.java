package strategy;

import model.Board;
import model.Move;

public interface WinningStrategy {
    public boolean checkWinner(Move move, Board board);
    public void handleUndo(Move move, Board board);
}
