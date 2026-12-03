//
// Created by ADGaiNai6657 on 2026/11/30.
//

package linearList;

import java.util.Objects;

public class linearList<DataType> {
    public static final int MaxSize = 100;

    public linearList() {
        this(MaxSize);
    }

    public linearList(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("capacity must be nonnegative");
        }
        data = new Object[capacity];
    }

    public linearList(DataType[] a, final int len) {
        this();
        int maxLength = Math.min(a.length, data.length);
        if (len < 0 || len > maxLength) {
            throw new IllegalArgumentException("length must be between 0 and " + maxLength);
        }
        for (int i = 0; i < len; i++) {
            data[i] = a[i];
        }
        this.len = len;
    }

    public DataType remove(int index) {
        var temp = get(index);

        for (int i = index; i < len - 1; i++) {
            data[i] = data[i + 1];
        }

        len--;
        data[len] = null;

        return temp;
    }

    public int locate(DataType data) {
        for (int i = 0; i < len; i++) {
            if (Objects.equals(this.data[i], data)) {
                return i;
            }
        }

        return -1;
    }

    public void insert(int index, DataType data) {
        if (index < 0 || index > len) {
            throw new IllegalArgumentException("index out of range: " + index);
        }
        if (len == this.data.length) {
            throw new IllegalStateException("list is full (capacity " + this.data.length + ")");
        }

        for (int i = len - 1; i >= index; i--) {
            this.data[i + 1] = this.data[i];
        }

        this.data[index] = data;
        len++;
    }

    @SuppressWarnings("unchecked")
    public DataType get(int index) {
        Objects.checkIndex(index, len);
        return (DataType) data[index];
    }

    public int length() {
        return len;
    }

    public void empty() {
        for (int i = 0; i < len; i++) {
            data[i] = null;
        }
        len = 0;
    }

    public void display() {
        for (int i = 0; i < len; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

    private final Object[] data;
    private int len = 0;
}
