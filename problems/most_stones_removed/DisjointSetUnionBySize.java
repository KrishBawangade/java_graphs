package problems.most_stones_removed;

import java.util.*;

public class DisjointSetUnionBySize {
    List<Integer> size;
    List<Integer> parent;

    public DisjointSetUnionBySize(int n){
        size = new ArrayList<>();
        parent = new ArrayList<>();

        for(int i=0; i<=n; i++){
            size.add(1);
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

    public void unionBySize(int u, int v){
        int ultp_u = findUParent(u);
        int ultp_v = findUParent(v);

        if(ultp_u == ultp_v){
            return;
        }

        if(size.get(ultp_v)>size.get(ultp_u)){
            parent.set(ultp_u, ultp_v);
            
            int sizeV = size.get(ultp_v);
            int sizeU = size.get(ultp_u);

            size.set(ultp_v, sizeV+sizeU);
        }else{
           parent.set(ultp_v, ultp_u);
            
            int sizeV = size.get(ultp_v);
            int sizeU = size.get(ultp_u);

            size.set(ultp_u, sizeU+sizeV);
        }
    }
}
