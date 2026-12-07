package problems.number_of_operations_make_network_connected;

import java.util.*;

public class DisjointSetUnionByRank {
    List<Integer> rank;
    List<Integer> parent;

    public DisjointSetUnionByRank(int n){
        rank = new ArrayList<>();
        parent = new ArrayList<>();

        for(int i=0; i<n; i++){
            rank.add(0);
            parent.add(i);
        }
    }

    public int findUParent(int node){
        if(parent.get(node) == node){
            return node;
        }

        int ultP = findUParent(parent.get(node));
        parent.set(node, ultP);

        return parent.get(node);
    }

    public void unionByRank(int u, int v){
        int ultp_u = findUParent(u);
        int ultp_v = findUParent(v);

        if(ultp_u == ultp_v){
            return;
        }

        if(rank.get(ultp_u)>rank.get(ultp_v)){
            parent.set(ultp_v, ultp_u);
        }else if(rank.get(ultp_v) > rank.get(ultp_u)){
            parent.set(ultp_u, ultp_v);
        }else{
            parent.set(ultp_v, ultp_u);
            int rankU = rank.get(ultp_u);
            rank.set(ultp_u, rankU+1);
        }
    }

}
