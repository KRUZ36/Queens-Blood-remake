package model;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * parses through file to create Cards list.
 */
public class DeckReader {

  /**
   * Reads a deck file and returns a list of cards.
   *
   * @param filePath the file path
   * @return list of cards parsed from filePath
   * @throws IllegalArgumentException invalid file of some form.
   */
  public List<Card> readDeckFromFile(String filePath) {
    File file = new File(filePath);
    List<Card> cards = new ArrayList<>();

    try (Scanner scanner = new Scanner(file)) {
      while (scanner.hasNextLine()) {
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
          continue;
        }
        Card card = readCard(line, scanner);
        cards.add(card);
      }
    } catch (FileNotFoundException e) {
      throw new IllegalArgumentException("File not found: " + filePath, e);
    }
    validateDeck(cards);
    return cards;
  }

  private Card readCard(String line, Scanner fileScanner) {
    Scanner sc = new Scanner(line);

    if (!sc.hasNext()) {
      throw new IllegalArgumentException("Name missing");
    }
    String name = sc.next();

    if (!sc.hasNextInt()) {
      throw new IllegalArgumentException("Cost missing");
    }
    int cost = sc.nextInt();

    if (!sc.hasNextInt()) {
      throw new IllegalArgumentException("Value missing");
    }
    int value = sc.nextInt();

    sc.close();

    char[][] grid = new char[5][5];

    for (int i = 0; i < 5; i++) {
      if (!fileScanner.hasNextLine()) {
        throw new IllegalArgumentException("Missing row");
      }
      String row = fileScanner.nextLine().trim();
      if (row.length() != 5) {
        throw new IllegalArgumentException("Row wrong length");
      }

      for (int j = 0; j < 5; j++) {
        char c = row.charAt(j);
        if (c != 'I' && c != 'X' && c != 'C') {
          throw new IllegalArgumentException("Bad char " + c);
        }
        if (c == 'C' && (i != 2 || j != 2)) {
          throw new IllegalArgumentException("Center must be middle");
        }
        grid[i][j] = c;
      }
    }

    if (grid[2][2] != 'C') {
      throw new IllegalArgumentException("Center missing");
    }

    return new Card(name, cost, value, grid);
  }

  // Rules for the Deck

  /**
   * Can be private but made public since it allows for testing of
   * Deck and does not modify outside of method so should be safe.
   * @param cards takes in card list
   */
  public static void validateDeck(List<Card> cards) {
    for (int i = 0; i < cards.size(); i++) {
      String name = cards.get(i).getName();
      int count = 0;

      for (Card card : cards) {
        if (card.getName().equals(name)) {
          count++;
        }
      }

      if (count > 2) {
        throw new IllegalArgumentException("Cant have more then 2 " + name);
      }
    }
  }
}