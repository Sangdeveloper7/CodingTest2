package PR.level1;

import 백준.백준_K번째수;

import java.util.HashSet;

public class PR_폰켓몬2 {

    public static int solution(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int k : nums)
            set.add(k);

        return Math.min(nums.length/2, set.size());
    }

    public static void main(String[] args){
        int[] nums1 = {3,1,2,3};
        int[] nums2 = {3,1,2,3};
        int[] nums3 = {3,1,2,3};

        System.out.println(solution(nums1));
    }
}
