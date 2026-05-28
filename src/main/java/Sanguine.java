import java.io.File;
import java.util.ArrayList;
import java.util.List;
import model.Board;
import model.Card;
import model.Deck;
import model.DeckReader;
import model.Player;
import model.PlayerColor;
import model.PlayerType;
import model.SanguineImplementation;
import view.SanguineTextualView;

/**
 * main class for the game.
 */
public class Sanguine {
  public static void main(String[] args) {
    if (args.length < 1) {
      System.out.println("Not enough arguments");
      return;
    }

    String path = args[0];
    File file = new File(path);
    if (!file.exists()) {
      System.out.println("File does not exist");
      return;
    }

    List<Card> redCards;
    List<Card> blueCards;

    try {
      DeckReader reader = new DeckReader();
      redCards = reader.readDeckFromFile(path);
      Deck redDeck = new Deck(redCards);
      Deck blueDeck = redDeck.copyMirrored();
      blueCards = blueDeck.getCards();

    } catch (Exception e) {
      System.out.println("Cannot read file : " + e.getMessage());
      return;
    }

    Board board = new Board(3, 5);
    Player redPlayer = new Player(PlayerColor.RED, redCards, 1, PlayerType.HUMAN,
        "Red");
    Player bluePlayer = new Player(PlayerColor.BLUE, blueCards, 1, PlayerType.HUMAN,
        "Blue");

    SanguineImplementation game = new SanguineImplementation(board, redPlayer, bluePlayer);

    SanguineTextualView view = new SanguineTextualView(game);

    playGame(game, view);

  }

  // helper method that automatically plays game by putting cards down.
  private static void playGame(SanguineImplementation game, SanguineTextualView view) {
    Board board = game.getBoard();
    boolean cardPlaced;

    while (!game.isGameOver()) {
      cardPlaced = false;

      int r = 0;
      while (r < board.getRows() && !cardPlaced) {
        int c = 0;
        while (c < board.getCols() && !cardPlaced) {

          if (game.canPlaceCard(r, c, 0)) {
            game.placeCard(r, c, 0);
            cardPlaced = true;
            game.startTurn();
          }
          c++;
        }
        r++;
      }

      if (!cardPlaced) {
        game.pass();
        game.startTurn();
      }

      System.out.println(view.toString());
    }

    PlayerColor winner = game.getWinner();
    if (winner == null) {
      System.out.println("Draw");
    } else {
      System.out.println("Winner: " + winner);
    }
  }

}