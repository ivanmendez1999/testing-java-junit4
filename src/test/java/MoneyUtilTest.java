import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class MoneyUtilTest {

    @Before
    public void before() throws Exception {
    }

    @Test
    public void testMoney () {
        String money = MoneyUtil.format(1000);
        assertEquals("$1000.00", money);
    }

    @Test
    public void testNegativeMoney () {
        String money = MoneyUtil.format(-1000.0);
        assertEquals("-$1000.00", money);
    }

    @Test
    public void testEuroMoney () {
        String money = MoneyUtil.format(-1000.0, "€");
        assertEquals("-€1000.00", money);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNotNullExceptionMoney () {
        MoneyUtil.format(-1000.0, null);

    }
}