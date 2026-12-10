package controller;

import exceptions.BotCountException;
import exceptions.PlayerCountException;
import model.Game;
import model.GameStatus;
import model.Player;
import strategy.WinningStrategy;

import java.util.List;
import java.util.Map;

public class GameController {


    public Game startGame(List<Player> players,
                          List<WinningStrategy> winningStrategies,
                          int dimension) throws PlayerCountException, BotCountException {
        return Game.getBuilder()
                .setPlayers(players)
                .setWinningStrategies(winningStrategies)
                .setDimension(dimension)
                .build();
    }

    public void printBoard(Game game) {
        game.printBoard();
    }

    public void makeMove(Game game) {
        game.makeMove();
    }

    public GameStatus getGameStatus(Game game) {
        return game.getGameStatus();
    }

    public void undo(Game game) {
        game.undo();
    }

    public Player getWinner(Game game) {
        return game.getWinner();
    }

}
