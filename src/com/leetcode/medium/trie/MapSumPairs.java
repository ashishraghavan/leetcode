package com.leetcode.medium.trie;

import java.util.HashMap;
import java.util.Map;

//#677
//refer https://share.gemini.google/n3ZczYiraOkW for intuitive solution!!! Read the last part
public class MapSumPairs {
    public static void main(String[] args) {
        MapSum mapSum = new MapSum();
        mapSum.insert("apple",3);
        System.out.println(mapSum.sum("ap")); //3
        mapSum.insert("app",2);
        System.out.println(mapSum.sum("ap")); //5
    }

    static class MapSum {

        Map<String,Integer> map;
        Trie trie;
        public MapSum() {
            this.map = new HashMap<>();
            trie = new Trie();
        }

        public void insert(String key, int val) {
            trie.insert(key);
            map.put(key,val);
        }


        //trie = ["apple","app"], map = {{apple,3},{app,2}}
        //prefix = "ap"
        //insert key into trie, add to map with value = val
        //search trie if prefix exists - if yes, traverse trie starting from the matched node but don't stop at last char of prefix,
        //continue traversing, building the key(appending characters pointed to by trie) & checking if map.contains(key) &
        // adding to a variable(result) if it does

        //ex. prefix = ap, TrieNode srchNode = trie.findNode(prefix), if srchNode == null return 0 else
        //recSearch(srchNode)
        //
        // else recursively traverse trie starting
        //from srchNode till endOfWord = true. While traversing
        public int sum(String prefix) {
            TrieNode node = trie.findNode(prefix);
            if(node == null)return 0;
            //should we build string resulting from findNode(prefix)?
            return recSearch(node,new StringBuilder(prefix));
        }

        //trie = ["apple","app"], map = {{apple,3},{app,2}}
        //prefix = "ap"
        //
        public int recSearch(TrieNode node,StringBuilder curr) {
            int total = 0;
            String candidate = curr.toString();
            if(this.map.containsKey(candidate)) {
                total += this.map.get(candidate);
            }
            for(int i=0;i<26;i++) {
                if(node.children[i] != null) {
                    //curr.append(node.children[i]);//doubtful!!
                    curr.append((char)('a'+i));
                    total += recSearch(node.children[i],curr);
                    curr.deleteCharAt(curr.length()-1);
                }
            }
            return total;
        }
    }
}
