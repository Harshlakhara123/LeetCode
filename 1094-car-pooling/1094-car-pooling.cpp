class Solution {
public:
    bool carPooling(vector<vector<int>>& trips, int capacity) {
        vector<int>pos(1001,0);
        for(auto t: trips){
            for(int i = t[1] ; i < t[2] ; i++){
                pos[i] += t[0];
                if(pos[i] > capacity)return false;
            }
        }
        return true;
    }
};