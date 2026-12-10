package bstmap;

import java.util.Iterator;
import java.util.Set;

public class BSTMap<K extends Comparable<K>, V> implements Map61B<K, V> {

    private class BSTNode<K, V>{
        private final K key;
        private V value;
        private BSTNode<K, V> left;
        private BSTNode<K, V> right;

        public BSTNode(K key, V value) {
            this.key = key;
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    private BSTNode<K, V> root;
    private int size;

    public BSTMap(){
        clear();
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public int size(){
        return size;
    }

    @Override
    public boolean containsKey(K key){
        return search(root, key) != null;
    }

    @Override
    public V get(K key){
        BSTNode<K, V> node = search(root, key);
        return node == null ? null : node.value;
    }

    @Override
    public void put(K key, V value){
        root = put(root, key, value);
        size++;
    }

    /*
    put node(key, value) into BSTNode<K, V> node's branches
     */
    private BSTNode<K, V> put(BSTNode<K, V> node, K key, V value){
        if (node == null) {
            node = new BSTNode<K, V>(key, value);
        }
        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            node.left = put(node.left, key, value);
        }else if (cmp > 0) {
            node.right = put(node.right, key, value);
        }else {
            node.value = value;
        }
        return node;
    }

    @Override
    public V remove(K key) {
        if(containsKey(key)) {
            V val = get(key);
            root = remove(root, key);
            size--;
            return val;
        }
        return null;
    }

    /*remove the bstnode with key from the map whose root is 'node'*/
    private BSTNode<K, V> remove(BSTNode<K, V> node, K key) {
        if (node == null) {
            return null;
        }
        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            node.left = remove(node.left, key);
        }else if (cmp > 0) {
            node.right = remove(node.right, key);
        }else{
            if (node.left == null){
                return node.right;
            }
            if (node.right == null){
                return node.left;
            }
            BSTNode<K, V> max = findMax(node.left);
            max.right = node.right;
            max.left = remove(node.left, max.key);
            node = max;
        }
        return node;
    }

    //find the max key in the branches of node
    private BSTNode<K, V> findMax(BSTNode<K, V> node){
        if (node.right == null) {
            return node;
        }
        return findMax(node.right);
    }

    @Override
    public V remove(K key, V value) {
        return remove(key);
    }

    @Override
    public Set<K> keySet() {
        throw new UnsupportedOperationException();
        /*if (this.size == 0) {
            return null;
        }
        re*/
    }

    public Iterator<K> iterator(){
        throw new UnsupportedOperationException();
        //return new BSTMapIter();
    }

    /*private class BSTMapIter implements Iterator<K>{

        public BSTMapIter(){
            Y
        }

        @Override
        public boolean hasNext() {
            return next() !
        }

        @Override
        public K next() {
            y
        }
    }
     */


    public void printInOrder(){
        printNodes(root);
    }

    private void printNodes(BSTNode<K, V> node){
        if (node == null) return;
        printNodes(node.left);
        System.out.println(node.key + " : " + node.value);
        printNodes(node.right);
    }

    private BSTNode<K, V> search(BSTNode<K, V> node, K key){
        if (node == null){
            return null;
        }
        if (key.compareTo(node.key) == 0){
            return node;
        }else if (key.compareTo(node.key) < 0){
            return search(node.left, key);
        }else{
            return search(node.right, key);
        }
    }
}
