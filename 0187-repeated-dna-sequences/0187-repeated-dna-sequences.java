class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> ans =new ArrayList<>();
        HashMap<String,Integer> map = new HashMap<>();
        int i=0;
        int j=10;
        while(j<=s.length()){
            String sub = s.substring(i,j);
            map.put(sub,map.getOrDefault(sub,0)+1);

            if(map.get(sub)==2){
                ans.add(sub);
            }
            i++;
            j++;
        }
return ans;
    }
}