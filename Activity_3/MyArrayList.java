public class MyArrayList<T> implements MyList<T> {

    private Object[] data;
    private int size;
    private int capacity;

    public MyArrayList() {
        capacity = 1;
        data = new Object[capacity];
        size = 0;
    }

    private void grow() {
        capacity *= 2;
        Object[] temp = new Object[capacity];
        for (int i = 0; i < size; i++) {
            temp[i] = data[i];
        }
        data = temp;
    }

    public void add(T element) {
        if (size == capacity) {
            grow();
        }
        data[size++] = element;
    }

    public void insert(T element, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index out of range");
        }
        if (size == capacity) {
            grow();
        }
        for (int i = size; i > index; i--) {
            data[i] = data[index-1];
        }
        data[index] = element;
        size++;
    }

     public void delete(int index) {
      if(index<0||index>=size){
        throw new IndexOutOfBoundsException("Index out of range");
      }  
      for(int i=index;i<size-1;i++){
        data[i]=data[i+1];
      }
      data[size]=null;
      size--;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
