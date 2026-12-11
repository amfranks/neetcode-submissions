class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> numsVisited = new HashSet<>();

        for (int num : nums) {
            if (numsVisited.contains(num)) {
                return true;
            }

            numsVisited.add(num);
        }

        return false;
    }
}