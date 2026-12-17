package components.rollforsandwich;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Test;

/**
 * Tests for the RollForSandwich1 class.
 *
 * @author Cassie Yuan
 */
public class RollForSandwich1Test {

    /**
     * Tests that the constructor creates an empty sandwich.
     */
    @Test
    public void testConstructorEmptySandwich() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        assertEquals("", sandwich1.getBread());
        assertEquals("", sandwich1.getProtein());
        assertEquals("", sandwich1.getCheese());
        assertEquals("", sandwich1.getWildCard());
        assertEquals("", sandwich1.getSauce());
        assertFalse(sandwich1.isComplete());
    }

    /**
     * Tests isComplete() when all components are used.
     */
    @Test
    public void testIsCompleteTrue() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        sandwich1.setBread("Naan");
        sandwich1.setProtein("Turkey");
        sandwich1.setCheese("Brie");
        sandwich1.setWildCard("Pickles");
        sandwich1.setSauce("Ranch");
        assertTrue(sandwich1.isComplete());
    }

    /**
     * Tests isComplete() when sauce is missing.
     */
    @Test
    public void testCompleteFalse() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        sandwich1.setBread("Naan");
        sandwich1.setProtein("Turkey");
        sandwich1.setCheese("Brie");
        sandwich1.setWildCard("Pickles");
        assertFalse(sandwich1.isComplete());
    }

    /**
     * Test eatsWhole() method.
     */
    @Test
    public void testEatsWhole() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        sandwich1.setBread("Naan");
        sandwich1.setProtein("Turkey");
        sandwich1.setCheese("Brie");
        sandwich1.setWildCard("Pickles");
        sandwich1.setSauce("Ranch");

        sandwich1.eatsWhole();

        assertEquals("", sandwich1.getBread());
        assertEquals("", sandwich1.getProtein());
        assertEquals("", sandwich1.getCheese());
        assertEquals("", sandwich1.getWildCard());
        assertEquals("", sandwich1.getSauce());
        assertFalse(sandwich1.isComplete());
    }

    /**
     * Test transferFrom() method.
     */
    @Test
    public void testTransferFrom() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        RollForSandwich1 sandwich2 = new RollForSandwich1();

        sandwich2.setBread("Naan");
        sandwich2.setProtein("Turkey");
        sandwich2.setCheese("Brie");
        sandwich2.setWildCard("Pickles");
        sandwich2.setSauce("Ranch");

        sandwich1.transferFrom(sandwich2);

        assertEquals("Naan", sandwich1.getBread());
        assertEquals("Turkey", sandwich1.getProtein());
        assertEquals("Brie", sandwich1.getCheese());
        assertEquals("Pickles", sandwich1.getWildCard());
        assertEquals("Ranch", sandwich1.getSauce());

        assertEquals("", sandwich2.getBread());
        assertEquals("", sandwich2.getProtein());
        assertEquals("", sandwich2.getCheese());
        assertEquals("", sandwich2.getWildCard());
        assertEquals("", sandwich2.getSauce());
        assertFalse(sandwich2.isComplete());
    }

    /**
     * Test newInstance() method.
     */
    @Test
    public void testNewInstance() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        RollForSandwich newSandwich = sandwich1.newInstance();

        assertFalse(newSandwich.isComplete());

        assertEquals("", newSandwich.getBread());
        assertEquals("", newSandwich.getProtein());
        assertEquals("", newSandwich.getCheese());
        assertEquals("", newSandwich.getWildCard());
        assertEquals("", newSandwich.getSauce());
    }

    /**
     * Tests isComplete() when each component in turn is the missing one.
     */
    @Test
    public void testIsCompleteEachMissing() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        sandwich1.rollAll();

        sandwich1.setBread("");
        assertFalse(sandwich1.isComplete());
        sandwich1.setBread("Naan");
        sandwich1.setProtein("");
        assertFalse(sandwich1.isComplete());
        sandwich1.setProtein("Turkey");
        sandwich1.setCheese("");
        assertFalse(sandwich1.isComplete());
        sandwich1.setCheese("Brie");
        sandwich1.setWildCard("");
        assertFalse(sandwich1.isComplete());
        sandwich1.setWildCard("Pickles");
        assertTrue(sandwich1.isComplete());
    }

    /**
     * Tests rollCategory() with only one option, and that it does not change
     * the sandwich.
     */
    @Test
    public void testRollCategoryOneOption() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        String[] options = { "Rye" };
        assertEquals("Rye", sandwich1.rollCategory(options));
        assertEquals(new RollForSandwich1(), sandwich1);
    }

    /**
     * Tests that rollCategory() always picks one of the options.
     */
    @Test
    public void testRollCategoryManyOptions() {
        final int rolls = 100;
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        String[] options = { "Rye", "Pita", "Bagel" };
        for (int i = 0; i < rolls; i++) {
            String choice = sandwich1.rollCategory(options);
            assertTrue(Arrays.asList(options).contains(choice));
        }
    }

    /**
     * Tests that each setter replaces the old choice and changes nothing else.
     */
    @Test
    public void testSetReplaces() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        sandwich1.setBread("Naan");
        sandwich1.setBread("Brioche");
        assertEquals("Brioche", sandwich1.getBread());
        assertEquals("", sandwich1.getProtein());
        assertEquals("", sandwich1.getCheese());
        assertEquals("", sandwich1.getWildCard());
        assertEquals("", sandwich1.getSauce());
    }

    /**
     * Tests that changing the source after transferFrom() does not change this.
     */
    @Test
    public void testTransferFromIndependent() {
        RollForSandwich1 sandwich1 = new RollForSandwich1();
        RollForSandwich1 sandwich2 = new RollForSandwich1();
        sandwich2.setBread("Naan");
        sandwich1.transferFrom(sandwich2);
        sandwich2.setBread("Brioche");
        assertEquals("Naan", sandwich1.getBread());
    }

}
