import javax.swing.*;

public class HumanPlayer extends Player {
    public HumanPlayer(String name, Game game) {
        super(name, game, false); // 'false' indicates this is a human player
    }

    @Override
    public void makeMove() {
        // Human moves are handled via GUI interactions, so no additional logic here.
    }

    @Override
    public String getSymbol() {
        // Prompt the human player to choose 'S' or 'O'
        String[] options = {"S", "O"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Select your symbol:",
                "Symbol Selection",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        return choice == 1 ? "O" : "S"; // Return 'O' if choice is 1, otherwise 'S'
    }
}





