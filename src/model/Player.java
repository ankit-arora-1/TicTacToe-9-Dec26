package model;

import java.util.Scanner;

public class Player {
    private Long id;
    private Symbol symbol;
    private String name;
    private PlayerType playerType;

    private Scanner scanner;

    public Player(Long id, Symbol symbol, String name) {
        this.id = id;
        this.symbol = symbol;
        this.name = name;
        this.playerType = PlayerType.HUMAN;
        this.scanner = new Scanner(System.in);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // TODO: Maybe this input logic can be a part of the client
    public Move makeMove(Board board) {
        System.out.println("Please enter the row where you want to make the move (0 based index)");
        int row = scanner.nextInt();

        System.out.println("Please enter the col where you want to ake the move (0 based index)");
        int col = scanner.nextInt();

        // TODO: Think if we need to pick the cell from the board itself
        return new Move(new Cell(row, col), this);
    }
}
