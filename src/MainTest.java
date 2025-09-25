import org.junit.Before;
import org.junit.Test;

import java.io.IOException;

public class MainTest {
    @Before
    public void testBefore(){
        Main.isRunningTest = true;
    }

    @Test
    public void testMain() throws IOException {
        Main.main(null);
    }
}
