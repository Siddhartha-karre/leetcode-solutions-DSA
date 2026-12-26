class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> freq = new HashMap<>();
        for(Integer bulb: bulbs) freq.put(bulb, freq.getOrDefault(bulb, 0)+1);
        List<Integer> res = new ArrayList<>();
        for(Map.Entry<Integer, Integer> val: freq.entrySet()){
            if(val.getValue()%2 == 1) res.add(val.getKey());
        }
        Collections.sort(res);
        return res;
    }
}