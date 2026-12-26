class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        // HashMap<Integer,Integer> map = new HashMap<>();
        // for(int num : bulbs) {
        //     map.put(num, map.getOrDefault(num, 0) + 1);
        // }
        
        // for(Map.Entry<Integer,Integer> en : map.entrySet()) {
        //     if(en.getValue() % 2 == 1) {
        //         ans.add(en.getKey());
        //     }
        // }
        // Collections.sort(ans);
        // return ans;

        boolean arr[] = new boolean[101];

        for(int num : bulbs) {
            arr[num] = !arr[num];
        }
        for (int i = 1; i <= 100; i++) {
            if (arr[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}