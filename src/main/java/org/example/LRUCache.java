package org.example;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class LRUCache implements Cache {
    Map<Object, Node> map = new ConcurrentHashMap<>();
    volatile int capacity;
    private DoublyLinkedList DLL;
    LRUCache instance = null;
    public LRUCache(int size){
        synchronized (this){
        if(instance == null){
            this.capacity = size;
            DLL = new DoublyLinkedList();
            instance = this;
        }
        }
    }

    @Override
    public Object get(Object key) throws Exception{
        synchronized (this){
            if(map.containsKey(key)) {
                Node currentNode = map.get(key);
                DLL.removeNode(currentNode);
                Node head = DLL.insertAsHead(currentNode);
                map.put(key, head);
                return head.value;
            }
            return null;
        }

    }

    @Override
    public boolean put(Object key, Object val) throws Exception{
        synchronized (this) {
            Node newNode = DLL.createNewNode(key, val);
            if (map.containsKey(key)) {
                DLL.removeNode(map.get(key));
            }
            if (map.size() == capacity) {
                Node removedNode = DLL.removeTail();
                map.remove(removedNode.getKey());
            }
            DLL.insertAsHead(newNode);
            map.put(key, newNode);
            return true;
        }
    }
}