/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

// Practice of Binary search algorithm

public class BinarySearchDemo {
    public static void main(String[] args) {
        
        int array[]={1,2,3,5,7,8,9,10,13,16,17,19,20};
        
        int index=BinarySearch(array,20);
        
       if(index!=-1){
            System.out.println("The value is found at index "+index);
        }
        else{
            System.out.println("The value is not found!");
        }
    }
    
    private static int BinarySearch(int array[],int target){
        
        int left=0;
        int right=array.length-1;
        
        while(left<=right){
            int mid=(left+right)/2;
            
            if(array[mid]==target){
                return mid;
            }
            else if(array[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
           
        }
        
        
        return -1;
    }
    
}
