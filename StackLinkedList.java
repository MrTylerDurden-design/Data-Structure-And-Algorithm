package DSA;
import java.util.Scanner;

class StackNode{
    int data;
    StackNode next;
    StackNode(int data){
        this.data=data;
    }
}
class StackLL{
    StackNode top;

    void pushStack(int data){
        StackNode newnode=new StackNode(data);
            newnode.next=top;
            top=newnode;
    }
    int popStack(){
        if(top==null){
            System.out.println("Stack is Underflow");
            return -1;
        }
        int pop=top.data;
        top=top.next;
        return pop;
    }
    int peekStack(){
        if(top==null){
            System.out.println("Stack is Empty");
            return -1;
        }
        return top.data;
    }
    void display(){
        StackNode temp=top;
        if(top==null){
            System.out.println("Stack is Empty");
            return;
        }
        while(temp!=null){
            System.out.print(temp.data +" ");
            temp=temp.next;
        }
        System.out.println(" ");
    }

}


public class StackLinkedList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StackLL st = new StackLL();
        Boolean t = false;
        while (!t) {
            System.out.println("Press 1 for Push");
            System.out.println("Press 2 for Pop");
            System.out.println("Press 3 for Peek");
            System.out.println("Press 4 for Display");
            System.out.println("Press 5 for Exit");
            System.out.println("-------------------------");
            System.out.println("Choose your Option");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("Enter the Number You want to Push");
                    int num = sc.nextInt();
                    st.pushStack(num);
                    break;
                case 2:
                    System.out.println("Popped item form Stack");
                    System.out.println(st.popStack());
                    break;
                case 3:
                    System.out.println("Top Item on Stack");
                    System.out.println(st.peekStack());
                    break;
                case 4:
                    System.out.println("Number present in Stack");
                    st.display();
                    break;
                case 5:
                    t = true;
                    break;
            }

        }
    }
}
