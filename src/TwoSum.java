import java.util.HashMap;

public class TwoSum {
        public int[] twoSum(int [] nums, int target){
            HashMap<Integer, Integer> map = new HashMap<>();
            int resto;
            for(int i=0;i<nums.length;i++){
                resto=target-nums[i];
                if(map.containsKey(resto)){
                    return new int []{map.get(resto),i};
                }
                else{
                    map.put(nums[i],i);
                }
            }
            return new int[]{};
        }
    }



