package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ceilingnumber {
    public static void main(String[] args) {

        int[] arr={2,3,5,9,14,16,18}; // ceiling of 2 is smallest number greater or equal to target


        int target = 4;
        System.out.println(binary(arr,target,0,arr.length-1));
    }

    public static int binary(int[] arr, int target,int start,int end){
        //  System.out.println(mid);
        while (start<=end) {//
            int mid = (start + end) / 2;
            if (arr[mid]>target){//
                end=mid-1;
            }else if (arr[mid]<target){//

                start = mid+1;
            }else{
                if (arr[mid]==target){
                    return  mid;
                }
            }
        }
        return arr[start];


    }
}
