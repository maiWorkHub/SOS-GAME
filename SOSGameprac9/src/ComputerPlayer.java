public class ComputerPlayer extends Player {
    public ComputerPlayer(String name, Game game) {
        super(name, game, true); // 'true' indicates this is a computer player
    }

    @Override
    public void makeMove() {
        game.makeComputerMove(); // Calls Game's method to handle computer moves
    }

    @Override
    public String getSymbol() {
        return "S"; // Default symbol for computer, or add logic to randomly choose 'S' or 'O'
    }
}





