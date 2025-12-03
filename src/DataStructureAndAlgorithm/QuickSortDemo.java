/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;


public class QuickSortDemo {
    
    public static void quickSort(int[]array,int low,int high){
        if(low<high){
            
            int pi=partition(array,low,high);
            
            quickSort(array,low,pi-1);
            quickSort(array,pi+1,high);
        }
    }
    
    public static int partition(int[]array,int low,int high){
        int pivot=array[high];
        int i=low-1;
        
        for(int j=low;j<high;j++){
            if(array[j]<pivot){
               i++;
               int temp=array[i];
               array[i]=array[j];
               array[j]=temp;
            }
        }
        int temp=array[i+1];
        array[i+1]=array[high];
        array[high]=temp;
        
        return i+1;
    }
    
    
    public static void main(String[] args) {
        
        int[]array={2,8,1,5,3,4,7,6};
        
        quickSort(array,0,array.length-1);
        
        for(int num:array){
            System.out.println(num);
        }
    }
    
}
