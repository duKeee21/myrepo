import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    private String reverseOnlyLetters(String input) { // Пока нейронка не помогла вычленить логику, не мог понять что тестировать.
        if (input == null)
            return null;
        if (input == "")
            return "Тут пусто :(";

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
    }

    @Test
    void testLettersAndNumbers() {
        Assertions.assertEquals("e1w2q", reverseOnlyLetters("q1w2e"));
    }

    @Test
    void testLettersAndZnaki() {
        Assertions.assertEquals("e*w&q", reverseOnlyLetters("q*w&e"));

    }

    @Test
    void testNull() {
        Assertions.assertNull(reverseOnlyLetters(null));
    }
}