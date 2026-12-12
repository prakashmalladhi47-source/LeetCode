class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int total = 0, sum = 0;
        for(int i=0; i<n; i++){
            total += cardPoints[i];
        }

        int wind = n-k;
        for(int i=0; i<wind; i++){
            sum += cardPoints[i];
        }
        int maxsum = sum;

        for(int i=wind; i<n; i++){
            sum = sum - cardPoints[i-wind];
            sum = sum + cardPoints[i];
            maxsum = Math.min(maxsum,sum);
        }
        return total - maxsum; 
    }
}
















