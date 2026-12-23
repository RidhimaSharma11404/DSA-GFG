class Solution {
    String reverses(String s) {
        int n = s.length();
        char[] ch = s.toCharArray();

        int left = 0;
        int right = n - 1;

        while(left < right) {

            if(ch[left] == ' ') {
                left++;
            }
            else if(ch[right] == ' ') {
                right--;
            }
            else {
                char temp = ch[left];
                ch[left] = ch[right];
                ch[right] = temp;

                left++;
                right--;
            }
        }

        return new String(ch);
    }
}