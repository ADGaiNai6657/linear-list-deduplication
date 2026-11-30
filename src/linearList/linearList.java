//
// Created by ADGaiNai6657 on 2026/11/30.
//

package linearList;

import java.util.Objects;

public class linearList<DataType> {
    public static final int MaxSize = 100;

    public linearList() {
        Object[] data = new Object[MaxSize];
    }

    public linearList(DataType[] a, final int len) {
        for (int i = 0; i < len; i++) {
            data[i] = a[i];
        }
        this.len = len;
    }

    @SuppressWarnings("unchecked")
    public DataType remove(int index) {
        var temp = data[index];

        for (int i = index; i < len - 1; i++) {
            data[i] = data[i + 1];
        }

        len--;

        return (DataType) temp;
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
            throw new IllegalArgumentException("index out of range");
        }

        if (index < MaxSize) {
            for (int i = len - 1; i >= index; i--) {
                this.data[i + 1] = this.data[i];
            }

            this.data[index] = data;
            len++;
        }

        if (index  == 100) {
            this.data[index] = data;
            len = MaxSize;
        }
    }

    @SuppressWarnings("unchecked")
    public DataType get(int index) {
        return (DataType) data[index];
    }

    public int length() {
        return len;
    }

    public void empty() {
        // 原实现 delete[] data 无法用于成员数组。
        throw new UnsupportedOperationException("delete[] data");
    }

    public void display() {
        for (int i = 0; i < len; i++) {
            System.out.print(data[i] + " ");
        }
    }

    // public Object[] getPointer() {
    //     return data;
    // }
    //
    // public void push_back(DataType d) {
    //     data[len] = d;
    //     len++;
    // }
    //
    // public boolean sort() {
    //     java.util.Arrays.sort(data, 0, len);
    //     return true;
    // }

    private final Object[] data = new Object[MaxSize];
    private int len = 0;
}
