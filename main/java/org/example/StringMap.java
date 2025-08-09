package org.example;

import java.util.HashMap;
import java.util.Map;

public class StringMap {
    public static void main(String[] args) {

        String s=" ";
        Map<Character,Integer> mapi = new HashMap<>();
        for (int i = 0; i < s.length() ; i++) {
            if(mapi.containsKey((s.charAt(i)))){
                mapi.put((s.charAt(i)),mapi.get((s.charAt(i)))+1 );
            }else{
                mapi.put((s.charAt(i)),1);
            }
//            System.out.println(s.charAt(i));
        }
        System.out.println(mapi);



    }
}
