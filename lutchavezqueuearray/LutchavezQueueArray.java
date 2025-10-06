/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lutchavezqueuearray;

/**
 *
 * @author User
 */
public class LutchavezQueueArray {
    public static void main(String[] args) {
        
        EmployeeQueue eq = EmplyeeeQueue (5);
        
        eq.enqueue(new Employee ("james",11111,10000) );
        eq.enqueue(new Employee ("jake",22222,5000) );
        eq.enqueue(new Employee ("jaskent",33333,3000 ) );
        
        eq.display();
        
        System.out.println("Dequeued: " + eq.dequeue() 0;
        eq.display();
         
    }

    private static EmployeeQueue EmplyeeeQueue(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
