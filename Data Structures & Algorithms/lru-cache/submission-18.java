
class LRUCache {
    Map<Integer, Integer> map;
    Deque<Integer> queue; // Store KEYS, not values
    int capacity;

    public LRUCache(int capacity) {
        this.map = new HashMap<>(capacity);
        this.queue = new LinkedList<>();
        this.capacity = capacity;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        // Remove the specific key object (not index) and move to front
        queue.remove(Integer.valueOf(key));
        queue.addFirst(key);
        return map.get(key);
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            // Update existing key: remove from old spot in queue
            queue.remove(Integer.valueOf(key));
        } else if (map.size() == capacity) {
            // Cache is full: evict the least recently used KEY
            int lruKey = queue.removeLast();
            map.remove(lruKey);
        }

        // Insert/update map and put key at the front of queue
        map.put(key, value);
        queue.addFirst(key);
    }
}