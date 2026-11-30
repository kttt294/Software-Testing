import static org.junit.Assert.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.Test;

public class PairScoreStatementTest {
    @Test
    public void demoPrintsOnePassingScore() throws Exception {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream capture = new PrintStream(output, true, "UTF-8")) {
            System.setOut(capture);
            PairScore.main(new String[0]);
        } finally {
            System.setOut(original);
        }
        assertEquals("1" + System.lineSeparator(), output.toString("UTF-8"));
    }
}
