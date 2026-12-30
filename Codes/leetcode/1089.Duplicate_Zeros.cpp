class Solution {
public:
    void duplicateZeros(vector<int>& arr) {
        vector<int> result;
        for(int i=0;i<arr.size();i++)
        {
            if(arr[i]!=0){
                result.push_back(arr[i]);
            }
            else if(arr[i]==0){
                result.push_back(0);
                result.push_back(0);
            }
            if(result.size()==arr.size()){
                arr = result;
                return;
            }
            if(result.size()>arr.size()){
                result.pop_back();
                arr=result;
                return;
            }
        }
        arr=result;
    }
};