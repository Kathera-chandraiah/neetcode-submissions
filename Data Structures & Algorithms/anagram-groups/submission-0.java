class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {


        List<List<String>> result = new ArrayList<>();

        Map<String,ArrayList<String>> map = new HashMap<>();

        for(int i=0;i<strs.length;i++){
          
            char[] ch = strs[i].toCharArray();

            Arrays.sort(ch);

            String s = String.copyValueOf(ch);

            if(!map.containsKey(s))
                map.put(s,new ArrayList<String>());

            map.get(s).add(strs[i]);
        }


        for(ArrayList<String> arr: map.values())
            result.add(arr);

        return result;
    }
}
