class Solution {
public:
vector<int>parent;
vector<int>rank;
int findParent(int x){
    if(x==parent[x]){
        return x;
    }

    return parent[x]=findParent(parent[x]);
}
void Union(int x,int y){
    int Parent_x=findParent(x);
    int Parent_y=findParent(y);

    if(Parent_x == Parent_y){
        return;
    }
    if(rank[Parent_x] < rank[Parent_y]){
        parent[Parent_x]=Parent_y;
    }
    else if(rank[Parent_y] < rank[Parent_x]){
        parent[Parent_y]=Parent_x;
    }
    else{
        parent[Parent_x]=Parent_y;
        rank[Parent_y]++;
    }
}
    int makeConnected(int n, vector<vector<int>>& nums) {
        if(nums.size() < n-1){
            return -1;
        }
        parent.resize(n);
        rank.resize(n,0);
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        int totalComponent=n;
        for(auto & it : nums){
            if(findParent(it[0]) != findParent(it[1])){
                Union(it[0],it[1]);
                totalComponent--;
            }
        }
        return totalComponent-1;
    }
};