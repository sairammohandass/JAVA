package org.example;

import java.util.HashMap;
import java.util.Map;

public class Hash_map_topK {
    public static void main(String[] args) {
        int [] arr={1,1,1,5,5,6,666,6,2,2,3};
        int k=2;
        Map<Integer,Integer> mapi=new HashMap<>();
        for(int i =0;i<arr.length;i++){

            if(mapi.containsKey(arr[i])){
                mapi.put(arr[i], mapi.get(arr[i]) + 1 );
            }else{
                mapi.put(arr[i],1);
            }

        }
        System.out.println(mapi);

    }
}
