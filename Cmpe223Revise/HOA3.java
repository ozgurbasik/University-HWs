import java.util.Queue;

import org.w3c.dom.Node;

public class HOA3 {

    /*Q5*/
    public boolean isIdentical(SLinkedList list1 , SLinkedList list2){
        if(list1.size != list2.size){return false;}else{
            Node head1 = list1.head;
            Node head2 = list2.head;
            int i = 0;
            while (i < list1.getSize()) {
                if(head1.getValue() != head2.getValue()){return false;}
                head1 = head1.getNext();
                head2 = head2.getNext();
                i++;
            }
            return true;
        }
    }

    /*Q6*/
    public void removeEvenNodes(SLinkedList list){
    if (list.head == null || list.head.getNext() == null) return;

    Node prev = list.head;
    Node current = list.head.getNext();
    int index = 1;

    while (current != null) {
        if (index % 2 == 0) {
            // remove current node
            prev.setNext(current.getNext());
            list.size--;
            current = prev.getNext(); // move to next
        } else {
            prev = current;
            current = current.getNext();
        }
        index++;
    }
}

    /*Q7*/
    public void moveContents(SlinkedList list , Queue q){
        Node tailn = list.tail;
        Node itterate = list.head;
        int i = 0;
        while(i < list.size){
            int a = tailn.getValue();
            q.add(a);
            i++;
            for(int b = i; b<size; b++){
                itterate = itterate.getNext(); 
                tailn = itterate;
            }
        }
    }

    public void moveContents(SLinkedList list, Queue<Integer> q) {
    Node current = list.head;
    while (current != null) {
        q.add(current.getValue());
        current = current.getNext();
    }
}

    
}
