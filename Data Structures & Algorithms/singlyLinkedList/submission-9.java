class LinkedList {
    class Node{
        Node next;
        int item;
        public Node(){
            this.next = null;
            this.item = 0;
        }
        public Node(int item){
            this.next = null;
            this.item = item; 
        }
    }
    Node head;

    public LinkedList() {
        this.head = null;
    }

    public int get(int index) {
        Node current = head;
        int count = 0;
        while (current != null){
            if (count == index){
                return current.item;
            }
            count++;
            current = current.next;
        }
        return -1;
    }

    public void insertHead(int val) {
        Node newHead = new Node(val);
        newHead.next = head;
        head = newHead;
    }

    public void insertTail(int val) {
        Node current = head;
        Node newTail = new Node(val);
        if (head == null){
            head = newTail;
        }
        else{
            while (current.next != null){
                current = current.next;
            }
        
            current.next = newTail;
        }
    }

    public boolean remove(int index) {
        if (head == null){
            return false;
        }
        Node current = head;
        Node prev = current;
        current = current.next;
        int count = 1;
        if(head.next == null){

        }
        //I think this can be answered with a 2 pointer solution
       while (current.next != null){
        if (count == index){
            prev.next = current.next;
            return true;
        }
        
        count++;
        prev = current;
        current = current.next;

       }
       return false;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> myArray = new ArrayList<Integer>();
        Node current = head;
        while (current != null){
            myArray.add(current.item);
            current = current.next;
        }
        return myArray;

    }
}
