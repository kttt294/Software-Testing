public class PairScore {
    public static int countPassing(int first, int second) {
        int count = 0;
        for (int score : new int[]{first, second}) {
            if (score >= 5) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countPassing(4, 5));
    }
}
