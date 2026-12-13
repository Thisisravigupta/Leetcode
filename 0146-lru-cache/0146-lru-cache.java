class LRUCache {
    private int capacity;
    private List<int[]> cache;
    private int timer;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new ArrayList<>();
        this.timer = 0;
    }
    
    public int get(int key) {
        timer++;
        for (int[] entry : cache) {
            if (entry[0] == key) {
                entry[2] = timer;
                return entry[1];
            }
        }
        return -1;
    }
    
    public void put(int key, int value) {
        timer++;

        for (int[] entry : cache) {
            if(entry[0] == key) {
                entry[1] = value;
                entry[2] = timer;
                return;
            }
        }

        if (cache.size() == capacity) {
            int lruIndex = 0;
            for (int i = 1; i < cache.size(); i++) {
                if (cache.get(i)[2] < cache.get(lruIndex)[2]) {
                    lruIndex = i;
                }
            }
            cache.remove(lruIndex);
        }
        cache.add(new int[]{key, value, timer});
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */