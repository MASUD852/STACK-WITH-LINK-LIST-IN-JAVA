package stack_list;
class Node{
    public int data;
    public Node next;
    public int nodeNumber;
    public Node(int data, int nodeNumber, Node next){

        this.data=data;
        this.nodeNumber=nodeNumber;
        this.next=next;
    }
}
class Stack{
    public Node push(Node head, int data, int nodeNumber){
        Node new_node=new Node(data, nodeNumber, null);
        if(head==null){
            return new_node;
        }
        new_node.next=head;
        return  new_node;
        //THE TIME COMPLEXITY IS O(1)
    }
    public void display(Node head){
        //THIS IS OPTIONAL, IN THIS XASE WE CAN USE LOOP INSTEAD OF RECURSION 
        /**
         * IF THE STACK IS TOO LARGE THEN THRE IS A PROBABILITY TO OVERFLOW THE STACK IN CALL STACK DUE TO USE THE RECURSION 
         * SO, IN SOME CASES, LOOP IS BETTER THAN RECURSION, IN THE SAME WAY, IN SOME CASES, RECURSION IS BETTER THAN LOOP 
         * SO, WE HAVE TO FEEL THE EVERYTHING  
         */
        if(head!=null){
            System.out.printf("NODE NUMBER %d DATA:%d\n",head.nodeNumber, head.data);
            display(head.next);
        }
    }
    public Node pop(Node head){
        if(head==null){
            System.out.println("THE STACK IS EMPTY NOW\n");
            return null;
        }
        Node target_node=head;
        System.out.println("THE REMOVED NODE IS:"+target_node.data);
        return target_node.next;
        //THE TIME COMPLEXITY IS O(1)
    }
}
public class Main {
    public static void main(String[] args) {
      Node head=new Node(10,1, null);
      Stack stack=new Stack();
      head=stack.push(head,20, 2);
      head=stack.push(head,30, 3);
      head=stack.push(head,40, 4);
      head=stack.push(head,50, 5);
      head=stack.pop(head);
      head=stack.pop(head);
      head=stack.pop(head);
      stack.display(head);
    }
}
