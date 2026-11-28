class ListNode{
    int key;
    int val;
    ListNode next;
    ListNode(int key, int val){
        this.val = val;
        this.key = key;
        this.next = null;
    }
}
class MyHashMap {
    private static final int SIZE = 10;
    private final ListNode[] buckets;
    public MyHashMap() {
        buckets = new ListNode[SIZE];
    }
    
    public void put(int key, int value) {
        int bucket_index = key % SIZE;
        if(buckets[bucket_index] == null){
            buckets[bucket_index] = new ListNode(key,value);
            return;
        }
        ListNode curr = buckets[bucket_index];
        while(curr!=null){
            if(curr.key == key){
                curr.val = value;
                return;
            }
            curr = curr.next;
        }
        ListNode newNode = new ListNode(key,value);
        newNode.next = buckets[bucket_index];
        buckets[bucket_index] = newNode;
    }
    
    public int get(int key) {
        int bucket_index = key % SIZE;
        ListNode curr = buckets[bucket_index];
        while(curr!=null){
            if(curr.key == key){
                return curr.val;
            }
            curr = curr.next;
        }
        return -1;
    }
    
    public void remove(int key) {
        int bucket_index = key % SIZE;
        ListNode prev = null;
        ListNode curr = buckets[bucket_index];
        while(curr!=null){
            if(curr.key == key){
                if (prev == null){
                    buckets[bucket_index] = curr.next;
                }
                else{
                    prev.next = curr.next;
                }
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */