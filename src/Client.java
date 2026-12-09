import controller.GameController;
import exceptions.BotCountException;
import exceptions.PlayerCountException;
import model.Game;
import model.GameStatus;
import model.Player;
import model.Symbol;
import strategy.WinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Client {
    public static void main(String[] args) throws PlayerCountException, BotCountException {
        GameController gameController = new GameController();

        Player abhishek = new Player(1L, new Symbol('X'), "Abhi");
        Player yatan = new Player(2L, new Symbol('O'), "Yatan");
        List<Player> players = new ArrayList<>();
        players.add(abhishek);
        players.add(yatan);

        List<WinningStrategy> winningStrategies = new ArrayList<>();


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

        System.out.println();


    }
}
