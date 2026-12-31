class Solution {
    void update(int idx ,int i , int l , int r , vector<int>&segTree){
        if(l == r){
            segTree[i] = 1;
            return;
        }
        int mid = l + (r - l)/2;
        if(idx <= mid){
            update(idx , 2*i+1,l,mid,segTree);
        }
        else{
            update(idx , 2*i+2 , mid+1 , r , segTree);
        }
        segTree[i] = segTree[2*i+1] + segTree[2*i+2];
    }
    int query(int qs , int qe , int i , int l , int r , vector<int>&segTree){
        if(qs > r || qe < l || qs > qe)return 0;
        if(qs <= l && qe >= r)return segTree[i];
        int mid = l + (r - l)/2;
        int left = query(qs,qe,2*i+1,l,mid,segTree);
        int right = query(qs,qe,2*i+2,mid+1,r,segTree);
        return left+right;
    }
public:
    long long goodTriplets(vector<int>& nums1, vector<int>& nums2) {
        int n = nums1.size();
        long long ans = 0;
        unordered_map<int,int>mp;
        vector<int>segTree(4*n,0);
        for(int i = 0 ; i < n ; i++){
            mp[nums2[i]] = i;
        }
        for(int i = 0 ; i < n ; i++){
            int idx = mp[nums1[i]];
            int leftCommon = query(0,idx-1,0,0,n-1,segTree);
            int leftUncommon = i - leftCommon;
            int rightCommon = n - 1 - idx - leftUncommon;
            ans += ((long long)leftCommon*rightCommon);
            update(idx,0,0,n-1,segTree);
        }
        return ans;
    }
};