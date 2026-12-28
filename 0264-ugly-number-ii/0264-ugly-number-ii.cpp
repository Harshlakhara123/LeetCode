class Solution {
public:
    int nthUglyNumber(int n) {
        vector<int>primes = {2,3,5};
        priority_queue<long , vector<long>,greater<long>>q;
        unordered_set<long>vis;

        q.push(1);
        vis.insert(1);
        
        long curr;
        for(int i = 0 ; i < n ; i++){
            curr = q.top();
            q.pop();
            for(int prime: primes){
                long long new_ugly = curr*prime;
                if(vis.find(new_ugly) == vis.end()){
                    vis.insert(new_ugly);
                    q.push(new_ugly);
                }
            }
        }
        return (int)curr;
    }
};