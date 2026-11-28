
class Cards {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int totalSum = 0;

        for (int i = 0; i < n; i++) {
            totalSum += cardPoints[i];
        }

        if (k == n) {
            return totalSum;
        }

        int windowSize = n - k;
        int windowSum = 0;

        for (int i = 0; i < windowSize; i++) {
            windowSum += cardPoints[i];
        }

        int minSum = windowSum;

        for (int i = windowSize; i < n; i++) {
            windowSum += cardPoints[i];
            windowSum -= cardPoints[i - windowSize];

            minSum = Math.min(minSum, windowSum);
        }

        return totalSum - minSum;
    }
    public static void main(String[] args) {
        Cards solution = new Cards();

        int[] cardPoints1 = {1, 2, 3, 4, 5, 6, 1};
        int k1 = 3;
        System.out.println("Result of maxScore(cardPoints1, k1) = " + solution.maxScore(cardPoints1, k1));

        int[] cardPoints2 = {2, 2, 2};
        int k2 = 2;
        System.out.println("Result of maxScore(cardPoints2, k2) = " + solution.maxScore(cardPoints2, k2));

        int[] cardPoints3 = {9, 7, 7, 9, 7, 7, 9};
        int k3 = 7;
        System.out.println("Result of maxScore(cardPoints3, k3) = " + solution.maxScore(cardPoints3, k3));
    }
}
