class Solution {
public:
    void sortColors(vector<int>& nums) {
        int n = nums.size();
        int i = 0;
        int j = nums.size() - 1;
        int mid = 0;
        while(i < j && mid <= j){
            if(nums[mid] == 2){
                swap(nums[mid],nums[j]);
                if(nums[mid] == 0){
                    swap(nums[mid],nums[i]);
                    i++;
                    mid++;
                }
                j--;
            }
            else if(nums[mid] == 0){
                swap(nums[mid],nums[i]);
                i++;
                mid++;
            }
            else mid++;

        }
    }
};