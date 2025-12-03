/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

/**
 *
 * @author Admin
 */
public class Queue {
    
    int front=0;
    int rear=0;
    int size=0;
    int[]queue=new int[5];
    
    public void enqueue(int data){
        
        if(!isFull()){
        queue[rear]=data;
        rear=(rear+1)%5;
        size++;
        
        }
        else{
                System.out.println("The queue is full!");
        }
    }
    
    public int dequeue(){
        int data=queue[front];
        queue[front]=0;
        front=(front+1)%5;
        size--;
        
        return data;
    }
    
    public void show(){
        for(int i:queue){
            System.out.println(i+" ");
        }
    }
    
    public boolean isFull() {
        return size == queue.length;
    }
    
}
