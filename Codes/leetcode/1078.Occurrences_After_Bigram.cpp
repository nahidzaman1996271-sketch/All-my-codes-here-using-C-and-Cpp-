
class Solution {
public:
    vector<string> findOcurrences(string text, string first, string second) {
        vector<string> store;
        vector<string> ans;
        string res = "";

        for(int i = 0; i <= text.size(); i++) {
            if(i == text.size() || text[i] == ' ') {
                store.push_back(res);
                res = "";
            }
            else {
                res = res + text[i];
            }
        }

        for(int i = 0; i + 2 < store.size(); i++) {
            if(store[i] == first && store[i+1] == second) {
                ans.push_back(store[i+2]);
            }
        }

        return ans;
    }
};
