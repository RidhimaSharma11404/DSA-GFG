class Solution {
    public ArrayList<Integer> factorial(int n) {
        ArrayList<Integer> arr = new ArrayList<>();
        BigInteger factorial = BigInteger.ONE;

        for (int i = 1; i <= n; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }

        for (char ch : factorial.toString().toCharArray()) {
            arr.add(ch - '0');
        }

        return arr;
    }
}