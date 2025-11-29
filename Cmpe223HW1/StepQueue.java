
public class StepQueue<T> {
    private LinkedList<T> list;
    
    public StepQueue() {
        list = new LinkedList<>();
    }
    
    public void enqueue(T data) {
        list.add(data);
    }
    
    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        T data = list.get(0);
        list.remove(0);
        return data;
    }
    
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return list.get(0);
    }
    
    public boolean isEmpty() {
        return list.isEmpty();
    }
    
    public int size() {
        return list.size();
    }
    
    /**
     * Displays all elements in the queue from front to back
     * without modifying the queue contents.
     * @return A string representation of the queue contents
     */
    public String viewQueue() {
        if (isEmpty()) {
            return "Queue is empty";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Queue contents (front to back):\n");
        
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) instanceof SongLyric) {
                SongLyric songLyric = (SongLyric) list.get(i);
                sb.append("Song Lyric ID: ").append(songLyric.getLyricID())
                  .append(", Name: ").append(songLyric.getName()).append("\n");
            } else {
                sb.append(i).append(": ").append(list.get(i)).append("\n");
            }
        }
        
        return sb.toString();
    }
}