class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) {
            return false;
        }

        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();

        HashMap<Character, Integer> a = new HashMap<>();
        HashMap<Character, Integer> b = new HashMap<>();

        for(char ch : arr1) {
            a.put(ch, a.getOrDefault(ch, 0) + 1);
        }

        for(char ch : arr2) {
            b.put(ch, b.getOrDefault(ch, 0) + 1);
        }

        return a.equals(b);
    }
}
