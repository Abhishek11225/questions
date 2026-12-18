class Solution {
    public int bagOfTokensScore(int[] nums, int power) {
        Arrays.sort(nums);
        int start=0;
        int end=nums.length-1;
        int score=0;
        int max=0;

        while(start<=end){
            if(power>=nums[start]){
                power-=nums[start];
                score++;
                start++;
                max=Math.max(max,score);


            }
            else if(score>0){
                    power+=nums[end];
                    end--;
                    score--;
                }
                 else{
                break;
            }
            }
           

        return max;

        }



    }
