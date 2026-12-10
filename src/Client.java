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
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws PlayerCountException, BotCountException {
        GameController gameController = new GameController();
        Scanner scanner = new Scanner(System.in);

        int dimension = 3;
        List<Player> players = new ArrayList<>();
        players.add(
                new Player(1L ,
                        new Symbol('X'),
                        "Ankit")
        );

        players.add(
                new Bot(2L,
                        new Symbol('O'),
                        "Botter",
                        BotDifficultyLevel.EASY)
        );

        List<WinningStrategy> winningStrategies = new ArrayList<>();
        winningStrategies.add(new ColWinningStrategy());
        winningStrategies.add(new RowWinningStrategy());
        winningStrategies.add(new DiagonalWinningStrategy());

        Game game = gameController.startGame(
                players,
                winningStrategies,
                dimension);

        while(gameController.getGameStatus(game).equals(GameStatus.IN_PROGRESS)) {
            gameController.printBoard(game);
            System.out.println("Do you want to undo? (y/n)");
            String answer = scanner.next();
            if(answer.equalsIgnoreCase("y")) {
                gameController.undo(game);
                continue;
            }
            gameController.makeMove(game);
        }

        System.out.println("Game  has ended");
        gameController.printBoard(game);

        if(gameController.getGameStatus(game).equals(GameStatus.WIN)) {
            Player player = gameController.getWinner(game);
            System.out.println("Winner is: " + player.getName());
        } else {
            System.out.println("Game has drawn");
        }

    }
}
