package org.example;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DoublyLinkedList<Key> {

    Logger logger = Logger.getLogger(DoublyLinkedList.class.getName());
    Node head;
    Node tail;
    DoublyLinkedList(){
    }

    protected Node createNewNode(Object key, Object val) throws Exception{
        return new Node(key, val, null, null);
    }

    protected Node insertAsHead(Node newHead){
        if(head == null && tail == null){
            head = newHead;
            tail = newHead;
        } else {
            newHead.next = head;
            head.prev = newHead;
            head = newHead;
        }
        return head;
    }

    protected Node removeTail(){
        Node nodeToBeRemoved = tail;
        try{
            removeNode(nodeToBeRemoved);
        } catch (Exception e) {
            logger.log(Level.SEVERE,"Exception while removing last node ", e.getMessage());
            return null;
        }
        return nodeToBeRemoved;
    }

    protected void removeNode(Node node) throws Exception {
        if(node == head){
            head = head.next;
            head.prev = null;
        }
        if(node == tail){
            tail = tail.prev;
            tail.next = null;
        } else if(node.prev != null && node.next != null){
            //When it's a middle node;
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
    }
}
