/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

/**
 *
 * @author Admin
 */
public class QueueDemo {
    public static void main(String[] args) {
        
        Queue queue=new Queue();
        
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);
        queue.dequeue();
        queue.dequeue();
        queue.enqueue(6);
        queue.enqueue(7);
      //  System.out.println(queue.dequeue());
      //  System.out.println(queue.dequeue());
      //  queue.enqueue(6);
      //  queue.enqueue(6);
        queue.show();
    }
    
}
