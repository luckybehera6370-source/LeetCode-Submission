class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int n = nums.length;
        printSubSet(nums,res,list,0);
        return res;
    }

    public static void printSubSet(int nums[],
        List<List<Integer>> res,List<Integer> list,int i){

            if(i == nums.length){
                res.add(new ArrayList<>(list));
                return;
            }

            list.add(nums[i]);
            printSubSet(nums,res,list,i+1);

            list.remove(list.size() - 1);
            printSubSet(nums,res,list,i+1);
    }
}