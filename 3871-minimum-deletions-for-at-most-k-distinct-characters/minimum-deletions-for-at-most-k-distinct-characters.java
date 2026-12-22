class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        if(map.size() <= k) {
            return 0;
        }
        List<Integer> list = new ArrayList<>();
        for(int value : map.values()) {
            list.add(value);
        }
        Collections.sort(list);

        int count = 0;

        for (int i = 0; i < map.size() - k; i++) {
            count += list.get(i);
        }
        return count;
    }
}