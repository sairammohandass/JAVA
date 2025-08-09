package org.example;

public class Recurcive_BinarySearch {
    public static void main(String[] args) {

        int[] arr={1,3,5,6}; //
        int target = 55;
        System.out.println(binary(arr,target,0,arr.length-1));
    }

    private static int binary(int[] arr, int target, int start, int end ) {


        if (start>end){
            return -1;
        }

        int mid =(start+end)/2;//3
        if( arr[mid] ==target){
            return mid;
        }else if(target<arr[mid]){
            end=mid-1;
        }else {
            start = mid+1;
        }

        return binary(arr,target,start,end);
    }
}
