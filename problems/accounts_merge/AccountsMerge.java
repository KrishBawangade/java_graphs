package problems.accounts_merge;

import java.util.*;

public class AccountsMerge {

    public static List<List<String>> accountsMerge(List<List<String>> accounts) {
        DisjointSetUnionByRank ds = new DisjointSetUnionByRank(accounts.size());

        Map<String, Integer> map = new HashMap<>();
        Map<Integer, List<String>> mergedMap = new HashMap<>();

        List<List<String>> mergedAccounts = new ArrayList<>();

        // construct map and perform operations using Disjoint Set
        for(int i=0; i<accounts.size(); i++){
            List<String> account = accounts.get(i);
            for(int j=1; j<account.size(); j++){
                String email = account.get(j);
                if(map.containsKey(email)){
                    ds.unionByRank(map.get(email), i);
                }else{
                    map.put(email, i);
                }
            }
        }

        // Merge Accounts
        for(Map.Entry<String, Integer> entry: map.entrySet()){
            int ultP = ds.findUParent(entry.getValue());

            mergedMap.computeIfAbsent(ultP, k -> new ArrayList<>()).add(entry.getKey());
        }

        // create final merged accounts and sort emails
        for(Map.Entry<Integer, List<String>> entry: mergedMap.entrySet()){
            List<String> list = new ArrayList<>();
            List<String> emails = entry.getValue();
            String name = accounts.get(entry.getKey()).get(0);
            Collections.sort(emails);

            list.add(name);
            list.addAll(emails);

            mergedAccounts.add(list);
        }

        return mergedAccounts;
    }
    public static void main(String[] args){
        List<List<String>> accounts = new ArrayList<>();

        accounts.add(Arrays.asList(new String[] {"John","johnsmith@mail.com","john_newyork@mail.com"}));
        accounts.add(Arrays.asList(new String[] {"John","johnsmith@mail.com","john00@mail.com"}));
        accounts.add(Arrays.asList(new String[] {"Mary","mary@mail.com"}));
        accounts.add(Arrays.asList(new String[] {"John","johnnybravo@mail.com"}));

        System.out.println(accountsMerge(accounts));
    }
}
