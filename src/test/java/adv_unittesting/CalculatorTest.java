package adv_unittesting;

import com.sparta.af.Calculator;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
public class CalculatorTest {
    @Test
    void given2And6_Add_Returns8Pt0() {
        Calculator calc = new Calculator(6, 2);
        assertEquals(8.0, calc.add());

        assertThat(calc.add(), is(8.0));

        // These are equivelant to the above
        assertThat("Failed",calc.add(), is(Matchers.equalTo(8.0)));
        assertThat(calc.add(), equalTo(8.0));

    }

    @Test
    void given6And3_DivisibleBy_ReturnsTrue() {
        Calculator calc = new Calculator(6, 2);
        Assertions.assertTrue(calc.divisibleBy());
        assertThat(calc.divisibleBy(), is(true));
    }

    @Test
    void given7And3_DivisibleBy_ReturnsFalse() {
        Calculator calc = new Calculator(7, 3);
        Assertions.assertFalse(calc.divisibleBy());
        assertThat(calc.divisibleBy(), is(false));
    }

    @Test
    void given7And3_ToString_OutputContainsCalculator() {
        Calculator calc = new Calculator(7, 3);
        Assertions.assertTrue(calc.toString().contains("Calculator"));
        assertThat(calc.toString(), containsString("Calculator"));
    }
    void moreStringMatchers(){
        var testString = "The quick brown fox jumps over the lazy dog";
        assertThat(testString, startsWith("The"));
        assertThat(testString, endsWith("dog"));
        assertThat(testString.toLowerCase(), containsString("the quick"));
        assertThat(testString, stringContainsInOrder("quick", "jumps", "lazy"));
        assertThat(testString, not(isEmptyOrNullString()));
    }
}
