package com.pp.sun.custom;


public class CustomLinkedList {


    public static void main(String[] args) {

    CustomLinkedListClass customLinkedListClass = new CustomLinkedListClass();

    customLinkedListClass.add(10);
    customLinkedListClass.add(20);
    customLinkedListClass.add(30);
    customLinkedListClass.add(40);

        System.out.println(customLinkedListClass.get(0));


    }
}


class CustomLinkedListClass{
    Node head;
    Node tail;

    public void add(Integer data){

        Node newNode= new Node(data);
        if (head== null){
            head= newNode;
            tail= newNode;
        }else if (head != null){
            tail.next = newNode;
            tail = newNode;
        }

    }
    public  Integer get(Integer index){
        Node tempNode= head;

        for (int i = 0; i< index; i++){
            tempNode= tempNode.next;
        }
        return tempNode.data;

    }
    public Boolean isEmpty(){
        return head==null? true : false;
    }


}

class  Node{

    Integer data;
    Node next;
    Node(Integer data){
        this.data= data;
        this.next = null;
    }
}
