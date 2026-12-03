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

    if(parent_x == parent_y){
        return;
    }

    if(rank[parent_x] > rank[parent_y]){
        parent[parent_y]=parent_x;
    }
    else if(rank[parent_x] < rank[parent_y]){
        parent[parent_x]=parent_y;
    }
    else{
        parent[parent_y]=parent_x;
        rank[parent_y]++;
    }
}
    vector<bool> friendRequests(int n, vector<vector<int>>& restrictions, vector<vector<int>>& requests) {
        parent.resize(n);
        rank.resize(n,0);
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        vector<bool>result;

        for(auto & it : requests){
            int u=it[0];
            int v=it[1];

            int rootu=findParent(u);
            int rootv=findParent(v);

            bool canBeFriends=true;
            if(rootu!=rootv){
                for(auto & it: restrictions){
                    int parentx=findParent(it[0]);
                    int parenty=findParent(it[1]);

                    if((parentx==rootu && parenty==rootv) || (parenty==rootu && parentx==rootv)){
                        canBeFriends=false;
                        break;
                    }
                }
            }
            if(canBeFriends){
                Union(u,v);
            }
            result.push_back(canBeFriends);
        }
        return result;
    }
};