package com.leetcode.medium.trie;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

//#1268
//refer https://share.gemini.google/bGM6FfNfHaiN for corrections to original solution
public class SearchSuggestionsSystem {
    public static void main(String[] args) {
        String[] products = new String[]{"mobile", "mouse", "moneypot", "monitor", "mousepad"};
        String searchWord = "mouse";
        System.out.println(suggestedProducts(products,searchWord));
    }

    public static List<List<String>> suggestedProducts(String[] products, String searchWord) {
        //TreeSet<String> treeSet = new TreeSet<>(String::compareTo);
        Trie trie = new Trie();
        for(String product : products) {
            trie.insert(product);
        }
        List<List<String>> result = new ArrayList<>();
        StringBuilder sb = new StringBuilder(searchWord.length());
        for(int i=0;i<searchWord.length();i++) {
            char ch = searchWord.charAt(i);
            sb.append(ch);
            TrieNode node = trie.findNode(sb.toString());
            List<String> list = new ArrayList<>(3);
            if(node != null) {
                search(node,new StringBuilder(sb),list);
            }
            result.add(list);
        }
        return result;
    }

    //String[] products = new String[]{"mobile", "mouse", "moneypot", "monitor", "mousepad"};
    //String searchWord = "mouse";
    //node = 'm'
    //node = 'mo'
    //node = 'mou'
    public static void search(TrieNode node,StringBuilder sb,List<String> list) {
        if(node == null || list.size() == 3) {
            return;
        }
        if(node.isEndOfWord) {
            list.add(sb.toString());
            if(list.size() == 3) {
                return;
            }
        }
        for(int i=0;i<26;i++) {
            if(node.children[i] != null) {
                char ch = (char)('a'+i);
                sb.append(ch);
                search(node.children[i],sb,list);
                sb.deleteCharAt(sb.length()-1);
                if(list.size() == 3)return;
            }
        }
    }
}

