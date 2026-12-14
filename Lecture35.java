import org.w3c.dom.Node;

import java.util.LinkedList;
import java.util.Queue;

public class Lecture35 {
    public static void main(String[] args) {

        //Queue
//        Queue<Integer>q1=new LinkedList<>();
//        q1.add(12);
//        q1.offer(1221);
//        q1.add(33);
//        q1.poll();
//        System.out.println(q1);
//        System.out.println(q1.peek());
        MyQueue q2=new MyQueue();
        q2.add(12);
        q2.add(23);
    }
}
class Node1{
    int data;
    Node1 next;

    Node1(int data){
        this.data=data;
        this.next=null;
    }

}
class MyQueue{
    Node1 front=null;
    Node1 rear=null;
    int size=0;

    void add(int data){
        Node1 newNode=new Node1(data) ;
        if(rear==null){
            front=rear=newNode;
        }
        else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;

    }
    void remove(){
        if(size==0 || front==null){
            System.out.println("Queue is empty");
        }
        else{
            front=front.next;
            if(front==null){
                rear=null;
            }
            size--;
        }
    }

}
