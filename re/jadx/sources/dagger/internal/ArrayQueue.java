package dagger.internal;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;

/* JADX INFO: loaded from: classes19.dex */
public class ArrayQueue<E> extends AbstractCollection<E> implements Queue<E>, Cloneable, Serializable {
    private static final int MIN_INITIAL_CAPACITY = 8;
    private static final long serialVersionUID = 2340985798034038923L;
    private transient Object[] elements;
    private transient int head;
    private transient int tail;

    public class QueueIterator implements Iterator<E> {
        private int cursor;
        private int fence;
        private int lastRet;

        private QueueIterator() {
            this.cursor = ArrayQueue.this.head;
            this.fence = ArrayQueue.this.tail;
            this.lastRet = -1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.cursor != this.fence;
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.cursor == this.fence) {
                throw new NoSuchElementException();
            }
            E e2 = (E) ArrayQueue.this.elements[this.cursor];
            if (ArrayQueue.this.tail != this.fence || e2 == null) {
                throw new ConcurrentModificationException();
            }
            int i2 = this.cursor;
            this.lastRet = i2;
            this.cursor = (i2 + 1) & (ArrayQueue.this.elements.length - 1);
            return e2;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i2 = this.lastRet;
            if (i2 < 0) {
                throw new IllegalStateException();
            }
            if (ArrayQueue.this.delete(i2)) {
                this.cursor = (this.cursor - 1) & (ArrayQueue.this.elements.length - 1);
                this.fence = ArrayQueue.this.tail;
            }
            this.lastRet = -1;
        }
    }

    public ArrayQueue() {
        this.elements = new Object[16];
    }

    public ArrayQueue(int i2) {
        allocateElements(i2);
    }

    public ArrayQueue(Collection<? extends E> collection) {
        allocateElements(collection.size());
        addAll(collection);
    }

    private void allocateElements(int i2) {
        int i3 = 8;
        if (i2 >= 8) {
            int i4 = i2 | (i2 >>> 1);
            int i5 = i4 | (i4 >>> 2);
            int i6 = i5 | (i5 >>> 4);
            int i7 = i6 | (i6 >>> 8);
            i3 = (i7 | (i7 >>> 16)) + 1;
            if (i3 < 0) {
                i3 >>>= 1;
            }
        }
        this.elements = new Object[i3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean delete(int i2) {
        Object[] objArr = this.elements;
        int length = objArr.length - 1;
        int i3 = this.head;
        int i4 = this.tail;
        int i5 = (i2 - i3) & length;
        int i6 = (i4 - i2) & length;
        if (i5 >= ((i4 - i3) & length)) {
            throw new ConcurrentModificationException();
        }
        if (i5 < i6) {
            if (i3 <= i2) {
                System.arraycopy(objArr, i3, objArr, i3 + 1, i5);
            } else {
                System.arraycopy(objArr, 0, objArr, 1, i2);
                objArr[0] = objArr[length];
                System.arraycopy(objArr, i3, objArr, i3 + 1, length - i3);
            }
            objArr[i3] = null;
            this.head = (i3 + 1) & length;
            return false;
        }
        if (i2 < i4) {
            System.arraycopy(objArr, i2 + 1, objArr, i2, i6);
            this.tail = i4 - 1;
        } else {
            System.arraycopy(objArr, i2 + 1, objArr, i2, length - i2);
            objArr[length] = objArr[0];
            System.arraycopy(objArr, 1, objArr, 0, i4);
            this.tail = (i4 - 1) & length;
        }
        return true;
    }

    private void doubleCapacity() {
        int i2 = this.head;
        Object[] objArr = this.elements;
        int length = objArr.length;
        int i3 = length - i2;
        int i4 = length << 1;
        if (i4 < 0) {
            throw new IllegalStateException("Sorry, queue too big");
        }
        Object[] objArr2 = new Object[i4];
        System.arraycopy(objArr, i2, objArr2, 0, i3);
        System.arraycopy(this.elements, 0, objArr2, i3, i2);
        this.elements = objArr2;
        this.head = 0;
        this.tail = length;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i2 = objectInputStream.readInt();
        allocateElements(i2);
        this.head = 0;
        this.tail = i2;
        for (int i3 = 0; i3 < i2; i3++) {
            this.elements[i3] = objectInputStream.readObject();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        int length = this.elements.length - 1;
        for (int i2 = this.head; i2 != this.tail; i2 = (i2 + 1) & length) {
            objectOutputStream.writeObject(this.elements[i2]);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e2) {
        if (e2 == null) {
            throw new NullPointerException("e == null");
        }
        Object[] objArr = this.elements;
        int i2 = this.tail;
        objArr[i2] = e2;
        int length = (objArr.length - 1) & (i2 + 1);
        this.tail = length;
        if (length == this.head) {
            doubleCapacity();
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        int i2 = this.head;
        int i3 = this.tail;
        if (i2 != i3) {
            this.tail = 0;
            this.head = 0;
            int length = this.elements.length - 1;
            do {
                this.elements[i2] = null;
                i2 = (i2 + 1) & length;
            } while (i2 != i3);
        }
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ArrayQueue<E> m21393clone() {
        try {
            ArrayQueue<E> arrayQueue = (ArrayQueue) super.clone();
            Object[] objArr = (Object[]) Array.newInstance(this.elements.getClass().getComponentType(), this.elements.length);
            Object[] objArr2 = this.elements;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            arrayQueue.elements = objArr;
            return arrayQueue;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.elements.length - 1;
        int i2 = this.head;
        while (true) {
            Object obj2 = this.elements[i2];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                return true;
            }
            i2 = (i2 + 1) & length;
        }
    }

    @Override // java.util.Queue
    public E element() {
        E e2 = (E) this.elements[this.head];
        if (e2 != null) {
            return e2;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.head == this.tail;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new QueueIterator();
    }

    @Override // java.util.Queue
    public boolean offer(E e2) {
        return add(e2);
    }

    @Override // java.util.Queue
    public E peek() {
        return (E) this.elements[this.head];
    }

    @Override // java.util.Queue
    public E poll() {
        int i2 = this.head;
        Object[] objArr = this.elements;
        E e2 = (E) objArr[i2];
        if (e2 == null) {
            return null;
        }
        objArr[i2] = null;
        this.head = (i2 + 1) & (objArr.length - 1);
        return e2;
    }

    @Override // java.util.Queue
    public E remove() {
        E ePoll = poll();
        if (ePoll != null) {
            return ePoll;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.elements.length - 1;
        int i2 = this.head;
        while (true) {
            Object obj2 = this.elements[i2];
            if (obj2 == null) {
                return false;
            }
            if (obj.equals(obj2)) {
                delete(i2);
                return true;
            }
            i2 = (i2 + 1) & length;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return (this.elements.length - 1) & (this.tail - this.head);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (tArr.length < size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        }
        int i2 = this.head;
        int i3 = this.tail;
        if (i2 < i3) {
            System.arraycopy(this.elements, i2, tArr, 0, size());
        } else if (i2 > i3) {
            Object[] objArr = this.elements;
            int length = objArr.length - i2;
            System.arraycopy(objArr, i2, tArr, 0, length);
            System.arraycopy(this.elements, 0, tArr, length, this.tail);
        }
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }
}
