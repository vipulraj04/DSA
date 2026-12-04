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
    int parent_x=findParent(x);
    int parent_y=findParent(y);

    if(parent_x==parent_y){
        return;
    }

    if(rank[parent_x] < rank[parent_y]){
        parent[parent_x]=parent_y;
    }
    else if(rank[parent_y] < rank[parent_x]){
        parent[parent_y]=parent_x;
    }
    else{
        parent[parent_x]=parent_y;
        rank[parent_y]++;
    }
}
    long long countPairs(int n, vector<vector<int>>& edges) {
        parent.resize(n);
        rank.resize(n,0);
        for(int i=0;i<n;i++){
            parent[i]=i;
        }

        for(auto & it: edges){
            Union(it[0],it[1]);
        }
        unordered_map<int,int>mp;
        for(int i=0;i<n;i++){
            int parent=findParent(i);

            mp[parent]++;
        }
        long long result=0;
        long long lastRemaining=n;
        for(auto & it : mp){
            long long size=it.second;

            result+=(size)*(lastRemaining-size);
            lastRemaining-=size;
        }
        return result;
    }
};