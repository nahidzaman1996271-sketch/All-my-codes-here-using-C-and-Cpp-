class Solution {
public:
    int largestSumAfterKNegations(vector<int>& nums, int k) {
        int n = nums.size();
        sort(nums.begin(),nums.end());
        int i=0;
        while(k>0 && i<n){
            if(nums[i]<0){
                nums[i]=-nums[i];
                k--;
                i++;
            }else{
                break;
            }
        }
        sort(nums.begin(),nums.end());
        if(k%2==1){
            nums[0]=-nums[0];
        }
        int sum=0;
        for(int num:nums){
            sum+=num;
        }
        return sum;
    }
};