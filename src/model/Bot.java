package model;

import strategy.bot.BotPlayingFactory;
import strategy.bot.BotPlayingStrategy;
import strategy.bot.EasyBotPlayingStrategy;

public class Bot extends Player {
    private BotPlayingStrategy botPlayingStrategy;
    private BotDifficultyLevel botDifficultyLevel;

    public Bot(Long id, Symbol symbol, String name, BotDifficultyLevel botDifficultyLevel) {
        super(id, symbol, name);
        this.botDifficultyLevel = botDifficultyLevel;
        this.botPlayingStrategy = BotPlayingFactory.getBotPlayingStrategy(this.botDifficultyLevel);
    }

    @Override
    public Move makeMove(Board board) {
        Move move = botPlayingStrategy.makeMove(board);
        move.setPlayer(this);

        return move;
    }
}
