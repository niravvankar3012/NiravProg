package LRUpack;

import  DoublyLinkedList.DoublyLinkedList;

import java.util.HashMap;
import java.util.LinkedList;

class Lruc{
    class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data=data;
        }
    }
    HashMap<Integer,Node> map = new HashMap<>();
    int n=3;
    Node head = null;
    Node tail = null;

    void insert(int data){
        if(head==null && tail==null){
            Node nn = new Node(data);
            head = tail = nn;
            map.put(data,nn);
        }
        else if (map.size()<n) {
            if(!map.containsKey(data)) {
                Node nn = new Node(data);
                tail.next = nn;
                nn.prev = tail;
                tail = nn;
                tail.next = null;
                map.put(tail.prev.data, tail.prev);
                map.put(tail.data, tail);
            }else{
                if(map.get(data)==head){
                    Node temp = map.get(data);

                    //update head
                    head=head.next;
                    temp.next=null;
                    head.prev=null;
                    //update head in map
                    map.put(head.data,head);

                    //insert after tail
                    tail.next=temp;
                    temp.prev=tail;
                    tail=temp;
                    tail.next=null;

                    //update tail prev in map
                    map.put(tail.prev.data,tail.prev);

                    //update tail in map
                    map.put(temp.data,temp);
                }
                else if(map.get(data)!=tail){
                    Node temp = map.get(data);
                    temp.prev.next=temp.next;
                    temp.next.prev=temp.prev;

                    //update sides
                    map.put(temp.prev.data,temp.prev);
                    map.put(temp.next.data,temp.next);

                    //add after tail
                    tail.next=temp;
                    temp.prev=tail;
                    tail=temp;
                    tail.next=null;

                    //update tail
                    map.put(tail.data,tail);
                }
            }
        }
        else{
            if(map.containsKey(data)){
                if(map.get(data)==head){
                    Node temp = map.get(data);

                    //update head
                    head=head.next;
                    temp.next=null;
                    head.prev=null;
                    //update head in map
                    map.put(head.data,head);

                    //insert after tail
                    tail.next=temp;
                    temp.prev=tail;
                    tail=temp;
                    tail.next=null;

                    //update tail prev in map
                    map.put(tail.prev.data,tail.prev);

                    //update tail in map
                    map.put(temp.data,temp);
                }
                else if(map.get(data)!=tail){
                    Node temp = map.get(data);
                    temp.prev.next=temp.next;
                    temp.next.prev=temp.prev;

                    //update sides
                    map.put(temp.prev.data,temp.prev);
                    map.put(temp.next.data,temp.next);

                    //add after tail
                    tail.next=temp;
                    temp.prev=tail;
                    tail=temp;
                    tail.next=null;

                    //update tail
                    map.put(tail.data,tail);
                }
            }
            else{
                Node nn = new Node(data);
                //insert tail
                tail.next=nn;
                nn.prev=tail;
                tail=nn;
                map.put(tail.prev.data,tail.prev);
                map.put(tail.data,tail);

                Node temp = head;
                map.remove(head.data);
                head=head.next;
                temp.next=null;
                head.prev=null;
                map.put(head.data,head);
            }
        }
    }

    void print(){
        Node temp=head;
        while (temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
}
public class Lrucash
{
    public static void main(String[] args) {
        Lruc l1 = new Lruc();
        l1.insert(10);
        l1.insert(20);
        l1.insert(30);
        l1.insert(40);
        l1.insert(50);
        l1.print();
        
    }
}
