class DLLN{
    DLLN prev,next;
    int key,val,freq;
    DLLN(int key,int val){
        this.key = key;
        this.val = val;
        this.freq = 1;
    }
}

class DLL{
    DLLN head,tail;
    int listSize;
    DLL(){
        listSize = 0;
        head = new DLLN(-1,-1);
        tail = new DLLN(-1,-1);
        head.next = tail;
        tail.prev = head;
    }

    void remove(DLLN node){
        DLLN prevNode = node.prev;
        DLLN nextNode = node.next;
        prevNode.next = nextNode;
        nextNode.prev = prevNode;
        listSize--;
    }

    void addNode(DLLN node){
        DLLN nextNode = head.next;
        head.next = node;
        node.prev = head;
        node.next = nextNode;
        nextNode.prev = node;
        listSize++;
    }
}
class LFUCache {
    int capacity;
    Map<Integer,DLLN> map;
    Map<Integer,DLL> freq;
    int minFreq;
    int currSize;
    public LFUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        freq = new HashMap<>();
        minFreq = 0;
        currSize = 0;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        DLLN node = map.get(key); 
        updateNode(node);
        return node.val;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            DLLN node = map.get(key);
            node.val = value;
            updateNode(node);
        }else{
            currSize++;
            if(currSize > capacity){
                DLL minfreqList = freq.get(minFreq);
                map.remove(minfreqList.tail.prev.key);
                minfreqList.remove(minfreqList.tail.prev);
                currSize--;
            }
            minFreq = 1;
            DLLN newNode = new DLLN(key,value);
            DLL currList = freq.getOrDefault(minFreq,new DLL());
            currList.addNode(newNode);
            freq.put(minFreq,currList);
            map.put(newNode.key,newNode);
        }
    }

    public void updateNode(DLLN node){
        int currFreq = node.freq;
        DLL curList = freq.get(currFreq);
        curList.remove(node);

        if(currFreq == minFreq && curList.listSize == 0){
            minFreq++;
        }

        node.freq++;
        DLL newList = freq.getOrDefault(node.freq,new DLL());
        newList.addNode(node);
        freq.put(node.freq,newList);
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */