class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>(); // whole output [[1,2,3],[2,3,1]]
        List<Integer> list = new ArrayList<>(); // Individual terms in output eg. [1,2,3]

        backtrack(nums, list, result); // function call

        return result;
    }

    public void backtrack(int[] nums, List<Integer> list, List<List<Integer>> result) {

        if (list.size() == nums.length) { 
            result.add(new ArrayList<>(list)); // if one arrangement is formed then add it to the result
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (list.contains(nums[i])) { // if that no say 1 is already present in the arrangement then skip that 
                continue;
            }
 
            list.add(nums[i]); // choose and add the no in arrangement

            backtrack(nums, list, result); // explore the number

            list.remove(list.size() - 1); // undo the last no from the arrangement to explore more possibilities
        }
    }
}
