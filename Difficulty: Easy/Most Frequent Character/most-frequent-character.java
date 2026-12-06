
class Solution {
    public char maxOccurringChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int max = 0;
        char ans = 'z';

        for(char ch : map.keySet()) {
            if(map.get(ch) > max || 
              (map.get(ch) == max && ch < ans)) {
                max = map.get(ch);
                ans = ch;
            }
        }

        return ans;
    }
}