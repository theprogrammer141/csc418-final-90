package pk.edu.comsats.csc418;
 
/** Personal formula for N = 90: K = (90 mod 9) + 2 = 2, C = 90 mod 13 = 12. */
public class Score {
 
    private static final int K = 2;
    private static final int C = 12;
 
    public int score(int x) {
        return x * K + C;
    }
}
