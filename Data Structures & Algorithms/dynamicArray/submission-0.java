class DynamicArray {
    int capacity;
    int size;
    int[] array;

    public DynamicArray(int capacity) {
        this.capacity = capacity;
        this.array = new int[capacity];
        this.size = 0;

    }

    public int get(int i) {
        //assuming i is valid means i is in [0, capacity)
        return array[i];
        
    }

    public void set(int i, int n) {
        array[i] = n;

    }

    public void pushback(int n) {
        if(size == capacity ){
            resize();
        }
        array[size] = n;
        size ++;

    }

    public int popback() {
        int value = array[size - 1];
        size--;
        return value;
    }

    private void resize() {
        int[] newArray = new int[capacity * 2];
        for (int i = 0; i < capacity; i++){
            newArray[i] = array[i];
        }
        capacity = capacity*2;
        array = newArray;

    }

    public int getSize() {
        return size;

    }

    public int getCapacity() {
        return capacity;
    }
}
