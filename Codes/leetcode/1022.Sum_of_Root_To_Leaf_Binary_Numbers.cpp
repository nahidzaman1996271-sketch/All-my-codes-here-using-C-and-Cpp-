class Solution {
public:
    int ans = 0;

    int convert(vector<int> bin) {
        int val = 0;

        for(int num : bin) {
            val = val * 2 + num;
        }

        return val;
    }

    void preorder(TreeNode* node, vector<int> bin) {
        if(node == nullptr) {
            return;
        }

        bin.push_back(node->val);

        if(!node->left && !node->right) {
            ans += convert(bin);
            return;
        }

        preorder(node->left, bin);
        preorder(node->right, bin);
    }

    int sumRootToLeaf(TreeNode* root) {
        ans = 0;
        vector<int> arr;
        preorder(root, arr);
        return ans;
    }
};