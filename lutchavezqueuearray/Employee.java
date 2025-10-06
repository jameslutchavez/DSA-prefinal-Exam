/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lutchavezqueuearray;

/**
 *
 * @author User
 */
public class Employee {
  static int length;
  String ID;
  String Name;
  String Salary;

    public Employee(String ID, String Name, String Salary) {
        this.ID = ID;
        this.Name = Name;
        this.Salary = Salary;
    }

    public static int getLength() {
        return length;
    }

    public static void setLength(int length) {
        Employee.length = length;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getSalary() {
        return Salary;
    }

    public void setSalary(String Salary) {
        this.Salary = Salary;
    }

    @Override
    public String toString() {
        return "Employee{" + "ID=" + ID + ", Name=" + Name + ", Salary=" + Salary + '}';
    }
   
}
