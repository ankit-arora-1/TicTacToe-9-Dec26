package model;

import strategy.bot.BotPlayingFactory;
import strategy.bot.BotPlayingStrategy;

public class Bot extends Player {
    private BotDifficultyLevel difficultyLevel;
    private BotPlayingStrategy botPlayingStrategy;

    public Bot(Long id, Symbol symbol, String name, BotDifficultyLevel botDifficultyLevel) {
        super(id, symbol, name);
        this.difficultyLevel = botDifficultyLevel;
        this.botPlayingStrategy = BotPlayingFactory.getBotPlayingStrategy(this.difficultyLevel);
    }

    @Override
    public Move makeMove(Board board) {
        Move move = botPlayingStrategy.makeMove(board);
        move.setPlayer(this);

        return move;
    }
}
