/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

/**
 *
 * @author Admin
 */
public class Stack {
    
    int sp=-1;
    int[]stack=new int[5];
    
    public void push(int data){
        
        if(sp<stack.length){
        sp++;
        stack[sp]=data;
        }
        else{
            System.out.println("The stack is full!");
        }
    }
    
    public int pop(){
        int data;
        data=stack[sp];
        stack[sp]=0;
        sp--;
        
        return data;
    }
    
    public int peek(){
        int data;
        data=stack[sp];
        return data;
    }
    
    public void show(){
        for(int i:stack){
            System.out.print(i+" ");
        }
    }
    
}
