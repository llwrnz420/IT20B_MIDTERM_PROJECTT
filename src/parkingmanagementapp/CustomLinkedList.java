/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parkingmanagementapp;

/**
 *
 * @author USER
 */
public class CustomLinkedList {
    
   private VehicleNode head;
    private int size;

    public CustomLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public int getSize() {
        return size;
    }

    public VehicleNode getHead() {
        return head;
    }
}
