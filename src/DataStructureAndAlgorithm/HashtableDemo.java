/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStructureAndAlgorithm;

import java.util.*;

/**
 *
 * @author Admin
 */
public class HashtableDemo {
    public static void main(String[] args) {
        
        Hashtable <Integer,String> table=new Hashtable<>(10);
        
        table.put(100,"Spongebob");
        table.put(123,"Patrick");
        table.put(321,"Sandy");
        table.put(555,"Squidward");
        table.put(777,"Gary");
        
        //table.remove(100);
        for(Integer key: table.keySet()){
        System.out.println(key.hashCode()%10+"\t"+key+"\t"+table.get(key));
        }
    }
}
