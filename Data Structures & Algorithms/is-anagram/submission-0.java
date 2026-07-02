class Solution {
    public boolean isAnagram(String s, String t) {
        // Map<Character, Integer> mapS = new HashMap<>();
        // Map<Character, Integer> mapT = new HashMap<>();

        // for(int i=0 ; i<s.length(); i++){
        //     mapS.put(s.charAt(i), mapS.getOrDefault(s.charAt(i), 0) + 1);
        // }
        // for(int i=0 ; i<t.length(); i++){
        //     mapT.put(t.charAt(i), mapT.getOrDefault(t.charAt(i), 0) + 1);
        // }

        // return true;


        char[] chars = s.toCharArray();
        char[] charst = t.toCharArray();

        Arrays.sort(chars);
        Arrays.sort(charst);

        String s1 = new String(chars);
        String t1 = new String(charst);

        if(s1.equals(t1)) return true;
        return false;
    }
}
