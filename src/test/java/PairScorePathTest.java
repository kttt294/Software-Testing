import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class PairScorePathTest {
    @Test
    public void neitherPasses() {
        assertEquals(0, PairScore.countPassing(4, 4));
    }

    @Test
    public void onlySecondPasses() {
        assertEquals(1, PairScore.countPassing(4, 5));
    }

    @Test
    public void onlyFirstPasses() {
        assertEquals(1, PairScore.countPassing(5, 4));
    }

    @Test
    public void bothPass() {
        assertEquals(2, PairScore.countPassing(5, 5));
    }
}
