class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val = val;
        this.next = next;
    }
}
class MyHashSet {
    private static final int SIZE = 10;
    private final ListNode[] buckets;
    public MyHashSet() {
        buckets = new ListNode[SIZE];
    }
    
    public void add(int key) {
        if (contains(key)){
            return;
        }
        int bucket_index = key % SIZE;
        if(buckets[bucket_index] == null){
            buckets[bucket_index] = new ListNode(key);
            return;
        }
        ListNode curr = buckets[bucket_index];
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = new ListNode(key);
    }
    
    public void remove(int key) {
        int bucket_index = key % SIZE;
        ListNode prev = null;
        ListNode curr = buckets[bucket_index];
        while(curr!=null){
            if(curr.val == key){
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
    
    public boolean contains(int key) {
        int bucket_index = key % SIZE;
        ListNode curr = buckets[bucket_index];
        while(curr!=null){
            if (curr.val == key){
                return true;
            }
            curr = curr.next;
        }
        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */