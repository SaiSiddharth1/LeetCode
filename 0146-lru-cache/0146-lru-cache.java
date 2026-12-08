class DLL{
    int key,value;
    DLL prev;
    DLL next;
    DLL(int key,int value){
        this.key = key;
        this.value = value;
    }
}

class LRUCache {
    DLL head = new DLL(-1,-1);
    DLL tail = new DLL(-1,-1);
    Map<Integer,DLL> map;
    int capacity; 
    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        DLL node = map.get(key);
        deleteNode(node);
        insertBeginning(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            DLL node = map.get(key);
            node.value = value;
            deleteNode(node);
            insertBeginning(node);
        }else{
            if(capacity == map.size()){
                DLL node = tail.prev;
                map.remove(node.key);
                deleteNode(node);
            }
            DLL node = new DLL(key,value);
            map.put(key,node);
            insertBeginning(node);
        }
    }

    void deleteNode(DLL node){
        DLL last = node.prev;
        DLL front = node.next;
        last.next = front;
        front.prev = last;
    }

    void insertBeginning(DLL node){
        map.put(node.key,node);
        DLL headFront = head.next;
        head.next = node;
        node.next = headFront;
        headFront.prev = node;
        node.prev = head;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */