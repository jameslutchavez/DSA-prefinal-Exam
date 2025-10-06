/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lutchavezqueuearray;

/**
 *
 * @author User
 */
public class QueueArray {

    private int front;
    private int rear;

    public QueueArray(int front, int rear) {
        this.front = front;
        this.rear = rear;
    }

    public int getFront() {
        return front;
    }

    public void setFront(int front) {
        this.front = front;
    }

    public int getRear() {
        return rear;
    }

    public void setRear(int rear) {
        this.rear = rear;
    }

    @Override
    public String toString() {
        return "QueueArray{" + "front=" + front + ", rear=" + rear + '}';
    }

    public void enqueue(Employee e) {
        if (isFull()) {
            System.out.println("Error: ");
            return;
        }
        rear += 1;

    }

    public Card dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return null;

        }
        Card[] cards = null;
        Card c = cards[front];

        for (int i = front; i < rear; i++) {
            cards[i] = cards[i + 1];

        }

        rear -= 1;
        return c;
    }

    public Card peek() {
        if (!isEmpty()) {

        }
        return null;
    }

    private boolean isFull() {

        return (rear == Employee.length - 1);
    }

    private boolean isEmpty() {

        return false;
    }

    public void showElements() {

        if (isEmpty()) {
            for (int i = front; i < rear; i++) {
                boolean[] cards = null;
                System.out.println(cards[1]);

            }
        }
    }
}
