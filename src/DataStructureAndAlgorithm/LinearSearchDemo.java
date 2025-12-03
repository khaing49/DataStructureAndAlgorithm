/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

// Practice of linear search algorithm

public class LinearSearchDemo {
    public static void main(String[] args) {
        
        int array[]={1,3,4,6,8,9,10,12,15};
        
        int index=LinearSearch(array,15);
        
        if(index!=-1){
            System.out.println("The value is found at index "+index);
        }
        else{
            System.out.println("The value is not found!");
        }
    }

    
    private static int LinearSearch(int array[],int value){
        
        for(int i=0; i<array.length; i++){
            if(array[i]==value){
                return i;
            }
        }
        
        return -1;
            }
        }

    

    


