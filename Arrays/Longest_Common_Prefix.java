/*
📌 Problem: Longest Common Prefix

Write a function to find the longest common prefix string
amongst an array of strings.

If there is no common prefix, return an empty string "".

🔸 Example:
Input: ["flower","flow","flight"]
Output: "fl"

*/

package Arrays;

import java.util.*;

class Longest_Common_Prefix {
    public String longestCommonPrefix(String[] strs) {
        if(strs==null|| strs.length==0){
            return "";
        
        }
        String prefix=strs[0];
        for(int i=1;i<strs.length;i++){
            while(strs[i].indexOf(prefix)!=0){
                prefix=prefix.substring(0,prefix.length()-1);
                if(prefix.isEmpty()){
                    return "";
                }
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        Longest_Common_Prefix s = new Longest_Common_Prefix();
        String[] strs = {"flower","flow","flight"};
        System.out.println(s.longestCommonPrefix(strs));
    }
}