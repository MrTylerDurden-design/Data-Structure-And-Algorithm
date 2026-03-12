package DSA;
import java.util.Scanner;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class Linkedlist{
     Node head;

     void createLinkedList(int data){
         Node newnode=new Node(data);
         head=newnode;
     }

    void addAtLast(int data){
        Node newnode=new Node(data);

        if(head==null){
            head=newnode;
        }
        else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newnode;
        }
    }

    void show(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println(" ");
    }
   void addAtBegin(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
        }
        else{
            newnode.next=head;
            head=newnode;
        }
    }

    void addAtPosition(int data,int position) {
        Node newnode = new Node(data);
        Node temp = head;

        if (temp == null) {
            System.out.println("list is empty");
        }
        else{
            int count=0;
            while(count!=position-1){
                temp=temp.next;
                count++;
            }
            newnode.next=temp.next;
            temp.next=newnode;
        }
    }

    void deleteAtBeg(){
        if(head==null){
            System.out.println("LinkedList is Empty");
        }
        else if(head.next==null){
            head=null;
        }
        else{
            head=head.next;
        }
    }
    void deleteAtEnd(){
         Node temp=head;
         if(head==null){
             System.out.println("Linked List is Empty");
         }
         else{
             while(temp.next.next!=null){
                 temp=temp.next;
             }
             temp.next=null;
         }
    }
    void deleteAtSpecificPosition(int position){
         Node temp=head,temp2=head;
         int count=1;
         if(head==null){
             System.out.println("linked list is Empty");
         }
         else{
             while(count<position){
                 temp2=temp;
                 temp=temp.next;
                 count++;
             }
             temp2.next=temp.next;
         }
    }
}

public class SinglyLinkedlist {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        Linkedlist l=new Linkedlist();
        boolean t=false;

        while(!t) {
            System.out.println(" Enter the choice  ");
            System.out.println(" For LinkedList implementation :1 ");
            System.out.println(" For add at last : 2");
            System.out.println(" For add at Beginning :3 ");
            System.out.println(" For add specific position :4 ");
            System.out.println("For delete at Beginning :5 ");
            System.out.println("For Delete at the End :6");
            System.out.println("For Delete at Specific Position :7");
            System.out.println("For Show LinkedList :8");
            System.out.println("For exit the function :9");

            int ch=sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("What is the number u want to Enter to create LinkedList");
                    int n0 = sc.nextInt();
                    l.createLinkedList(n0);
                    break;
                case 2:
                    System.out.println("How many number u want to Enter");
                    int n = sc.nextInt();
                    System.out.println("Enter the Number");
                    for (int i = 1; i <= n; i++) {
                        int num = sc.nextInt();
                        l.addAtLast(num);
                    }
                    break;
                case 3:
                    System.out.println("Enter the number u want to Enter at Beginning");
                    int n1 = sc.nextInt();
                    l.addAtBegin(n1);
                    break;
                case 4:
                    System.out.println("Enter the position at which u want to Enter the number");
                    int position = sc.nextInt();
                    System.out.println("Enter the Number U want to enter");
                    int n3 = sc.nextInt();
                    l.addAtPosition(n3, position);
                    break;
                case 5:
                    System.out.println("Do u want to delete first number in print Y/N");
                        l.deleteAtBeg();
                        break;
                case 6:
                    System.out.println("Delete at end");
                    l.deleteAtEnd();
                    break;
                case 7:
                    System.out.println("Enter the Specific Position for Deletion");
                    int position1=sc.nextInt();
                    l.deleteAtSpecificPosition(position1);
                    break;
                case 8:
                    l.show();
                    break;
                case 9:
                    System.out.println("For Exit the Function say true");
                    Boolean t1=sc.nextBoolean();
                    if(t1){
                        t=true;
                    }
                    break;
            }
        }
    }
}