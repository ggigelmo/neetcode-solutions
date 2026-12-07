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
        Node current = head;
        int i = 0;
        if (head == null){
            return false;
        }
        if (index == 0){
            head = current.next;
            return true;
        }
        while (current != null){
            
            if ((i == index - 1) && (current.next != null)){
                if(current.next.next != null){
                    current.next = current.next.next;
                }
                else{
                    current.next = null;
                }
                return true;
            }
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
