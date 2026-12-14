package kotlin.collections.builders;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: ListBuilder.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \b*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lkotlin/collections/builders/ListBuilder;", "E", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "Lkotlin/collections/AbstractMutableList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Companion", "Itr", "BuilderSubList", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ListBuilder<E> extends AbstractMutableList<E> implements List<E>, RandomAccess, Serializable {
    private static final Companion Companion = new Companion(0);
    private static final ListBuilder Empty;
    public E[] backing;
    public boolean isReadOnly;
    public int length;

    /* JADX INFO: compiled from: ListBuilder.kt */
    public static final class BuilderSubList<E> extends AbstractMutableList<E> implements RandomAccess, Serializable {
        public E[] backing;
        public int length;
        public final int offset;
        public final BuilderSubList<E> parent;
        public final ListBuilder<E> root;

        /* JADX INFO: compiled from: ListBuilder.kt */
        public static final class Itr<E> implements ListIterator<E>, KMutableListIterator {
            public int expectedModCount;
            public int index;
            public int lastIndex;
            public final BuilderSubList<E> list;

            public Itr(BuilderSubList<E> list, int i2) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.list = list;
                this.index = i2;
                this.lastIndex = -1;
                this.expectedModCount = ((AbstractList) list).modCount;
            }

            @Override // java.util.ListIterator
            public final void add(E e2) {
                checkForComodification$1();
                int i2 = this.index;
                this.index = i2 + 1;
                BuilderSubList<E> builderSubList = this.list;
                builderSubList.add(i2, e2);
                this.lastIndex = -1;
                this.expectedModCount = ((AbstractList) builderSubList).modCount;
            }

            public final void checkForComodification$1() {
                if (((AbstractList) this.list.root).modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.index < this.list.length;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.index > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final E next() {
                checkForComodification$1();
                int i2 = this.index;
                BuilderSubList<E> builderSubList = this.list;
                if (i2 >= builderSubList.length) {
                    throw new NoSuchElementException();
                }
                int i3 = this.index;
                this.index = i3 + 1;
                this.lastIndex = i3;
                return (E) builderSubList.backing[builderSubList.offset + this.lastIndex];
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.index;
            }

            @Override // java.util.ListIterator
            public final E previous() {
                checkForComodification$1();
                int i2 = this.index;
                if (i2 <= 0) {
                    throw new NoSuchElementException();
                }
                int i3 = i2 - 1;
                this.index = i3;
                this.lastIndex = i3;
                BuilderSubList<E> builderSubList = this.list;
                return (E) builderSubList.backing[builderSubList.offset + this.lastIndex];
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return this.index - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                checkForComodification$1();
                int i2 = this.lastIndex;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                BuilderSubList<E> builderSubList = this.list;
                builderSubList.removeAt(i2);
                this.index = this.lastIndex;
                this.lastIndex = -1;
                this.expectedModCount = ((AbstractList) builderSubList).modCount;
            }

            @Override // java.util.ListIterator
            public final void set(E e2) {
                checkForComodification$1();
                int i2 = this.lastIndex;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.list.set(i2, e2);
            }
        }

        public BuilderSubList(E[] backing, int i2, int i3, BuilderSubList<E> builderSubList, ListBuilder<E> root) {
            Intrinsics.checkNotNullParameter(backing, "backing");
            Intrinsics.checkNotNullParameter(root, "root");
            this.backing = backing;
            this.offset = i2;
            this.length = i3;
            this.parent = builderSubList;
            this.root = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
        public final void add(int i2, E e2) {
            checkIsMutable();
            checkForComodification();
            kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
            int i3 = this.length;
            companion.getClass();
            kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i2, i3);
            addAtInternal(this.offset + i2, e2);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(E e2) {
            checkIsMutable();
            checkForComodification();
            addAtInternal(this.offset + this.length, e2);
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i2, Collection<? extends E> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            checkIsMutable();
            checkForComodification();
            kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
            int i3 = this.length;
            companion.getClass();
            kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i2, i3);
            int size = elements.size();
            addAllInternal(elements, this.offset + i2, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection<? extends E> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            checkIsMutable();
            checkForComodification();
            int size = elements.size();
            addAllInternal(elements, this.offset + this.length, size);
            return size > 0;
        }

        public final void addAllInternal(Collection collection, int i2, int i3) {
            ((AbstractList) this).modCount++;
            ListBuilder<E> listBuilder = this.root;
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.addAllInternal(collection, i2, i3);
            } else {
                listBuilder.addAllInternal$1(collection, i2, i3);
            }
            this.backing = (E[]) listBuilder.backing;
            this.length += i3;
        }

        public final void addAtInternal(int i2, E e2) {
            ((AbstractList) this).modCount++;
            ListBuilder<E> listBuilder = this.root;
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.addAtInternal(i2, e2);
            } else {
                ListBuilder.access$addAtInternal(listBuilder, i2, e2);
            }
            this.backing = (E[]) listBuilder.backing;
            this.length++;
        }

        public final void checkForComodification() {
            if (((AbstractList) this.root).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        public final void checkIsMutable() {
            if (this.root.isReadOnly) {
                throw new UnsupportedOperationException();
            }
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            checkIsMutable();
            checkForComodification();
            removeRangeInternal(this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            checkForComodification();
            if (obj == this) {
                return true;
            }
            if (obj instanceof List) {
                return ListBuilderKt.subarrayContentEquals(this.backing, this.offset, this.length, (List) obj);
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public final E get(int i2) {
            checkForComodification();
            kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
            int i3 = this.length;
            companion.getClass();
            kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(i2, i3);
            return this.backing[this.offset + i2];
        }

        @Override // kotlin.collections.AbstractMutableList
        /* JADX INFO: renamed from: getSize */
        public final int getLength() {
            checkForComodification();
            return this.length;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            checkForComodification();
            return ListBuilderKt.subarrayContentHashCode(this.backing, this.offset, this.length);
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            checkForComodification();
            for (int i2 = 0; i2 < this.length; i2++) {
                if (Intrinsics.areEqual(this.backing[this.offset + i2], obj)) {
                    return i2;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            checkForComodification();
            return this.length == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            checkForComodification();
            for (int i2 = this.length - 1; i2 >= 0; i2--) {
                if (Intrinsics.areEqual(this.backing[this.offset + i2], obj)) {
                    return i2;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<E> listIterator(int i2) {
            checkForComodification();
            kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
            int i3 = this.length;
            companion.getClass();
            kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i2, i3);
            return new Itr(this, i2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object obj) {
            checkIsMutable();
            checkForComodification();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                removeAt(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(Collection<?> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            checkIsMutable();
            checkForComodification();
            return retainOrRemoveAllInternal(this.offset, this.length, elements, false) > 0;
        }

        @Override // kotlin.collections.AbstractMutableList
        public final E removeAt(int i2) {
            checkIsMutable();
            checkForComodification();
            kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
            int i3 = this.length;
            companion.getClass();
            kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(i2, i3);
            return removeAtInternal(this.offset + i2);
        }

        public final E removeAtInternal(int i2) {
            ((AbstractList) this).modCount++;
            BuilderSubList<E> builderSubList = this.parent;
            E eRemoveAtInternal = builderSubList != null ? builderSubList.removeAtInternal(i2) : (E) this.root.removeAtInternal$1(i2);
            this.length--;
            return eRemoveAtInternal;
        }

        public final void removeRangeInternal(int i2, int i3) {
            if (i3 > 0) {
                ((AbstractList) this).modCount++;
            }
            BuilderSubList<E> builderSubList = this.parent;
            if (builderSubList != null) {
                builderSubList.removeRangeInternal(i2, i3);
            } else {
                this.root.removeRangeInternal$1(i2, i3);
            }
            this.length -= i3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(Collection<?> elements) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            checkIsMutable();
            checkForComodification();
            return retainOrRemoveAllInternal(this.offset, this.length, elements, true) > 0;
        }

        public final int retainOrRemoveAllInternal(int i2, int i3, Collection<? extends E> collection, boolean z2) {
            BuilderSubList<E> builderSubList = this.parent;
            int iRetainOrRemoveAllInternal = builderSubList != null ? builderSubList.retainOrRemoveAllInternal(i2, i3, collection, z2) : this.root.retainOrRemoveAllInternal$1(i2, i3, collection, z2);
            if (iRetainOrRemoveAllInternal > 0) {
                ((AbstractList) this).modCount++;
            }
            this.length -= iRetainOrRemoveAllInternal;
            return iRetainOrRemoveAllInternal;
        }

        @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
        public final E set(int i2, E e2) {
            checkIsMutable();
            checkForComodification();
            kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
            int i3 = this.length;
            companion.getClass();
            kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(i2, i3);
            E[] eArr = this.backing;
            int i4 = this.offset + i2;
            E e3 = eArr[i4];
            eArr[i4] = e2;
            return e3;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List<E> subList(int i2, int i3) {
            kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
            int i4 = this.length;
            companion.getClass();
            kotlin.collections.AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, i4);
            return new BuilderSubList(this.backing, this.offset + i2, i3 - i2, this, this.root);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray() {
            checkForComodification();
            E[] eArr = this.backing;
            int i2 = this.length;
            int i3 = this.offset;
            return ArraysKt___ArraysJvmKt.copyOfRange(eArr, i3, i2 + i3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final <T> T[] toArray(T[] array) {
            Intrinsics.checkNotNullParameter(array, "array");
            checkForComodification();
            int length = array.length;
            int i2 = this.length;
            int i3 = this.offset;
            if (length >= i2) {
                ArraysKt___ArraysJvmKt.copyInto(this.backing, array, 0, i3, i2 + i3);
                return (T[]) CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(this.length, array);
            }
            T[] tArr = (T[]) Arrays.copyOfRange(this.backing, i3, i2 + i3, array.getClass());
            Intrinsics.checkNotNullExpressionValue(tArr, "copyOfRange(...)");
            return tArr;
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            checkForComodification();
            return ListBuilderKt.subarrayContentToString(this.backing, this.offset, this.length, this);
        }
    }

    /* JADX INFO: compiled from: ListBuilder.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\bB¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0084\b¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lkotlin/collections/builders/ListBuilder$Companion;", "", "<init>", "()V", "Empty", "Lkotlin/collections/builders/ListBuilder;", "", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX INFO: compiled from: ListBuilder.kt */
    public static final class Itr<E> implements ListIterator<E>, KMutableListIterator {
        public int expectedModCount;
        public int index;
        public int lastIndex;
        public final ListBuilder<E> list;

        public Itr(ListBuilder<E> list, int i2) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
            this.index = i2;
            this.lastIndex = -1;
            this.expectedModCount = ((AbstractList) list).modCount;
        }

        @Override // java.util.ListIterator
        public final void add(E e2) {
            checkForComodification$2();
            int i2 = this.index;
            this.index = i2 + 1;
            ListBuilder<E> listBuilder = this.list;
            listBuilder.add(i2, e2);
            this.lastIndex = -1;
            this.expectedModCount = ((AbstractList) listBuilder).modCount;
        }

        public final void checkForComodification$2() {
            if (((AbstractList) this.list).modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.index < this.list.length;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.index > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
            checkForComodification$2();
            int i2 = this.index;
            ListBuilder<E> listBuilder = this.list;
            if (i2 >= listBuilder.length) {
                throw new NoSuchElementException();
            }
            int i3 = this.index;
            this.index = i3 + 1;
            this.lastIndex = i3;
            return (E) listBuilder.backing[this.lastIndex];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.index;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            checkForComodification$2();
            int i2 = this.index;
            if (i2 <= 0) {
                throw new NoSuchElementException();
            }
            int i3 = i2 - 1;
            this.index = i3;
            this.lastIndex = i3;
            return (E) this.list.backing[this.lastIndex];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.index - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            checkForComodification$2();
            int i2 = this.lastIndex;
            if (i2 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            ListBuilder<E> listBuilder = this.list;
            listBuilder.removeAt(i2);
            this.index = this.lastIndex;
            this.lastIndex = -1;
            this.expectedModCount = ((AbstractList) listBuilder).modCount;
        }

        @Override // java.util.ListIterator
        public final void set(E e2) {
            checkForComodification$2();
            int i2 = this.lastIndex;
            if (i2 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.list.set(i2, e2);
        }
    }

    static {
        ListBuilder listBuilder = new ListBuilder(0);
        listBuilder.isReadOnly = true;
        Empty = listBuilder;
    }

    public ListBuilder() {
        this((Object) null);
    }

    public ListBuilder(int i2) {
        this.backing = (E[]) ListBuilderKt.arrayOfUninitializedElements(i2);
    }

    public /* synthetic */ ListBuilder(Object obj) {
        this(10);
    }

    public static final void access$addAtInternal(ListBuilder listBuilder, int i2, Object obj) {
        ((AbstractList) listBuilder).modCount++;
        listBuilder.insertAtInternal(i2, 1);
        ((E[]) listBuilder.backing)[i2] = obj;
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public final void add(int i2, E e2) {
        checkIsMutable$1();
        kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
        int i3 = this.length;
        companion.getClass();
        kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i2, i3);
        ((AbstractList) this).modCount++;
        insertAtInternal(i2, 1);
        this.backing[i2] = e2;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e2) {
        checkIsMutable$1();
        int i2 = this.length;
        ((AbstractList) this).modCount++;
        insertAtInternal(i2, 1);
        this.backing[i2] = e2;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        checkIsMutable$1();
        kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
        int i3 = this.length;
        companion.getClass();
        kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i2, i3);
        int size = elements.size();
        addAllInternal$1(elements, i2, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        checkIsMutable$1();
        int size = elements.size();
        addAllInternal$1(elements, this.length, size);
        return size > 0;
    }

    public final void addAllInternal$1(Collection collection, int i2, int i3) {
        ((AbstractList) this).modCount++;
        insertAtInternal(i2, i3);
        Iterator<E> it = collection.iterator();
        for (int i4 = 0; i4 < i3; i4++) {
            this.backing[i2 + i4] = it.next();
        }
    }

    public final ListBuilder build() {
        checkIsMutable$1();
        this.isReadOnly = true;
        return this.length > 0 ? this : Empty;
    }

    public final void checkIsMutable$1() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        checkIsMutable$1();
        removeRangeInternal$1(0, this.length);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (ListBuilderKt.subarrayContentEquals(this.backing, 0, this.length, (List) obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i2) {
        kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
        int i3 = this.length;
        companion.getClass();
        kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(i2, i3);
        return this.backing[i2];
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: getSize, reason: from getter */
    public final int getLength() {
        return this.length;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        return ListBuilderKt.subarrayContentHashCode(this.backing, 0, this.length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i2 = 0; i2 < this.length; i2++) {
            if (Intrinsics.areEqual(this.backing[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    public final void insertAtInternal(int i2, int i3) {
        int i4 = this.length + i3;
        if (i4 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.backing;
        if (i4 > eArr.length) {
            kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
            int length = eArr.length;
            companion.getClass();
            this.backing = (E[]) ListBuilderKt.copyOfUninitializedElements(this.backing, kotlin.collections.AbstractList.Companion.newCapacity$kotlin_stdlib(length, i4));
        }
        E[] eArr2 = this.backing;
        ArraysKt___ArraysJvmKt.copyInto(eArr2, eArr2, i2 + i3, i2, this.length);
        this.length += i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.length == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i2 = this.length - 1; i2 >= 0; i2--) {
            if (Intrinsics.areEqual(this.backing[i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int i2) {
        kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
        int i3 = this.length;
        companion.getClass();
        kotlin.collections.AbstractList.Companion.checkPositionIndex$kotlin_stdlib(i2, i3);
        return new Itr(this, i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        checkIsMutable$1();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            removeAt(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        checkIsMutable$1();
        return retainOrRemoveAllInternal$1(0, this.length, elements, false) > 0;
    }

    @Override // kotlin.collections.AbstractMutableList
    public final E removeAt(int i2) {
        checkIsMutable$1();
        kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
        int i3 = this.length;
        companion.getClass();
        kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(i2, i3);
        return removeAtInternal$1(i2);
    }

    public final E removeAtInternal$1(int i2) {
        ((AbstractList) this).modCount++;
        E[] eArr = this.backing;
        E e2 = eArr[i2];
        ArraysKt___ArraysJvmKt.copyInto(eArr, eArr, i2, i2 + 1, this.length);
        ListBuilderKt.resetAt(this.backing, this.length - 1);
        this.length--;
        return e2;
    }

    public final void removeRangeInternal$1(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        E[] eArr = this.backing;
        ArraysKt___ArraysJvmKt.copyInto(eArr, eArr, i2, i2 + i3, this.length);
        E[] eArr2 = this.backing;
        int i4 = this.length;
        ListBuilderKt.resetRange(eArr2, i4 - i3, i4);
        this.length -= i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<?> elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        checkIsMutable$1();
        return retainOrRemoveAllInternal$1(0, this.length, elements, true) > 0;
    }

    public final int retainOrRemoveAllInternal$1(int i2, int i3, Collection<? extends E> collection, boolean z2) {
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = i2 + i4;
            if (collection.contains(this.backing[i6]) == z2) {
                E[] eArr = this.backing;
                i4++;
                eArr[i5 + i2] = eArr[i6];
                i5++;
            } else {
                i4++;
            }
        }
        int i7 = i3 - i5;
        E[] eArr2 = this.backing;
        ArraysKt___ArraysJvmKt.copyInto(eArr2, eArr2, i2 + i5, i3 + i2, this.length);
        E[] eArr3 = this.backing;
        int i8 = this.length;
        ListBuilderKt.resetRange(eArr3, i8 - i7, i8);
        if (i7 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.length -= i7;
        return i7;
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public final E set(int i2, E e2) {
        checkIsMutable$1();
        kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
        int i3 = this.length;
        companion.getClass();
        kotlin.collections.AbstractList.Companion.checkElementIndex$kotlin_stdlib(i2, i3);
        E[] eArr = this.backing;
        E e3 = eArr[i2];
        eArr[i2] = e2;
        return e3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List<E> subList(int i2, int i3) {
        kotlin.collections.AbstractList.Companion companion = kotlin.collections.AbstractList.INSTANCE;
        int i4 = this.length;
        companion.getClass();
        kotlin.collections.AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, i4);
        return new BuilderSubList(this.backing, i2, i3 - i2, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return ArraysKt___ArraysJvmKt.copyOfRange(this.backing, 0, this.length);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        int length = array.length;
        int i2 = this.length;
        if (length >= i2) {
            ArraysKt___ArraysJvmKt.copyInto(this.backing, array, 0, 0, i2);
            return (T[]) CollectionsKt__CollectionsJVMKt.terminateCollectionToArray(this.length, array);
        }
        T[] tArr = (T[]) Arrays.copyOfRange(this.backing, 0, i2, array.getClass());
        Intrinsics.checkNotNullExpressionValue(tArr, "copyOfRange(...)");
        return tArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return ListBuilderKt.subarrayContentToString(this.backing, 0, this.length, this);
    }
}
