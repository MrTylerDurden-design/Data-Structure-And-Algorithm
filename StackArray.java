package DSA;
import java.util.Scanner;
class Stack{
    int []stack;
    int top=-1;
    int size;

    Stack(int size){
        this.size=size;
        stack=new int[size];
    }

    void pushData(int data){
        if(top==size-1){
            System.out.println("Stack is Overflow");
        }
        else{
            stack[++top]=data;
        }
    }

    int popData(){
        if(top==-1){
            System.out.println("Stack is Underflow");
            return -1;
        }
            return stack[top--];
    }
    int peekData(){
        if(top==-1){
            System.out.println("Stack is Empty");
            return -1;
        }
        return stack[top];
    }
    void display(){
        if(top==-1){
            System.out.println("Stack Is Empty");
            return;
        }
        for(int i=top;i>=0;i--) {
            System.out.print(stack[i]+" ");
        }
        System.out.println(" ");
    }
}

public class StackArray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        boolean t=false;
        System.out.println("Enter the Size of Stack");
        int l=sc.nextInt();
        Stack s=new Stack(l);
        while(!t) {
            System.out.println("Press 1 for Push");
            System.out.println("Press 2 for pop");
            System.out.println("Press 3 for peek");
            System.out.println("Press 4 for display");
            System.out.println("Press 5 for exit ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter The value for Push");
                    int num1 = sc.nextInt();
                    s.pushData(num1);
                    break;
                case 2:
                    System.out.println("Popped of data");
                    System.out.println(s.popData());
                    break;
                case 3:
                    System.out.println("For Peek the value");
                    System.out.println(s.peekData());
                    break;
                case 4:
                    System.out.println("For display");
                    s.display();
                    break;
                case 5:
                    t=true;
                    break;
            }
        }
    }
}
