class MyArrayList<T> {
    T arr[];
    int size;
    int capacity;

    MyArrayList() {
        this.size = 0;
        this.capacity = 1;
        this.arr = (T[]) new Object[this.capacity];
    }

    void resize() {
        this.capacity = this.capacity * 2;
        T temp[] = (T[]) new Object[this.capacity];
        for (int i = 0; i < this.size; i++) {
            temp[i] = this.arr[i];
        }
        this.arr = temp;
    }

    void add(T x) {
        if (this.size == this.capacity) {
            this.resize();
        }
        this.arr[this.size] = x;
        this.size++;
    }

    T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return this.arr[index];
    }

    void insert(T x, int pos) {
        if (pos < 0 || pos > size) {
            throw new IndexOutOfBoundsException();
        }

        if (size == capacity) {
            resize();
        }

        for (int i = size; i > pos; i--) {
            arr[i] = arr[i - 1];
        }

        arr[pos] = x;
        size++;
    }

    void delete(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }

        size--;
    }
}

class Main {
    public static void main(String[] args) {
        MyArrayList<Integer> list = new MyArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        list.insert(15, 1);
        list.delete(2);

        for (int i = 0; i < list.size; i++) {
            System.out.println(list.get(i));
        }
    }
}
