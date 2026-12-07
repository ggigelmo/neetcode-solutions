class LinkedList {
    private static class Node{
            int val;
            Node next;
        

        Node(int val){
            this.val = val;
            this.next = null;
        }
    }
    private Node head;
    private int size;

    public LinkedList() {
        head = null;
        size = 0;
    }

    public int get(int index) {
        if (index < size && index > 0){
            Node current = head;
            for (int i = 0; i < index; i++)  {
                current = current.next;
            }
            return current.val;
        }
        else{
            return -1;
        }
    }

    public void insertHead(int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
    }

    public void insertTail(int val) {
        Node current = head;
        while (current.next != null){
            current = current.next;
        }
        Node newNode = new Node(val);
        current.next = newNode;
    }

    public boolean remove(int index) {
        Node current = head;
        if (index > size || index < 0){
            return false;
        }
        for (int i = 0; i < index; i++){
            current = current.next;
        }
        current.next = current.next.next;
        size--;
        return true;
    }


    public ArrayList<Integer> getValues() {
        ArrayList<Integer> values = new ArrayList<Integer>();
        Node current = head;
        while (current.next != null){
            values.add(current.val);
        }  
        return values;
    }
}
