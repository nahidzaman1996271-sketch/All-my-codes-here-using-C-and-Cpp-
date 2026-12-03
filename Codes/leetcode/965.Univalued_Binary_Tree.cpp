class Solution {
public:
    int val;

    bool ok(TreeNode* root){
        if(root==NULL) return true;
        if(root!=NULL && root->val!=val) return false;

        return ok(root->left) && ok(root->right);
    }
    bool isUnivalTree(TreeNode* root) {
        if(root==NULL) return true;
        val = root->val;
        return ok(root);
    }
};