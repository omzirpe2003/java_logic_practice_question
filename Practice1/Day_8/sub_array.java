package Day_8;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class sub_array {
    void subArray(String s){
        char []ch = s.toCharArray();
        int maxLen=0;
        for(int i =0 ;i<ch.length;i++){
            String subArray="";
            HashSet<Integer> hash = new HashSet<>(255);
            int len= 0;
            for(int j = i ;j<ch.length;j++){
                subArray = subArray+ch[j];
                if(hash.contains((int)ch[j])){
                    break;
                }
                len = j-i+1;
                if(maxLen<len)
                    maxLen= len;

                hash.add((int)ch[j]);

            }
            System.out.println("Sub Array is: "+subArray);
        }
        System.out.println(maxLen);
    }

    int largSubArray(String s){
        int maxLen = 0;
        int l = 0;
        int r = 0;
        char []ch=s.toCharArray();
        HashMap<Character,Integer> map=new HashMap<>();
        while(r<ch.length){
            
            if(map.containsKey(ch[r]))
                l = map.get(ch[r])+1;
                    
                
            map.put(ch[r],r);
            int len = r-l+1;
            if(maxLen<len){
                maxLen=len;
            }
                
            r++;
        }


        return maxLen;
    }

    // Permutation in String
    boolean permutationInString(String s1,String s2){
        int arr1[]=new int[26];
        int arr2[]=new int[26];

        if(s1.length()>s2.length())
            return false;
        

        for(int i =0;i<s1.length();i++){
            arr1[s1.charAt(i)-'a']++;
            arr2[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(arr1, arr2))
            return true;

        for(int i = s1.length();i<s2.length();i++){


            //Add   
            arr2[s2.charAt(i)-'a']++;

            //remove
            arr2[s2.charAt((i -s1.length() ))-'a']--;
        
            if(Arrays.equals(arr1, arr2)){
                return true;
            }
        
        }
        
        return false;
    }

    int secLarge(int []arr){
        int large=Integer.MIN_VALUE;
        int secLarge = Integer.MIN_VALUE;
        for(int i =0;i<arr.length;i++){
            if(arr[i]>large){
                secLarge=large;
                large=arr[i];
               
            }
            if(arr[i]<large && arr[i]>secLarge && large != secLarge)
                secLarge=arr[i];
            
        }
        System.out.println(large);
        System.out.println(secLarge);

        return secLarge;
    }



    public static void main(String[] args) {
        sub_array obj= new sub_array();
        //System.out.println(obj.permutationInString("zb","abcabcbb"));
        int []arr={7,1,5,10};
        obj.secLarge(arr);
    }
}
