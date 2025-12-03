 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

/**
 *
 * @author Admin
 */
public class InsertionSortDemo {
    public static void main(String[] args) {
        int[]array={2,4,3,7,1,9,8,12,11,6,5,10};
        
        InsertionSort(array);
        
        for(int i: array){
            System.out.print(i);
        }
    }
    
    public static void InsertionSort(int []array){
        int temp;
      
        for(int i=1; i<array.length; i++){
           temp=array[i];
           int j=i-1;
           
           while(j>=0 && array[j]>temp){
               array[j+1]=array[j];
               j--;
           }
           array[j+1]=temp;
        

        }
          
        }
     
        
        
        
                
                
    }

       
    
    

