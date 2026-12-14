package com.amazon.eva.core.utils;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.eva.core.interfaces.utils.LinkedList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MutableLinkedList.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J\r\u0010\u0018\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016R\u0012\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/amazon/eva/core/utils/MutableLinkedList;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/eva/core/interfaces/utils/LinkedList;", "<init>", "()V", "syncObject", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "head", "Lcom/amazon/eva/core/utils/MutableLinkedList$Node;", "tail", "_size", "", "first", "getFirst", "()Ljava/lang/Object;", "last", "getLast", MetricsConfigurationConstants.SIZE_KEY, "getSize", "()I", "addLast", "item", "(Ljava/lang/Object;)I", "removeFirst", "toList", "", "Node", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MutableLinkedList<T> implements LinkedList<T> {
    private int _size;
    private Node<T> head;
    private final Object syncObject = new Object();
    private Node<T> tail;

    /* JADX INFO: compiled from: MutableLinkedList.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/amazon/eva/core/utils/MutableLinkedList$Node;", ExifInterface.GPS_DIRECTION_TRUE, "", "value", "<init>", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "next", "getNext", "()Lcom/amazon/eva/core/utils/MutableLinkedList$Node;", "setNext", "(Lcom/amazon/eva/core/utils/MutableLinkedList$Node;)V", "prev", "getPrev", "setPrev", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Node<T> {
        private Node<T> next;
        private Node<T> prev;
        private final T value;

        public Node(T t2) {
            this.value = t2;
        }

        public final Node<T> getNext() {
            return this.next;
        }

        public final Node<T> getPrev() {
            return this.prev;
        }

        public final T getValue() {
            return this.value;
        }

        public final void setNext(Node<T> node) {
            this.next = node;
        }

        public final void setPrev(Node<T> node) {
            this.prev = node;
        }
    }

    public final int addLast(T item) {
        int i2;
        synchronized (this.syncObject) {
            try {
                Node<T> node = new Node<>(item);
                if (this.head == null) {
                    this.head = node;
                    this.tail = node;
                } else {
                    node.setPrev(this.tail);
                    Node<T> node2 = this.tail;
                    if (node2 != null) {
                        node2.setNext(node);
                    }
                    this.tail = node;
                }
                i2 = this._size;
                this._size = i2 + 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    @Override // com.amazon.eva.core.interfaces.utils.LinkedList
    public T getFirst() {
        T value;
        synchronized (this.syncObject) {
            Node<T> node = this.head;
            value = node != null ? node.getValue() : null;
        }
        return value;
    }

    @Override // com.amazon.eva.core.interfaces.utils.LinkedList
    public T getLast() {
        T value;
        synchronized (this.syncObject) {
            Node<T> node = this.tail;
            value = node != null ? node.getValue() : null;
        }
        return value;
    }

    @Override // com.amazon.eva.core.interfaces.utils.LinkedList
    public int getSize() {
        int i2;
        synchronized (this.syncObject) {
            i2 = this._size;
        }
        return i2;
    }

    public final T removeFirst() {
        T t2;
        synchronized (this.syncObject) {
            try {
                Node<T> node = this.head;
                t2 = null;
                if (node != null) {
                    T value = node != null ? node.getValue() : null;
                    Node<T> node2 = this.head;
                    Node<T> next = node2 != null ? node2.getNext() : null;
                    this.head = next;
                    if (next == null) {
                        this.tail = null;
                    } else if (next != null) {
                        next.setPrev(null);
                    }
                    this._size--;
                    t2 = value;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t2;
    }

    @Override // com.amazon.eva.core.interfaces.utils.LinkedList
    public List<T> toList() {
        ArrayList arrayList;
        synchronized (this.syncObject) {
            arrayList = new ArrayList();
            for (Node<T> next = this.head; next != null; next = next.getNext()) {
                arrayList.add(next.getValue());
            }
        }
        return arrayList;
    }
}
