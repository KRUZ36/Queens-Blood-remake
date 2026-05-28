package model;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Test;

/**
 * tests for the Card class.
 */
public class CardTest {

  // helper method to create influence for a card.
  private char[][] makeInfluence() {
    return new char[][] {
        {'X', 'X', 'X', 'X', 'X'},
        {'X', 'X', 'I', 'X', 'X'},
        {'X', 'I', 'C', 'I', 'X'},
        {'X', 'X', 'I', 'X', 'X'},
        {'X', 'X', 'X', 'X', 'X'}
    };
  }

  @Test
  public void testConstructorAndGets() {
    char[][] influence = makeInfluence();
    Card c = new Card("Security", 1, 1, influence);

    assertEquals("Security", c.getName());
    assertEquals(1, c.getCost());
    assertEquals(1, c.getValue());
    assertArrayEquals(influence, c.getInfluence());
  }

  @Test
  public void testEqualsForSameValues() {
    char[][] influence = makeInfluence();
    Card c1 = new Card("Security", 1, 1, influence);
    Card c2 = new Card("Security", 1, 1, makeInfluence());

    assertEquals(c1, c2);
    assertEquals(c2, c1);
  }

  @Test
  public void testEqualsForDifferentName() {
    Card c1 = new Card("Security", 1, 1, makeInfluence());
    Card c2 = new Card("Whoop", 2, 5, makeInfluence());

    assertNotEquals(c1, c2);
  }

  @Test
  public void testEqualsForDifferentCostValueOrInfluence() {
    Card c = new Card("Security", 1, 1, makeInfluence());

    assertNotEquals(c, new Card("Security", 4, 1, makeInfluence()));

    assertNotEquals(c, new Card("Security", 1, 6, makeInfluence()));

    char[][] differentInfluence = {
        {'X', 'X', 'X', 'X', 'X'},
        {'X', 'X', 'C', 'X', 'X'},
        {'X', 'I', 'I', 'I', 'X'},
        {'X', 'X', 'I', 'X', 'X'},
        {'X', 'X', 'X', 'X', 'X'}
    };
    assertNotEquals(c, new Card("Security", 3, 5, differentInfluence));
  }

  @Test
  public void testEqualsForNonCardObject() {
    Card c = new Card("Security", 1, 1, makeInfluence());
    assertNotEquals("NotACard", c);
  }

  @Test
  public void testEqualsForNull() {
    Card c = new Card("Security", 1, 1, makeInfluence());
    assertNotEquals(null, c);
  }
}
