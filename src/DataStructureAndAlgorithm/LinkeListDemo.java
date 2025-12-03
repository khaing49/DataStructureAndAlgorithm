/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;


public class LinkeListDemo {
    public static void main(String[] args) {
        
        LinkedList list=new LinkedList();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insertAt(2,25);
        list.deleteAt(2);
        list.show();
    }
    
}
