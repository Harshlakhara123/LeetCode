class NumArray {
    vector<int> segTree;
    int n;

    void buildTree(int i, int l, int r, vector<int>& arr) {
        if (l == r) {
            segTree[i] = arr[l];
            return;
        }

        int mid = l + (r-l)/2;

        buildTree(2*i+1, l, mid, arr);
        buildTree(2*i+2, mid+1, r, arr);

        segTree[i] = segTree[2*i+1] + segTree[2*i+2];
    }

    void updateTree(int i, int l, int r, int index, int val) {
        if (l == r) {
            segTree[i] = val;
            return;
        }

        int mid = l + (r-l)/2;

        if (index <= mid) {
            updateTree(2*i+1, l, mid, index, val);
        }
        else {
            updateTree(2*i+2, mid+1, r, index, val);
        }

        segTree[i] = segTree[2*i+1] + segTree[2*i+2];
    }

    int query(int left, int right, int l, int r, int i) {
        if (right < l || left > r)
            return 0;

        if (left <= l && r <= right)
            return segTree[i];

        int mid = l + (r-l)/2;

        int leftSum = query(left, right, l, mid, 2*i+1);
        int rightSum = query(left, right, mid+1, r, 2*i+2);

        return leftSum + rightSum;
    }
public:
    NumArray(vector<int>& nums) {
        n = nums.size();
        segTree.resize(4*n);
        buildTree(0, 0, n-1, nums);
    }
    
    void update(int index, int val) {
        updateTree(0,0,n-1,index,val);
    }
    
    int sumRange(int left, int right) {
        return query(left,right,0,n-1,0);
    }
};

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray* obj = new NumArray(nums);
 * obj->update(index,val);
 * int param_2 = obj->sumRange(left,right);
 */