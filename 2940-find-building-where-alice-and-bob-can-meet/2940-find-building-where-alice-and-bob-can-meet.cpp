class Solution {
    void buildTree(int i , int l , int r , vector<int>& nums , vector<int>& segTree){
        if(l == r){
            segTree[i] = l;
            return;
        }
        int mid = l + (r-l)/2;
        buildTree(2*i+1,l,mid,nums,segTree);
        buildTree(2*i+2,mid+1,r,nums,segTree);
        int left = segTree[2*i+1];
        int right = segTree[2*i+2];
        if(nums[left] >= nums[right]){
            segTree[i] = left;
        }
        else segTree[i] = right;
    }
    int query(int i , int l , int r , int qs , int qe ,vector<int>& nums, vector<int>& segTree){
        if(qs > r || qe < l){
            return -1;
        }
        else if(qs <= l && qe >= r){
            return segTree[i];
        }
        int mid = l + (r-l)/2;
        int left = query(2*i+1,l,mid,qs,qe,nums,segTree);
        int right = query(2*i+2,mid+1,r,qs,qe,nums,segTree);
        if(left == -1)return right;
        if(right == -1)return left;
        if(nums[left] >= nums[right]){
            return left;
        }
        else return right;
    }
public:
    vector<int> leftmostBuildingQueries(vector<int>& heights, vector<vector<int>>& queries) {
        int n = heights.size();
        vector<int>ans;
        vector<int>segTree(4*n);
        buildTree(0,0,n-1,heights,segTree);
        for(auto q: queries){
            if(q[0] > q[1])swap(q[0],q[1]);
            if(q[0] == q[1] || heights[q[1]] > heights[q[0]])ans.push_back(q[1]);
            else{
                int l = q[1]+1;
                int r = n-1;
                while(l<r){
                    int mid = l + (r-l)/2;
                    int res = query(0,0,n-1,l,mid,heights,segTree);
                    if(res == -1 || heights[res] <= heights[q[0]])l = mid+1;
                    else r = mid;
                }
                if(l < n && heights[l] > heights[q[0]])ans.push_back(l);
                else ans.push_back(-1);
            }
        }
        return ans;
    }
};