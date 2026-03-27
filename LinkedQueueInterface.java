public interface LinkedQueueInterface<T> {
    void enqueue(T newEntry);

    T dequeue();

    T getFront();

    boolean isEmpty();

    void clear();
    

    
}
