class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) return false;
        Map<Character, Integer> mapS = new HashMap<>();

        for(int i=0 ; i<s.length(); i++){
            mapS.put(s.charAt(i), mapS.getOrDefault(s.charAt(i), 0) + 1);
            mapS.put(t.charAt(i), mapS.getOrDefault(t.charAt(i), 0) - 1);
        }

        for (Map.Entry<Character, Integer> entry : mapS.entrySet()) {
            if(entry.getValue() != 0) return false; 
        }
        return true;

        // char[] chars = s.toCharArray();
        // char[] charst = t.toCharArray();

        // Arrays.sort(chars);
        // Arrays.sort(charst);

        // String s1 = new String(chars);
        // String t1 = new String(charst);

        // if(s1.equals(t1)) return true;
        // return false;
    }
}
