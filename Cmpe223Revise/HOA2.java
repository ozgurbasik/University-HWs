public class HOA2 {

    /*Q1*/
    public int Sum(){
        Node dum = head;
        int sum = 0;
        for(int i = 0 ; i < size ; i++){
            sum += dum.getValue();
            dum = dum.getNext();
        }
        return sum;
    }
    
    /*Q2*/
    public void Swap(){
        if(head == null || head.getNext() == null){exit;}
        Node dum = head;
        Node dum2 = head.getNext();

        dum.setNext(dum2.getNext());
        dum2.setNext(dum);
        head = dum2;

    }

    /*Q3*/
    public void remove(Node n){
        if(n.getPrev() == null){  // n is head case
            Node dum = n.getNext();
            dum.setPrev(null);
            n.setNext(null);
            head = dum;
            size--;
        }
        if(n.getNext() == null){ // n is tail
            Node dum = n.getPrev();
            dum = dum.getPrev();
            dum.setNext(null);
            n.setPrev(null);
            tail = dum;
            size--;
        }
        if(n.getNext() != null && n.getPrev() != null){  // n is in the middle
            Node dum = n.getPrev();
            Node dum2 = n.getNext();
            
            dum.setNext(dum2);
            n.setPrev(null);

            dum2.setPrev(dum)
            n.setNext(null);
            
            size--;
        }

    public Node search(int k){
        Node dum = head;
        for(int i = 0 ; i < size ; i++;){
            if(dum.getValue() == k){
                return dum;
            }
            dum = dum.getNext();
        }
        return null;
    }

    public void removeLast(){
        if(tail == null){return;}

        Node toRemove = tail;
        Node prev = toRemove.getPrev();

        if(prev == null){head = null; tail = null; size--;}

        if(prev != null){prev.setNext(null); toRemove.setPrev(null); tail = prev; size--;}
        
    }

}