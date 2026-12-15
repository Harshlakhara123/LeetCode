// The API isBadVersion is defined for you.
// bool isBadVersion(int version);

class Solution {
public:
    int firstBadVersion(int n) {
        int low = 0;
        int high = n;
        while(low <= high){
            int mid = low + (high - low)/2;
            if(isBadVersion(mid) && !isBadVersion(mid-1))return mid;
            else if(!isBadVersion(mid))low = mid+1;
            else high = mid;
        }
        return -1;
    }
};