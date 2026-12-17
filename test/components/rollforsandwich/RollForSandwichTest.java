package components.rollforsandwich;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for the RollForSandwich interface, using the RollForSandwich1
 * implementation.
 *
 * @author Cassie Yuan
 */
public class RollForSandwichTest {
    /**
     * Creates and returns a new RollForSandwich1 object.
     *
     * @return new RollForSandwich1 object
     */
    private RollForSandwich createFromArgs() {
        return new RollForSandwich1();
    }

    /**
     * Tests that a newly created RollForSandwich object is not complete.
     */
    @Test
    public void testNotCompleteInitially() {
        RollForSandwich sandwich = this.createFromArgs();
        assertFalse(sandwich.isComplete());
        assertEquals("", sandwich.getBread());
        assertEquals("", sandwich.getProtein());
        assertEquals("", sandwich.getCheese());
        assertEquals("", sandwich.getWildCard());
        assertEquals("", sandwich.getSauce());
    }

    /**
     * Tests the setters and getters of RollForSandwich.
     */
    @Test
    public void testSettersGetters() {
        RollForSandwich sandwich = this.createFromArgs();
        sandwich.setBread("Naan");
        sandwich.setProtein("Turkey");
        sandwich.setCheese("Cheddar");
        sandwich.setWildCard("Fries");
        sandwich.setSauce("Mayo");

        assertEquals("Naan", sandwich.getBread());
        assertEquals("Turkey", sandwich.getProtein());
        assertEquals("Cheddar", sandwich.getCheese());
        assertEquals("Fries", sandwich.getWildCard());
        assertEquals("Mayo", sandwich.getSauce());
        assertTrue(sandwich.isComplete());
    }

    /**
     * Tests that rollAll makes a complete sandwich.
     */
    @Test
    public void testRollAllComplete() {
        RollForSandwich sandwich = this.createFromArgs();
        sandwich.rollAll();
        assertTrue(sandwich.isComplete());

        //everything non-empty
        assertFalse(sandwich.getBread().isEmpty());
        assertFalse(sandwich.getProtein().isEmpty());
        assertFalse(sandwich.getCheese().isEmpty());
        assertFalse(sandwich.getWildCard().isEmpty());
        assertFalse(sandwich.getSauce().isEmpty());
    }

    /**
     * Tests the fullSandwich method.
     */
    @Test
    public void testFullSandwich() {
        RollForSandwich sandwich = this.createFromArgs();
        sandwich.setBread("Naan");
        sandwich.setProtein("Turkey");
        sandwich.setCheese("Brie");
        sandwich.setWildCard("Pickles");
        sandwich.setSauce("Ranch");

        String description = sandwich.fullSandwich();
        String expected = "Your sandwich has Naan bread, Turkey protein, "
        + "Brie cheese, Pickles as a wild card, and Ranch sauce.";
        assertEquals(expected, description);
    }

    /**
     * Tests rateSandwich method when sandwich is incomplete.
     */
    @Test
    public void testRateSandwichIncomplete() {
        RollForSandwich sandwich = this.createFromArgs();
        String rating = sandwich.rateSandwich();
        String expected = "Finish building your sandwich!";
        assertEquals(expected, rating);
    }

    /**
     * Tests clear method.
     */
    @Test
    public void testClearSandwich() {
        RollForSandwich sandwich = this.createFromArgs();
        sandwich.rollAll();
        sandwich.clear();
        assertEquals("", sandwich.getBread());
        assertEquals("", sandwich.getProtein());
        assertEquals("", sandwich.getCheese());
        assertEquals("", sandwich.getWildCard());
        assertEquals("", sandwich.getSauce());
        assertFalse(sandwich.isComplete());
    }

    /**
     * Tests the fullSandwich method when some or all components are missing.
     */
    @Test
    public void testFullSandwichIncomplete() {
        RollForSandwich sandwich = this.createFromArgs();
        assertEquals("Your sandwich has no bread, no protein, no cheese, "
                + "nothing as a wild card, and no sauce.",
                sandwich.fullSandwich());
        sandwich.setProtein("Tuna");
        assertEquals("Your sandwich has no bread, Tuna protein, no cheese, "
                + "nothing as a wild card, and no sauce.",
                sandwich.fullSandwich());
    }

    /**
     * Tests that rateSandwich always gives a rating from 1 to 10 with the
     * matching comment, and does not change the sandwich.
     */
    @Test
    public void testRateSandwichComplete() {
        final int ratings = 200;
        RollForSandwich sandwich = this.createFromArgs();
        sandwich.rollAll();
        String before = sandwich.fullSandwich();
        for (int i = 0; i < ratings; i++) {
            String rating = sandwich.rateSandwich();
            assertTrue(rating, rating.matches(
                    "Rating: (([89]|10)/10: Perfect! So yummy and buss\\."
                            + "|[67]/10: Pretty good\\.|[45]/10: Mid\\."
                            + "|[123]/10: Not great\\.)"));
        }
        assertEquals(before, sandwich.fullSandwich());
    }

    /**
     * Tests that toString matches fullSandwich.
     */
    @Test
    public void testToString() {
        RollForSandwich sandwich = this.createFromArgs();
        sandwich.rollAll();
        assertEquals(sandwich.fullSandwich(), sandwich.toString());
    }

    /**
     * Tests equals and hashCode with matching sandwiches.
     */
    @Test
    public void testEqualsTrue() {
        RollForSandwich sandwich = this.createFromArgs();
        RollForSandwich same = this.createFromArgs();
        assertEquals(sandwich, same);
        sandwich.setBread("Naan");
        same.setBread("Naan");
        assertEquals(sandwich, sandwich);
        assertEquals(sandwich, same);
        assertEquals(sandwich.hashCode(), same.hashCode());
    }

    /**
     * Tests that a difference in any one component makes equals false.
     */
    @Test
    public void testEqualsFalse() {
        RollForSandwich empty = this.createFromArgs();

        RollForSandwich bread = this.createFromArgs();
        bread.setBread("Naan");
        assertFalse(empty.equals(bread));

        RollForSandwich protein = this.createFromArgs();
        protein.setProtein("Tuna");
        assertFalse(empty.equals(protein));

        RollForSandwich cheese = this.createFromArgs();
        cheese.setCheese("Brie");
        assertFalse(empty.equals(cheese));

        RollForSandwich wildCard = this.createFromArgs();
        wildCard.setWildCard("Fries");
        assertFalse(empty.equals(wildCard));

        RollForSandwich sauce = this.createFromArgs();
        sauce.setSauce("Mayo");
        assertFalse(empty.equals(sauce));

        assertFalse(empty.equals(null));
        assertFalse(empty.equals(new Object()));
    }

}
