class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        for(int n : nums1){
            set.add(n);
        }
        Set<Integer> res= new HashSet<>();
        for(int i : nums2){
            if(set.contains(i)){
                res.add(i);
            }
        }
        int []r = new int[res.size()];
        int idx = 0;
        for( int i : res){
            r[idx++] = i;
        }
        return r;
    }
}