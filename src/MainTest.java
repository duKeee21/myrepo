import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    private String reverseOnlyLetters(String input) { // Пока нейронка не помогла вычленить логику, не мог понять что тестировать.
        if (input == null)
            return null;

        int start = 0;
        int end = input.length() - 1;
        char[] charFrazy = input.toCharArray();

        while (start < end) {
            if (!Character.isLetter(charFrazy[start])) {
                start++;
                continue;
            }
            if (!Character.isLetter(charFrazy[end])) {
                end--;
                continue;
            }

            char temp = charFrazy[start];
            charFrazy[start] = charFrazy[end];
            charFrazy[end] = temp;

            start++;
            end--;
        }

        return new String(charFrazy);
    }

    @Test
    void testBaza() {
        String fraza = "J@va the be$t !123";
        String expected = "t@eb eht av$J !123";

        Assertions.assertEquals(expected, reverseOnlyLetters(fraza));
    }

    @Test
    void testOnlyLetters() {
        Assertions.assertEquals("ewq", reverseOnlyLetters("qwe"));
        Assertions.assertEquals("avaJ", reverseOnlyLetters("Java"));
    }

    @Test
    void testLettersAndNumbers() {
        Assertions.assertEquals("e1w2q", reverseOnlyLetters("q1w2e"));
        Assertions.assertEquals("1a5v6a7J", reverseOnlyLetters("1J5a6v7a"));
        Assertions.assertEquals("7a7", reverseOnlyLetters("7a7"));
    }

    @Test
    void testLettersAndZnaki() {
        Assertions.assertEquals("e*w&q", reverseOnlyLetters("q*w&e"));
        Assertions.assertEquals("a$#$v#$a$#J", reverseOnlyLetters("J$#$a#$v$#a"));

    }

    @Test
    void testSpaceOnly() {
        Assertions.assertEquals(" ", reverseOnlyLetters(" "));
    }

    @Test
    void testNull() {
        Assertions.assertNull(reverseOnlyLetters(null));
    }
}