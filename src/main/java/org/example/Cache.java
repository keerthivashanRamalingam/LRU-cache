package org.example;

public interface Cache<Key, Val> {
    Val get(Key key) throws Exception;
    boolean put(Object key, Object val) throws Exception;
}
