class LRUCache {
    class Node{
        int key,value;
        Node prev,next;
        Node(int key,int value){
            this.key=key;
            this.value=value;
        }
    }
   HashMap<Integer,Node> map;
   Node head,tail;
   int cap;
    public LRUCache(int capacity) {
        this.cap = capacity;
        map = new HashMap<>();
        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node node = map.get(key);
        node.prev.next = node.next;
        node.next.prev = node.prev;

        Node last = tail.prev;
        last.next = node;
        node.prev = last;

        node.next = tail;
        tail.prev = node;

        return node.value;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node = map.get(key);

            node.value= value;

            node.prev.next = node.next;
            node.next.prev = node.prev;

            Node last = tail.prev;

            last.next = node;
            node.prev = last;

            node.next = tail;
            tail.prev = node;
            
        }
        else{
            Node node = new Node(key,value);
            map.put(key,node);

            Node last = tail.prev;

            last.next = node;
            node.prev = last;

            node.next = tail;
            tail.prev = node;

            if(map.size() > cap){
                Node oldest = head.next;

                head.next = oldest.next;
                oldest.next.prev = head;

                map.remove(oldest.key);
            }
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */