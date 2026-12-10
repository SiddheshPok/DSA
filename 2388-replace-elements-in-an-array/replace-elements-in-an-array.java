// class Solution {
//     public int[] arrayChange(int[] nums, int[][] operations) {
//         ArrayList<Integer> list = new ArrayList<>();
//         int n = nums.length;
//         int ans[] = new int[n];

//         for(int num : nums) {
//             list.add(num);
//         }

//         for(int i = 0; i < operations.length; i++) {
//             int a = operations[i][0];
//             int b = operations[i][1];

//             if(list.contains(a)) {
//                 int index = list.indexOf(a);
//                 list.set(index,b);
//             }
//         }
        
//         int k = 0;
//         for(int no : list) {
//             ans[k++] = no;
//         }

//         return ans;
//     }
// }


class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for(int[] op : operations) {
            int a = op[0];
            int b = op[1];

            int index = map.get(a);

            nums[index] = b;

            map.remove(a);
            map.put(b, index);
        }
        return nums;
    }
}
