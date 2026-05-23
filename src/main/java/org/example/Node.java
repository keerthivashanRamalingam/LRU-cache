package org.example;

public class Node<Key,Val> {
    public Val getValue() {
        return value;
    }

    public void setValue(Val value) {
        this.value = value;
    }

    public Node getNext() {
        return next;
    }

    public void setNext(Node next) {
        this.next = next;
    }

    public Node getPrev() {
        return prev;
    }

    public void setPrev(Node prev) {
        this.prev = prev;
    }

    public Key getKey() {
        return key;
    }

    public void setKey(Key key) {
        this.key = key;
    }

    Val value;
    Node next;
    Node prev;
    Key key;

    Node(Key key, Val value, Node next, Node prev){
        this.key = key;
        this.value = value;
        this.prev = prev;
        this.next = next;
    }

}
