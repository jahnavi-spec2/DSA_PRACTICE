// Problem No 283
//Move Zeros to End
//Concept: Two Pointer
// Time: O(n), Space: O(1)

import java.util.*;


public class MoveZeros{
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int arr[]= new int[n];
        for(int i=0;i<n; i++){
            
            arr[i]= sc.nextInt();
        }
    MoveZerosToEnd(arr);
        System.out.println(Arrays.toString(arr));

    }
        static void MoveZerosToEnd(int arr[]){
          int i=0;
          for(int j=0;j< arr.length;j++){
            if(arr[j]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
            }
          }  
          
        }
    }
