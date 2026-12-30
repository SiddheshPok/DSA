class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String s : arr) {
            map.put(s,map.getOrDefault(s,0)+1);
        }
        int count = 0;
        // HashMap Does not maintain the Insertion Order!!!
        // for(Map.Entry<String,Integer> en : map.entrySet()) {
        //     int value = en.getValue();
        //     if(value == 1) count++;
        //     if(count == k) sb.append(en.getKey());
        // }
        for(String s : arr) {
            if(map.get(s) == 1) count++;
            if(count == k) return s;
        }
        return "";
    }
}