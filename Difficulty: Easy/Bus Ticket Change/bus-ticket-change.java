class Solution {
    public boolean canServe(int[] arr) {
        int five = 0;
        int ten = 0;

        for (int bill : arr) {

            if (bill == 5) {
                five++;
            }

            else if (bill == 10) {
                if (five < 1) {
                    return false;
                } else {
                    five--;
                    ten++;
                }
            }

            else if (bill == 20) {
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false;
                }
            }
        }

        return true;
    }
}