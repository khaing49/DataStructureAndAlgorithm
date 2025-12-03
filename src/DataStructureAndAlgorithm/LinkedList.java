/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

/**
 *
 * @author Admin
 */
public class LinkedList {
    
    Node head;
    
    public void insert(int data){
        Node node=new Node();
        node.data=data;
        node.next=null;
        
        if(head==null){
            head=node;
        }
        else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=node;
        }
    }
    
    public void insertAtFirst(int data){
        Node node=new Node();
        node.data=data;
        node.next=null;
        
        if(head==null){
            head=node;
        }
        else{
            Node temp=head;
            head=node;
            node.next=temp;
        }
        
    }
    
    public void insertAt(int index,int data){
        Node node=new Node();
        node.data=data;
        node.next=null;
        
        if(index==0){
            insertAtFirst(data);
        }
        
        Node temp=head;
        for(int i=1; i<index; i++){
            temp=temp.next;
        }
        node.next=temp.next;
        temp.next=node;
        
        
    }
    
    public void deleteAt(int index){
        Node temp=head;
        
        if(index==0){
            head=head.next;
        }
        for(int i=1; i<index; i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    
    public void show(){
        Node node=head;
        while(node.next!=null){
            System.out.println(node.data);
            node=node.next;
        }
        System.out.println(node.data);
    }
    
}
