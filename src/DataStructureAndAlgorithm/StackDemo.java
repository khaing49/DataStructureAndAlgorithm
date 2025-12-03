/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

// Stack is a type of datastructure and LIFO algorithm
// we can do push/pop/peek/size/isEmpty

public class StackDemo {
    public static void main(String[] args) {
        
        Stack stack=new Stack();
        
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        stack.push(6);
        
        stack.show();
  //      System.out.println(stack.pop());
  //      System.out.println(stack.peek());
  //    System.out.println(stack.size());
  //     System.out.println(stack.empty());
        
    }
    
}
