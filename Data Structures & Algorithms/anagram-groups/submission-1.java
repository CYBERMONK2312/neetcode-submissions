class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        // for(String str : strs){
        //     char[] strChar =   str.toCharArray();
        //     Arrays.sort(strChar);
        //     String sortedStr = new String(strChar);
        //     map.putIfAbsent(sortedStr, new ArrayList<String>());
        //     map.get(sortedStr).add(str);
        // }

        for(String str:strs){
            char []ch=str.toCharArray();
            Arrays.sort(ch);
            String key=new String(ch);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(str);
        }

        return new ArrayList<>(map.values());
    }
}
