/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

/**
 *
 * @author Admin
 */
public class BubbleSortDemo {
    public static void main(String[] args) {
        
        int[]array={2,4,3,7,1,9,8,12,11,6,5,10};
        
        BubbleSort(array);
        
        for(int i: array){
            System.out.print(i);
        }
    }
    
    public static void BubbleSort(int []array){
        
        int temp;
        
        for(int i=0; i<array.length-1; i++){
  
          for(int j=0; j<array.length-i-1; j++){
            if(array[j]>array[j+1]){
                temp=array[j];
                array[j]=array[j+1];
                array[j+1]=temp;
            }
            
            for(int k:array){
                System.out.print(k);
            }
            
                System.out.println();
          }
          
            System.out.println("------------");
        }
        
        
    }
    
}
