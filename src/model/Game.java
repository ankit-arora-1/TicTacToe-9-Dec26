package model;

import com.sun.jdi.event.MonitorContendedEnteredEvent;
import strategy.WinningStrategy;

import java.util.ArrayList;
import java.util.List;
import exceptions.BotCountException;
import exceptions.PlayerCountException;

public class Game {
    private List<Player> players;
    private Board board;
    private Player winner;
    private List<Move> moves;
    private int nextPlayerIndex;
    private GameStatus gameStatus;
    private int dimension;
    private List<WinningStrategy> winningStrategies;

    public Game(List<Player> players,
                int dimension,
                List<WinningStrategy> winningStrategies) {
        this.players = players;
        this.board = new Board(dimension);
        this.moves = new ArrayList<>();
        this.nextPlayerIndex = 0;
        this.gameStatus= GameStatus.IN_PROGRESS;
        this.dimension = dimension;
        this.winningStrategies = winningStrategies;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

    public int getDimension() {
        return dimension;
    }

    public void setDimension(int dimension) {
        this.dimension = dimension;
    }

    public List<WinningStrategy> getWinningStrategies() {
        return winningStrategies;
    }

    public void setWinningStrategies(List<WinningStrategy> winningStrategies) {
        this.winningStrategies = winningStrategies;
    }

    public static Builder getBuilder() {
        return new Builder();
    }

    public static class Builder {
        private List<Player> players;
        private int dimension;
        private List<WinningStrategy> winningStrategies;

        public List<Player> getPlayers() {
            return players;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public Builder addPlayer(Player player) {
            this.players.add(player);
            return this;
        }

        public int getDimension() {
            return dimension;
        }

        public Builder setDimension(int dimension) {
            this.dimension = dimension;
            return this;
        }

        public List<WinningStrategy> getWinningStrategies() {
            return winningStrategies;
        }

        public Builder setWinningStrategies(List<WinningStrategy> winningStrategies) {
            this.winningStrategies = winningStrategies;
            return this;
        }

        public Game build() throws PlayerCountException, BotCountException {
            validate();

            return new Game(players, dimension, winningStrategies);
        }

        // TODO: model.Move this logic to a separate class
        public void validate() throws BotCountException, PlayerCountException {
            validateBotCount();
            validatePlayerCount();
            validateUniqueSymbols();
        }

        // TODO: Complete these checks
        public void validateBotCount() throws BotCountException {

        }

        public void validatePlayerCount() throws PlayerCountException {

        }

        public void validateUniqueSymbols() {
            // TODO: Complete this
        }
    }

    public void printBoard() {
        board.printBoard();
    }

    public void makeMove() {
        // TODO: Maybe break this into multiple methods
        Player currentMovePlayer = players.get(nextPlayerIndex);
        System.out.println("It is " + currentMovePlayer.getName() + "'s turn. Make you move.");

        Move move = currentMovePlayer.makeMove(board);
        if(!validate(move)) {
            System.out.println("Invalid move. Please try again.");
            return;
        }

        int row = move.getCell().getRow();
        int col = move.getCell().getCol();

        Cell cellToUpdate = board.getBoard().get(row).get(col);
        cellToUpdate.setPlayer(currentMovePlayer);
        cellToUpdate.setCellState(CellState.FILLED);

        nextPlayerIndex++;
        nextPlayerIndex %= players.size();

        Move validatedMove = new Move(cellToUpdate, currentMovePlayer);
        moves.add(validatedMove);

        if(checkWinner(move)) {
            gameStatus = GameStatus.WIN;
            winner = currentMovePlayer;
        } else if(moves.size() == board.getSize() * board.getSize()) {
            gameStatus = GameStatus.DRAW;
        }

    }

    public boolean validate(Move move) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();

        if(row >= board.getSize() || col >= board.getSize()) {
            return false;
        }

        if(!board.getBoard().get(row).get(col).getCellState().equals(CellState.EMPTY)) {
            return false;
        }

        return true;
    }

    private boolean checkWinner(Move move) {
        for(WinningStrategy winningStrategy: winningStrategies) {
            if(winningStrategy.checkWinner(move, board)) {
                return true;
            }
        }

        return false;
    }

    public void undo() {
        if(moves.size() == 0) {
            System.out.println("No moves to undo");
            return;
        }

        Move lastMove = moves.get(moves.size() - 1);
        moves.remove(lastMove);

        Cell cell = lastMove.getCell();
        cell.setPlayer(null);
        cell.setCellState(CellState.EMPTY);

        for(WinningStrategy winningStrategy: winningStrategies) {
            winningStrategy.handleUndo(lastMove, board);
        }

        nextPlayerIndex -= 1;
        nextPlayerIndex = (nextPlayerIndex + players.size()) % players.size();
    }


}
