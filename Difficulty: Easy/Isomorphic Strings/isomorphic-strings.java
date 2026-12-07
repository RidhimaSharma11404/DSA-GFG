class Solution {
    public boolean areIsomorphic(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if(n != m) {
            return false;
        }

        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();

        for(int i = 0; i < n; i++) {
            char a = s1.charAt(i);
            char b = s2.charAt(i);

            if(map1.containsKey(a) && map1.get(a) != b) {
                return false;
            }

            if(map2.containsKey(b) && map2.get(b) != a) {
                return false;
            }

            map1.put(a, b);
            map2.put(b, a);
        }

        return true;
    }
}