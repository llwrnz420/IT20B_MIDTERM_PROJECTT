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
public void add(String plateNumber, String vehicleType, String ownerName, long entryTime) {
        VehicleNode newNode = new VehicleNode(plateNumber, vehicleType, ownerName, entryTime);
        if (head == null) {
            head = newNode;
        } else {
            VehicleNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
// Manual Linear Search inspecting memory nodes directly
    public VehicleNode search(String plateNumber) {
        VehicleNode current = head;
        while (current != null) {
            if (current.plateNumber.equalsIgnoreCase(plateNumber)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }
// Manual Node Deletion by Plate Number
    public boolean remove(String plateNumber) {
        if (head == null) return false;

        if (head.plateNumber.equalsIgnoreCase(plateNumber)) {
            head = head.next;
            size--;
            return true;
        }
         VehicleNode current = head;
        while (current.next != null) {
            if (current.next.plateNumber.equalsIgnoreCase(plateNumber)) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
