package pk.edu.comsats.csc418;
 
import static org.junit.jupiter.api.Assertions.assertEquals;
 
import org.junit.jupiter.api.Test;
 
class ScoreTest {
 
    private final Score score = new Score();
 
    @Test
    void scoreOfFive() {
        assertEquals(22, score.score(5));
    }
 
    @Test
    void scoreOfZeroIsTheConstant() {
        assertEquals(12, score.score(0));
    }
 
    @Test
    void scoreOfTen() {
        assertEquals(32, score.score(10));
    }
 
    @Test
    void scoreOfNegativeNumber() {
        assertEquals(6, score.score(-3));
    }
}
