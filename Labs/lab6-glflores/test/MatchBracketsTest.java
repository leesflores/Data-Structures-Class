import org.junit.Test;

import static org.junit.Assert.*;

public class MatchBracketsTest {
    // examples of brackets matching
    final static String[] valid = {
            "()(()){([()])}",
            "( ) ( ( ) ) {( [ ( )  ] ) } ",
            "(3) (3 + (4 - 5) ) {( [ ( )  ] ) } ",
            "((()(()){([()])}))",
            "[(5+x)-(y+z)]"
    };

    // examples of brackets not matching
    final static String[] invalid = {
            ")(()){([()])}",
            "({[])}",
            "("
    };

    @Test
    public void testValid() {
        // for each String s in the valid array
        for (String s : valid) {
            assertTrue(MatchBrackets.bracketsMatch(s));
        }
    }

    @Test
    public void testInvalid() {
        // for each String s in the valid array
        for (String s : invalid) {
            assertFalse(MatchBrackets.bracketsMatch(s));
        }
    }

}