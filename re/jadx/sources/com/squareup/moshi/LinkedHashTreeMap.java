package com.squareup.moshi;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes19.dex */
public final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Comparator<Comparable> NATURAL_ORDER = new Comparator<Comparable>() { // from class: com.squareup.moshi.LinkedHashTreeMap.1
        @Override // java.util.Comparator
        public final int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    public LinkedHashTreeMap<K, V>.EntrySet entrySet;
    public LinkedHashTreeMap<K, V>.KeySet keySet;
    public int size = 0;
    public int modCount = 0;
    public final Comparator<? super K> comparator = NATURAL_ORDER;
    public final Node<K, V> header = new Node<>();
    public Node<K, V>[] table = new Node[16];
    public int threshold = 12;

    public static final class AvlBuilder<K, V> {
        public int leavesSkipped;
        public int leavesToSkip;
        public int size;
        public Node<K, V> stack;

        public final void add(Node<K, V> node) {
            node.right = null;
            node.parent = null;
            node.left = null;
            node.height = 1;
            int i2 = this.leavesToSkip;
            if (i2 > 0) {
                int i3 = this.size;
                if ((i3 & 1) == 0) {
                    this.size = i3 + 1;
                    this.leavesToSkip = i2 - 1;
                    this.leavesSkipped++;
                }
            }
            node.parent = this.stack;
            this.stack = node;
            int i4 = this.size;
            int i5 = i4 + 1;
            this.size = i5;
            int i6 = this.leavesToSkip;
            if (i6 > 0 && (i5 & 1) == 0) {
                this.size = i4 + 2;
                this.leavesToSkip = i6 - 1;
                this.leavesSkipped++;
            }
            int i7 = 4;
            while (true) {
                int i8 = i7 - 1;
                if ((this.size & i8) != i8) {
                    return;
                }
                int i9 = this.leavesSkipped;
                if (i9 == 0) {
                    Node<K, V> node2 = this.stack;
                    Node<K, V> node3 = node2.parent;
                    Node<K, V> node4 = node3.parent;
                    node3.parent = node4.parent;
                    this.stack = node3;
                    node3.left = node4;
                    node3.right = node2;
                    node3.height = node2.height + 1;
                    node4.parent = node3;
                    node2.parent = node3;
                } else if (i9 == 1) {
                    Node<K, V> node5 = this.stack;
                    Node<K, V> node6 = node5.parent;
                    this.stack = node6;
                    node6.right = node5;
                    node6.height = node5.height + 1;
                    node5.parent = node6;
                    this.leavesSkipped = 0;
                } else if (i9 == 2) {
                    this.leavesSkipped = 0;
                }
                i7 *= 2;
            }
        }
    }

    public static class AvlIterator<K, V> {
        public Node<K, V> stackTop;
    }

    public final class EntrySet extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: com.squareup.moshi.LinkedHashTreeMap$EntrySet$1, reason: invalid class name */
        public class AnonymousClass1 extends LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>> {
        }

        public EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashTreeMap.this.clear();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Node nodeFind;
            V v2;
            Object value;
            if (obj instanceof Map.Entry) {
                LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Node node = null;
                if (key != null) {
                    try {
                        nodeFind = linkedHashTreeMap.find(key, false);
                    } catch (ClassCastException unused) {
                        nodeFind = null;
                    }
                } else {
                    nodeFind = null;
                }
                if (nodeFind != null && ((v2 = nodeFind.value) == (value = entry.getValue()) || (v2 != null && v2.equals(value)))) {
                    node = nodeFind;
                }
                if (node != null) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new AnonymousClass1();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Node nodeFind;
            V v2;
            Object value;
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                Node node = null;
                if (key != null) {
                    try {
                        nodeFind = linkedHashTreeMap.find(key, false);
                    } catch (ClassCastException unused) {
                        nodeFind = null;
                    }
                } else {
                    nodeFind = null;
                }
                if (nodeFind != null && ((v2 = nodeFind.value) == (value = entry.getValue()) || (v2 != null && v2.equals(value)))) {
                    node = nodeFind;
                }
                if (node != null) {
                    linkedHashTreeMap.removeInternal(node, true);
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    public final class KeySet extends AbstractSet<K> {

        /* JADX INFO: renamed from: com.squareup.moshi.LinkedHashTreeMap$KeySet$1, reason: invalid class name */
        public class AnonymousClass1 extends LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<K> {
            @Override // com.squareup.moshi.LinkedHashTreeMap.LinkedTreeMapIterator, java.util.Iterator
            public final K next() {
                return nextNode().key;
            }
        }

        public KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new AnonymousClass1();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            Node<K, V> nodeFind = null;
            if (obj != null) {
                try {
                    nodeFind = linkedHashTreeMap.find(obj, false);
                } catch (ClassCastException unused) {
                }
            }
            if (nodeFind != null) {
                linkedHashTreeMap.removeInternal(nodeFind, true);
            }
            return nodeFind != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    public abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
        public int expectedModCount;
        public Node<K, V> lastReturned = null;
        public Node<K, V> next;

        public LinkedTreeMapIterator() {
            this.next = LinkedHashTreeMap.this.header.next;
            this.expectedModCount = LinkedHashTreeMap.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public Object next() {
            return nextNode();
        }

        public final Node<K, V> nextNode() {
            Node<K, V> node = this.next;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (node == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            this.next = node.next;
            this.lastReturned = node;
            return node;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node<K, V> node = this.lastReturned;
            if (node == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            linkedHashTreeMap.removeInternal(node, true);
            this.lastReturned = null;
            this.expectedModCount = linkedHashTreeMap.modCount;
        }
    }

    public static final class Node<K, V> implements Map.Entry<K, V> {
        public final int hash;
        public int height;
        public final K key;
        public Node<K, V> left;
        public Node<K, V> next;
        public Node<K, V> parent;
        public Node<K, V> prev;
        public Node<K, V> right;
        public V value;

        public Node() {
            this.key = null;
            this.hash = -1;
            this.prev = this;
            this.next = this;
        }

        public Node(Node<K, V> node, K k2, int i2, Node<K, V> node2, Node<K, V> node3) {
            this.parent = node;
            this.key = k2;
            this.hash = i2;
            this.height = 1;
            this.next = node2;
            this.prev = node3;
            node3.next = this;
            node2.prev = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                K k2 = this.key;
                if (k2 != null ? k2.equals(entry.getKey()) : entry.getKey() == null) {
                    V v2 = this.value;
                    if (v2 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (v2.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            K k2 = this.key;
            int iHashCode = k2 == null ? 0 : k2.hashCode();
            V v2 = this.value;
            return iHashCode ^ (v2 != null ? v2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v2) {
            V v3 = this.value;
            this.value = v2;
            return v3;
        }

        public final String toString() {
            return this.key + "=" + this.value;
        }
    }

    public static <K, V> Node<K, V>[] doubleCapacity(Node<K, V>[] nodeArr) {
        Node<K, V> node;
        Node<K, V> node2;
        Node<K, V> node3;
        int length = nodeArr.length;
        Node<K, V>[] nodeArr2 = new Node[length * 2];
        AvlIterator avlIterator = new AvlIterator();
        AvlBuilder avlBuilder = new AvlBuilder();
        AvlBuilder avlBuilder2 = new AvlBuilder();
        for (int i2 = 0; i2 < length; i2++) {
            Node<K, V> node4 = nodeArr[i2];
            if (node4 != null) {
                Node<K, V> node5 = null;
                Node<K, V> node6 = null;
                for (Node<K, V> node7 = node4; node7 != null; node7 = node7.left) {
                    node7.parent = node6;
                    node6 = node7;
                }
                avlIterator.stackTop = node6;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Node<K, V> node8 = avlIterator.stackTop;
                    if (node8 == null) {
                        node8 = null;
                    } else {
                        Node<K, V> node9 = node8.parent;
                        node8.parent = null;
                        Node<K, V> node10 = node8.right;
                        while (true) {
                            Node<K, V> node11 = node10;
                            node = node9;
                            node9 = node11;
                            if (node9 == null) {
                                break;
                            }
                            node9.parent = node;
                            node10 = node9.left;
                        }
                        avlIterator.stackTop = node;
                    }
                    if (node8 == null) {
                        break;
                    }
                    if ((node8.hash & length) == 0) {
                        i3++;
                    } else {
                        i4++;
                    }
                }
                avlBuilder.leavesToSkip = ((Integer.highestOneBit(i3) * 2) - 1) - i3;
                avlBuilder.size = 0;
                avlBuilder.leavesSkipped = 0;
                avlBuilder.stack = null;
                avlBuilder2.leavesToSkip = ((Integer.highestOneBit(i4) * 2) - 1) - i4;
                avlBuilder2.size = 0;
                avlBuilder2.leavesSkipped = 0;
                avlBuilder2.stack = null;
                Node<K, V> node12 = null;
                while (node4 != null) {
                    node4.parent = node12;
                    node12 = node4;
                    node4 = node4.left;
                }
                avlIterator.stackTop = node12;
                while (true) {
                    Node<K, V> node13 = avlIterator.stackTop;
                    if (node13 == null) {
                        node13 = null;
                    } else {
                        Node<K, V> node14 = node13.parent;
                        node13.parent = null;
                        Node<K, V> node15 = node13.right;
                        while (true) {
                            Node<K, V> node16 = node15;
                            node2 = node14;
                            node14 = node16;
                            if (node14 == null) {
                                break;
                            }
                            node14.parent = node2;
                            node15 = node14.left;
                        }
                        avlIterator.stackTop = node2;
                    }
                    if (node13 == null) {
                        break;
                    }
                    if ((node13.hash & length) == 0) {
                        avlBuilder.add(node13);
                    } else {
                        avlBuilder2.add(node13);
                    }
                }
                if (i3 > 0) {
                    node3 = avlBuilder.stack;
                    if (node3.parent != null) {
                        throw new IllegalStateException();
                    }
                } else {
                    node3 = null;
                }
                nodeArr2[i2] = node3;
                int i5 = i2 + length;
                if (i4 > 0) {
                    node5 = avlBuilder2.stack;
                    if (node5.parent != null) {
                        throw new IllegalStateException();
                    }
                }
                nodeArr2[i5] = node5;
            }
        }
        return nodeArr2;
    }

    private static int secondaryHash(int i2) {
        int i3 = i2 ^ ((i2 >>> 20) ^ (i2 >>> 12));
        return (i3 >>> 4) ^ ((i3 >>> 7) ^ i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        Node<K, V> node = this.header;
        Node<K, V> node2 = node.next;
        while (node2 != node) {
            Node<K, V> node3 = node2.next;
            node2.prev = null;
            node2.next = null;
            node2 = node3;
        }
        node.prev = node;
        node.next = node;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Node<K, V> nodeFind = null;
        if (obj != 0) {
            try {
                nodeFind = find(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return nodeFind != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.EntrySet entrySet = this.entrySet;
        if (entrySet != null) {
            return entrySet;
        }
        LinkedHashTreeMap<K, V>.EntrySet entrySet2 = new EntrySet();
        this.entrySet = entrySet2;
        return entrySet2;
    }

    public final Node<K, V> find(K k2, boolean z2) {
        int iCompareTo;
        Node<K, V> node;
        Node<K, V>[] nodeArr = this.table;
        int iSecondaryHash = secondaryHash(k2.hashCode());
        int length = (nodeArr.length - 1) & iSecondaryHash;
        Node<K, V> node2 = nodeArr[length];
        Comparator<? super K> comparator = this.comparator;
        if (node2 != null) {
            Comparable comparable = comparator == NATURAL_ORDER ? (Comparable) k2 : null;
            while (true) {
                K k3 = node2.key;
                iCompareTo = comparable != null ? comparable.compareTo(k3) : comparator.compare(k2, k3);
                if (iCompareTo == 0) {
                    return node2;
                }
                Node<K, V> node3 = iCompareTo < 0 ? node2.left : node2.right;
                if (node3 == null) {
                    break;
                }
                node2 = node3;
            }
        } else {
            iCompareTo = 0;
        }
        int i2 = iCompareTo;
        if (!z2) {
            return null;
        }
        Node<K, V> node4 = this.header;
        if (node2 != null) {
            Node<K, V> node5 = node2;
            node = new Node<>(node5, k2, iSecondaryHash, node4, node4.prev);
            if (i2 < 0) {
                node5.left = node;
            } else {
                node5.right = node;
            }
            rebalance(node5, true);
        } else {
            if (comparator == NATURAL_ORDER && !(k2 instanceof Comparable)) {
                throw new ClassCastException(k2.getClass().getName().concat(" is not Comparable"));
            }
            node = new Node<>(node2, k2, iSecondaryHash, node4, node4.prev);
            nodeArr[length] = node;
        }
        int i3 = this.size;
        this.size = i3 + 1;
        if (i3 > this.threshold) {
            Node<K, V>[] nodeArrDoubleCapacity = doubleCapacity(this.table);
            this.table = nodeArrDoubleCapacity;
            this.threshold = (nodeArrDoubleCapacity.length / 4) + (nodeArrDoubleCapacity.length / 2);
        }
        this.modCount++;
        return node;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Node<K, V> nodeFind;
        if (obj != 0) {
            try {
                nodeFind = find(obj, false);
            } catch (ClassCastException unused) {
                nodeFind = null;
            }
        } else {
            nodeFind = null;
        }
        if (nodeFind != null) {
            return nodeFind.value;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        LinkedHashTreeMap<K, V>.KeySet keySet = this.keySet;
        if (keySet != null) {
            return keySet;
        }
        LinkedHashTreeMap<K, V>.KeySet keySet2 = new KeySet();
        this.keySet = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(K k2, V v2) {
        if (k2 == null) {
            throw new NullPointerException("key == null");
        }
        Node<K, V> nodeFind = find(k2, true);
        V v3 = nodeFind.value;
        nodeFind.value = v2;
        return v3;
    }

    public final void rebalance(Node<K, V> node, boolean z2) {
        while (node != null) {
            Node<K, V> node2 = node.left;
            Node<K, V> node3 = node.right;
            int i2 = node2 != null ? node2.height : 0;
            int i3 = node3 != null ? node3.height : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                Node<K, V> node4 = node3.left;
                Node<K, V> node5 = node3.right;
                int i5 = (node4 != null ? node4.height : 0) - (node5 != null ? node5.height : 0);
                if (i5 != -1 && (i5 != 0 || z2)) {
                    rotateRight(node3);
                }
                rotateLeft(node);
                if (z2) {
                    return;
                }
            } else if (i4 == 2) {
                Node<K, V> node6 = node2.left;
                Node<K, V> node7 = node2.right;
                int i6 = (node6 != null ? node6.height : 0) - (node7 != null ? node7.height : 0);
                if (i6 != 1 && (i6 != 0 || z2)) {
                    rotateLeft(node2);
                }
                rotateRight(node);
                if (z2) {
                    return;
                }
            } else if (i4 == 0) {
                node.height = i2 + 1;
                if (z2) {
                    return;
                }
            } else {
                node.height = Math.max(i2, i3) + 1;
                if (!z2) {
                    return;
                }
            }
            node = node.parent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        Node<K, V> nodeFind;
        if (obj != 0) {
            try {
                nodeFind = find(obj, false);
            } catch (ClassCastException unused) {
                nodeFind = null;
            }
        } else {
            nodeFind = null;
        }
        if (nodeFind != null) {
            removeInternal(nodeFind, true);
        }
        if (nodeFind != null) {
            return nodeFind.value;
        }
        return null;
    }

    public final void removeInternal(Node<K, V> node, boolean z2) {
        Node<K, V> node2;
        Node<K, V> node3;
        int i2;
        if (z2) {
            Node<K, V> node4 = node.prev;
            node4.next = node.next;
            node.next.prev = node4;
            node.prev = null;
            node.next = null;
        }
        Node<K, V> node5 = node.left;
        Node<K, V> node6 = node.right;
        Node<K, V> node7 = node.parent;
        int i3 = 0;
        if (node5 == null || node6 == null) {
            if (node5 != null) {
                replaceInParent(node, node5);
                node.left = null;
            } else if (node6 != null) {
                replaceInParent(node, node6);
                node.right = null;
            } else {
                replaceInParent(node, null);
            }
            rebalance(node7, false);
            this.size--;
            this.modCount++;
            return;
        }
        if (node5.height > node6.height) {
            Node<K, V> node8 = node5.right;
            while (true) {
                Node<K, V> node9 = node8;
                node3 = node5;
                node5 = node9;
                if (node5 == null) {
                    break;
                } else {
                    node8 = node5.right;
                }
            }
        } else {
            Node<K, V> node10 = node6.left;
            while (true) {
                node2 = node6;
                node6 = node10;
                if (node6 == null) {
                    break;
                } else {
                    node10 = node6.left;
                }
            }
            node3 = node2;
        }
        removeInternal(node3, false);
        Node<K, V> node11 = node.left;
        if (node11 != null) {
            i2 = node11.height;
            node3.left = node11;
            node11.parent = node3;
            node.left = null;
        } else {
            i2 = 0;
        }
        Node<K, V> node12 = node.right;
        if (node12 != null) {
            i3 = node12.height;
            node3.right = node12;
            node12.parent = node3;
            node.right = null;
        }
        node3.height = Math.max(i2, i3) + 1;
        replaceInParent(node, node3);
    }

    public final void replaceInParent(Node<K, V> node, Node<K, V> node2) {
        Node<K, V> node3 = node.parent;
        node.parent = null;
        if (node2 != null) {
            node2.parent = node3;
        }
        if (node3 == null) {
            int i2 = node.hash;
            Node<K, V>[] nodeArr = this.table;
            nodeArr[i2 & (nodeArr.length - 1)] = node2;
        } else if (node3.left == node) {
            node3.left = node2;
        } else {
            node3.right = node2;
        }
    }

    public final void rotateLeft(Node<K, V> node) {
        Node<K, V> node2 = node.left;
        Node<K, V> node3 = node.right;
        Node<K, V> node4 = node3.left;
        Node<K, V> node5 = node3.right;
        node.right = node4;
        if (node4 != null) {
            node4.parent = node;
        }
        replaceInParent(node, node3);
        node3.left = node;
        node.parent = node3;
        int iMax = Math.max(node2 != null ? node2.height : 0, node4 != null ? node4.height : 0) + 1;
        node.height = iMax;
        node3.height = Math.max(iMax, node5 != null ? node5.height : 0) + 1;
    }

    public final void rotateRight(Node<K, V> node) {
        Node<K, V> node2 = node.left;
        Node<K, V> node3 = node.right;
        Node<K, V> node4 = node2.left;
        Node<K, V> node5 = node2.right;
        node.left = node5;
        if (node5 != null) {
            node5.parent = node;
        }
        replaceInParent(node, node2);
        node2.right = node;
        node.parent = node2;
        int iMax = Math.max(node3 != null ? node3.height : 0, node5 != null ? node5.height : 0) + 1;
        node.height = iMax;
        node2.height = Math.max(iMax, node4 != null ? node4.height : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.size;
    }
}
