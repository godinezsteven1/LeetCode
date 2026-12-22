class LRUCache {

    /**
    
    constraints: 
    key val are numbers 
    biggest and smallest number: 
    Constant time complexity (get and put)
    biggest smallest capacity 
    

    hashMap(key, LinkNode(key, val, prev next))
    get put will be O(1) 

    doubly linked list 
    head lru 
    tail mru 

    update linkNode (removal, put at head, put at tail )

    tail and head sentinel nodes the real tail tail.prev, head: head.next: for universal remove 
     */


    private class LinkNode {
        int key;
        int val;
        LinkNode next; 
        LinkNode prev; 

        private LinkNode(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    int capacity;
    HashMap<Integer, LinkNode> map;
    LinkNode headLRU;
    LinkNode tailMRU;


    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap(capacity);
        this.headLRU = new LinkNode(0,0);
        this.tailMRU = new LinkNode(0,0);
        headLRU.next = tailMRU;
        tailMRU.prev = headLRU; 
    }
    
    // Return the value of the key if the key exists, otherwise return -1.
    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1; 
        }
        LinkNode dummy = map.get(key);
        // update the cache aka our DLL 
        updateCache(dummy); // removal of dummy from wherever its at and re insert 
        return dummy.val;
    }
    
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            LinkNode dummy = map.get(key);
            dummy.val = value;
            updateCache(dummy);
            return;
        }
        if (map.size() == capacity) {
            // removal of lru 
            LinkNode lru = headLRU.next; 
            map.remove(lru.key);
            remove(lru);
        }
        LinkNode dummy = new LinkNode(key, value);
        map.put(key, dummy);
        insertMRU(dummy);
    }


    private void remove(LinkNode dummy) {
        // [dummy.prev] <- [dummy] -> [dummy.next]
        //  ^---------------------------^ next 
        dummy.prev.next = dummy.next;
        dummy.next.prev = dummy.prev;
    }

    private void insertMRU(LinkNode dummy) {
        // [] <-> [tail.prev] <       [tail]
        //               ^-> [dummy] <--^
        tailMRU.prev.next = dummy;
        dummy.prev = tailMRU.prev;
        tailMRU.prev = dummy;
        dummy.next = tailMRU;
    }

    private void updateCache(LinkNode dummy) {
        remove(dummy);
        insertMRU(dummy);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */