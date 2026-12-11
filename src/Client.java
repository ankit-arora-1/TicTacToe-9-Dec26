import controller.GameController;
import exceptions.BotCountException;
import exceptions.PlayerCountException;
import model.*;
import strategy.ColWinningStrategy;
import strategy.DiagonalWinningStrategy;
import strategy.RowWinningStrategy;
import strategy.WinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Client {
    public static void main(String[] args) throws PlayerCountException, BotCountException {
        GameController gameController = new GameController();

        Player abhishek = new Player(1L, new Symbol('X'), "Abhi");
        Player yatan = new Bot(2L, new Symbol('O'), "Yatan", BotDifficultyLevel.EASY);
        List<Player> players = new ArrayList<>();
        players.add(abhishek);
        players.add(yatan);

        List<WinningStrategy> winningStrategies = new ArrayList<>();
        winningStrategies.add(new RowWinningStrategy());
        winningStrategies.add(new ColWinningStrategy());
        winningStrategies.add(new DiagonalWinningStrategy());


        // TODO: Think about creating DTO classes
        Game game = gameController.startGame(
                players,
                winningStrategies,
                3
        );


        while(gameController.getGameStatus(game).equals(GameStatus.IN_PROGRESS)) {
            gameController.printBoard(game);
            gameController.makeMove(game);
        }

        if(gameController.getGameStatus(game).equals(GameStatus.WIN)) {
            gameController.printBoard(game);
            Player player = gameController.getWinner(game);
            System.out.println(player.getName() + " is the winner");
        } else if(gameController.getGameStatus(game).equals(GameStatus.DRAW)) {
            System.out.println("Game drawn");
        }

    }
}
