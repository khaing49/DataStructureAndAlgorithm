/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

/**
 *
 * @author Admin
 */
public class TreeDemo {
    public static void main(String[] args) {
        
        BinaryTree tree=new BinaryTree();
        
        tree.insert(8);
        tree.insert(7);
        tree.insert(12);
        tree.insert(15);
        tree.insert(2);
        tree.insert(5);
        
        tree.preorder();
        tree.inorder();
        tree.postorder();

        
    }
    
}
