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

    if(parent[parent_x]==parent[parent_y]){
        return;
    }
    if(rank[parent_x]> rank[parent_y]){
        parent[parent_y]=parent_x;
    }
    else if(rank[parent_y]> rank[parent_x]){
        parent[parent_x]=parent_y;
    }
    else{
        parent[parent_x]=parent_y;
        rank[parent_x]++;
    }
}
    bool equationsPossible(vector<string>& equations) {
        parent.resize(26);
        rank.resize(26,0);
        for(int i=0;i<26;i++){
            parent[i]=i;
        }
        for(string & s: equations){
            if(s[1]=='='){
                Union(s[0]-'a',s[3]-'a');
            }
        }
        for(string & s: equations){
            if(s[1]=='!'){
                int parent1=findParent(s[0]-'a');
                int parent2=findParent(s[3]-'a');

                if(parent1 == parent2){
                    return false;
                }
            }
        }
        return true;
    }
};