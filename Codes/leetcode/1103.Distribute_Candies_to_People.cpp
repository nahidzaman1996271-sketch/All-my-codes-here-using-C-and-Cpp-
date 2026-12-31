class Solution {
public:
    vector<int> distributeCandies(int candies, int num_people) {
        vector<int> result(num_people, 0);
        int idx = 0, candies_count = 1;

        while(candies > 0) {
            int give = min(candies, candies_count);
            result[idx] += give;
            candies -= give;
            candies_count++;

            idx++;
            if(idx == num_people) idx = 0;
        }

        return result;
    }
};