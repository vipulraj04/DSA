/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int getPeak(MountainArray mountainArr){
        int low=0;
        int n=mountainArr.length();
        int high=n-1;
        while(low< high){
            int mid=low+(high-low)/2;
            if(mountainArr.get(mid)<mountainArr.get(mid+1)){
                low=mid+1;
            }
            else{
                high=mid;
            }
        }
        return low;
    }
    public int binarySearch(MountainArray mountainArr,boolean isAscending,int low,int high,int target){
        while(low<=high){
            int mid=low+(high-low)/2;
            int mean=mountainArr.get(mid);
            if(mean==target){
                return mid;
            }
            if(isAscending){
                if(mean<target){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
            else{
                if(target > mean){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
        }
        return -1;
    }
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n=mountainArr.length();

        int peak=getPeak(mountainArr);
        int res=binarySearch(mountainArr,true,0,peak,target);
        if(res!=-1){
            return res;
        }

        return binarySearch(mountainArr,false,peak+1,n-1,target);
    }
}