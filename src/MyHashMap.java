public class MyHashMap <K, V> {

    private static class Entry <K, V> {
        final int hash;
        final K key;
        V value;
        Entry<K, V> next;

        public Entry(int hash, K key, V value, Entry<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;

    private Entry<K, V>[] buckets;
    private int size;
    private int limit;

    @SuppressWarnings("unchecked")
    public MyHashMap() {
        this.buckets = (Entry<K, V>[]) new Entry[DEFAULT_CAPACITY];
        this.size = 0;
        this.limit = (int) (DEFAULT_CAPACITY * LOAD_FACTOR);
    }

    // основные методы

    public V get(K key) {
        int hash = hash(key);
        int index = index(hash, buckets.length);

        Entry<K, V> current = buckets[index];
        while (current != null) {
            if (current.hash == hash && keysEqual(current.key, key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public void put(K key, V value) {
        int hash = hash(key);
        int index = index(hash, buckets.length);
        Entry<K, V> current = buckets[index];
        while (current != null) {
            if (current.hash == hash && keysEqual(current.key, key)) {
                current.value = value;  // заменяем значение
                return;
            }
            current = current.next;
        }

        Entry<K, V> newEntry = new Entry<>(hash, key, value, buckets[index]);
        buckets[index] = newEntry;
        size++;

        if (size > limit) {
            resize();
        }
    }


    public V remove(K key) {
        int hash = hash(key);
        int index = index(hash, buckets.length);

        Entry<K, V> current = buckets[index];
        Entry<K, V> previous = null;

        while (current != null) {
            if (current.hash == hash && keysEqual(current.key, key)) {
                if (previous == null) {
                    buckets[index] = current.next;  // удаляем первый
                } else {
                    previous.next = current.next;   // удаляем в середине/конце
                }
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }


    // Вспомогательные методы

    private int hash (K key){
        if (key == null) {
            return 0;
        }else {
            return key.hashCode();
        }
    }

    private int index(int hash, int length){
        return Math.abs(hash) % length;
    }

    private boolean keysEqual(K key1, K key2) {
        if (key1 == key2) return true;
        if (key1 == null || key2 == null) return false;
        return key1.equals(key2);
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int oldCapacity = buckets.length;
        int newCapacity = oldCapacity * 2;  // увеличиваем в 2 раза

        Entry<K, V>[] oldBuckets = buckets;
        buckets = (Entry<K, V>[]) new Entry[newCapacity];
        size = 0;
        limit = (int) (newCapacity * LOAD_FACTOR);

        for (int i = 0; i < oldCapacity; i++) {
            Entry<K, V> entry = oldBuckets[i];
            while (entry != null) {
                Entry<K, V> next = entry.next;
                entry.next = null;
                put(entry.key, entry.value);
                entry = next;
            }
        }
    }

}
