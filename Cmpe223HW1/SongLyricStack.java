
public class SongLyricStack<T> {
    private LinkedList<T> list;
    
    public SongLyricStack() {
        list = new LinkedList<>();
    }
    
    public void push(T data) {
        list.add(data);
    }
    
    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        T data = list.get(list.size() - 1);
        list.remove(list.size() - 1);
        return data;
    }
    
    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return list.get(list.size() - 1);
    }
    
    public boolean isEmpty() {
        return list.isEmpty();
    }
    
    public int size() {
        return list.size();
    }
    
    /**
     * Displays all elements in the stack from top to bottom
     * without modifying the stack contents.
     * @return A string representation of the stack contents
     */
    public String viewStack() {
        if (isEmpty()) {
            return "Stack is empty";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Stack contents (top to bottom):\n");
        
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i) instanceof SongLyric) {
                SongLyric songLyric = (SongLyric) list.get(i);
                sb.append("Crucial Song Lyric ID: ").append(songLyric.getLyricID())
                  .append(", Name: ").append(songLyric.getName()).append("\n");
            } else {
                sb.append(i).append(": ").append(list.get(i)).append("\n");
            }
        }
        
        return sb.toString();
    }
}