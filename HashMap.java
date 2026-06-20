import java.util.*;
import java.lang.*;
import java.io.*;

class Node<T> {
    String key;
    T value;
    Node<T> next;
    
    Node(String key, T value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

class HashTable<T> {
    int curr_size;
    int total_size;
    Node<T> []arr;
    
    @SuppressWarnings("unchecked") 
    HashTable() {
        this(2);
    }
    
    @SuppressWarnings("unchecked")
    HashTable(int size) {
        this.total_size = size;
        this.curr_size = 0;
        arr = (Node<T>[]) new Node[size];
    }
    
    private int calc_hash(String key) {
        long hash = 0;
        long p = 37;
        long mod = 1_000_000_007;
        
        for(int i=0;i<key.length();i++) {
            hash = (hash * p + key.charAt(i)) % mod;
        }
        return (int)(hash%total_size);
    }
    
    public void insert(String key,T value) {
        int buc_idx = calc_hash(key);
        Node<T> temp = arr[buc_idx];
        
        while(temp != null) {
            if(temp.key.equals(key)) {
                temp.value = value;
                return;
            }
            temp = temp.next;
        }
        
        Node<T> node = new Node<>(key,value);
        node.next = arr[buc_idx];
        arr[buc_idx] = node;
        
        curr_size++;
        
        double loadFactor = (double) curr_size/total_size;
        
        if(loadFactor > 0.75) {
            rehash();
        }
    }
    
    @SuppressWarnings("unchecked")
    private void rehash() {
        int old_Size = total_size;
        total_size = 2*old_Size;
        Node<T>[] old_arr = arr;
        arr =(Node<T>[])new Node[total_size];
        
        curr_size = 0;
        for(int i=0;i<old_Size;i++) {
            Node<T> temp = old_arr[i];
            while(temp != null) {
                Node<T> next = temp.next;
                insert(temp.key, temp.value);
                temp = next;
            }
        }
    }
    
    public T search(String key) {
        int idx = calc_hash(key);
        Node<T> temp = arr[idx];
        
        while(temp != null) {
            if(temp.key.equals(key)) {
                return temp.value;
            }
            temp = temp.next;
        }
        return null;
    }
    
    
    public void display() {

        for (int i = 0; i < total_size; i++) {
    
            System.out.print("Bucket " + i + " : ");
    
            Node<T> temp = arr[i];
    
            while (temp != null) {
                System.out.print(
                    "[" + temp.key + " = " + temp.value + "] -> "
                );
                temp = temp.next;
            }
    
            System.out.println("null");
        }
    }
}

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
        HashTable<Integer> map = new HashTable<>();

        map.insert("apple", 10);
        map.insert("banana", 20);
        map.insert("mango", 30);
        map.insert("orange", 40);
        map.insert("grapes", 50);
    
        System.out.println("=== Initial Table ===");
        map.display();
    
        System.out.println();
    
        System.out.println("Search apple : " + map.search("apple"));
        System.out.println("Search mango : " + map.search("mango"));
        System.out.println("Search xyz   : " + map.search("xyz"));
    
        System.out.println();
    
        map.insert("apple", 100);
    
        System.out.println("=== After Updating apple ===");
        map.display();
    
        System.out.println();
    
        System.out.println("Search apple : " + map.search("apple"));
    	}
}
