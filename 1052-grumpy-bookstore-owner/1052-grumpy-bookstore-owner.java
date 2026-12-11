class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {

        int baseSum = 0;
        int windowSum = 0;
        int max = 0;

        int i = 0;

        for (int j = 0; j < customers.length; j++) {

            if (grumpy[j] == 0) {
                baseSum += customers[j];
            } else {
                windowSum += customers[j];
            }

            if (j - i + 1 > minutes) {
                if (grumpy[i] == 1) {
                    windowSum -= customers[i];
                }
                i++;
            }

            max = Math.max(max, windowSum);
        }

        return baseSum + max;
    }
}