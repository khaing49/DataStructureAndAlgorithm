/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

/**
 *
 * @author Admin
 */
public class SelectionSortDemo {
    public static void main(String[] args) {
       int[]array={2,4,3,7,1,9,8,12,11,6,5,10};
        
        SelectionSort(array);
        
        for(int i: array){
            System.out.print(i);
        }
    }
    
    public static void SelectionSort(int[]array){
        
        int minIndex;
        int temp;
        
        for(int i=0; i<array.length-1; i++){
            minIndex=i;
           
            for(int j=i+1; j<array.length; j++){
               
               if(array[minIndex]>array[j]){
                   minIndex=j;
               }
            }
            
            temp=array[i];
            array[i]=array[minIndex];
            array[minIndex]=temp;
            
           
            
        }
        
    }
    
}
