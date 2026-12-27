class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> map=new HashMap<>();

        for(int i:bulbs)
        {
            map.put(i,map.getOrDefault(i,0)+1);



        }
        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            
            if (entry.getValue() % 2 != 0) {
                result.add(entry.getKey());
            }
        }

        Collections.sort(result);
        return result;
        
    }
}