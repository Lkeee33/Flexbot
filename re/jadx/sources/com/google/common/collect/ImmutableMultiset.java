package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes12.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements Multiset<E> {
    private static final long serialVersionUID = 912559;
    public transient ImmutableList<E> asList;
    public transient ImmutableSet<Multiset.Entry<E>> entrySet;

    public static class Builder<E> extends ImmutableCollection.Builder<E> {
        public boolean buildInvoked;
        public ObjectCountHashMap<E> contents;

        public Builder() {
            this(4);
        }

        public Builder(int i2) {
            this.buildInvoked = false;
            this.contents = ObjectCountHashMap.createWithExpectedSize(i2);
        }

        public static <T> ObjectCountHashMap<T> tryGetMap(Iterable<T> iterable) {
            if (iterable instanceof RegularImmutableMultiset) {
                return ((RegularImmutableMultiset) iterable).contents;
            }
            if (iterable instanceof AbstractMapBasedMultiset) {
                return ((AbstractMapBasedMultiset) iterable).backingMap;
            }
            return null;
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public final ImmutableCollection.Builder add(Object obj) {
            addCopies(1, obj);
            return this;
        }

        public final void addCopies(int i2, Object obj) {
            Objects.requireNonNull(this.contents);
            if (i2 == 0) {
                return;
            }
            if (this.buildInvoked) {
                ObjectCountHashMap<E> objectCountHashMap = this.contents;
                ObjectCountHashMap<E> objectCountHashMap2 = new ObjectCountHashMap<>();
                objectCountHashMap2.init(objectCountHashMap.size);
                for (int iFirstIndex = objectCountHashMap.firstIndex(); iFirstIndex != -1; iFirstIndex = objectCountHashMap.nextIndex(iFirstIndex)) {
                    objectCountHashMap2.put(objectCountHashMap.getValue(iFirstIndex), objectCountHashMap.getKey(iFirstIndex));
                }
                this.contents = objectCountHashMap2;
            }
            this.buildInvoked = false;
            Preconditions.checkNotNull(obj);
            ObjectCountHashMap<E> objectCountHashMap3 = this.contents;
            objectCountHashMap3.put(objectCountHashMap3.get(obj) + i2, obj);
        }

        @Override // com.google.common.collect.ImmutableCollection.Builder
        public final ImmutableMultiset<E> build() {
            Objects.requireNonNull(this.contents);
            if (this.contents.size == 0) {
                return ImmutableMultiset.of();
            }
            this.buildInvoked = true;
            return new RegularImmutableMultiset(this.contents);
        }
    }

    public final class EntrySet extends IndexedImmutableSet<Multiset.Entry<E>> {
        private static final long serialVersionUID = 0;

        public EntrySet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof Multiset.Entry)) {
                return false;
            }
            Multiset.Entry entry = (Multiset.Entry) obj;
            if (entry.getCount() <= 0) {
                return false;
            }
            return ((RegularImmutableMultiset) ImmutableMultiset.this).contents.get(entry.getElement()) == entry.getCount();
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public final Object get(int i2) {
            return ImmutableMultiset.this.getEntry(i2);
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public final boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return ImmutableMultiset.this.elementSet().size();
        }
    }

    public static <E> Builder<E> builder() {
        return new Builder<>();
    }

    private static <E> ImmutableMultiset<E> copyFromElements(E... eArr) {
        Builder builder = new Builder();
        for (E e2 : eArr) {
            builder.addCopies(1, e2);
        }
        return builder.build();
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends Multiset.Entry<? extends E>> collection) {
        Builder builder = new Builder(collection.size());
        for (Multiset.Entry<? extends E> entry : collection) {
            builder.addCopies(entry.getCount(), entry.getElement());
        }
        return builder.build();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        Builder builder = new Builder(Multisets.inferDistinctElements(iterable));
        Objects.requireNonNull(builder.contents);
        if (iterable instanceof Multiset) {
            Multiset multiset = (Multiset) iterable;
            ObjectCountHashMap objectCountHashMapTryGetMap = Builder.tryGetMap(multiset);
            if (objectCountHashMapTryGetMap != null) {
                ObjectCountHashMap<E> objectCountHashMap = builder.contents;
                objectCountHashMap.ensureCapacity(Math.max(objectCountHashMap.size, objectCountHashMapTryGetMap.size));
                for (int iFirstIndex = objectCountHashMapTryGetMap.firstIndex(); iFirstIndex >= 0; iFirstIndex = objectCountHashMapTryGetMap.nextIndex(iFirstIndex)) {
                    builder.addCopies(objectCountHashMapTryGetMap.getValue(iFirstIndex), objectCountHashMapTryGetMap.getKey(iFirstIndex));
                }
            } else {
                Set<Multiset.Entry<E>> setEntrySet = multiset.entrySet();
                ObjectCountHashMap<E> objectCountHashMap2 = builder.contents;
                objectCountHashMap2.ensureCapacity(Math.max(objectCountHashMap2.size, setEntrySet.size()));
                for (Multiset.Entry<E> entry : multiset.entrySet()) {
                    builder.addCopies(entry.getCount(), entry.getElement());
                }
            }
        } else {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                builder.add(it.next());
            }
        }
        return builder.build();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        Builder builder = new Builder();
        while (it.hasNext()) {
            builder.add(it.next());
        }
        return builder.build();
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return copyFromElements(eArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$toImmutableMultiset$0(Object obj) {
        return 1;
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    public static <E> ImmutableMultiset<E> of(E e2) {
        return copyFromElements(e2);
    }

    public static <E> ImmutableMultiset<E> of(E e2, E e3) {
        return copyFromElements(e2, e3);
    }

    public static <E> ImmutableMultiset<E> of(E e2, E e3, E e4) {
        return copyFromElements(e2, e3, e4);
    }

    public static <E> ImmutableMultiset<E> of(E e2, E e3, E e4, E e5) {
        return copyFromElements(e2, e3, e4, e5);
    }

    public static <E> ImmutableMultiset<E> of(E e2, E e3, E e4, E e5, E e6) {
        return copyFromElements(e2, e3, e4, e5, e6);
    }

    public static <E> ImmutableMultiset<E> of(E e2, E e3, E e4, E e5, E e6, E e7, E... eArr) {
        Builder builder = new Builder();
        builder.addCopies(1, e2);
        builder.addCopies(1, e3);
        builder.addCopies(1, e4);
        builder.addCopies(1, e5);
        builder.addCopies(1, e6);
        builder.addCopies(1, e7);
        for (E e8 : eArr) {
            builder.addCopies(1, e8);
        }
        return builder.build();
    }

    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        return CollectCollectors.toImmutableMultiset(Function.identity(), new ImmutableMultiset$$ExternalSyntheticLambda0());
    }

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return CollectCollectors.toImmutableMultiset(function, toIntFunction);
    }

    @Override // com.google.common.collect.Multiset
    @Deprecated
    public final int add(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.asList = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return ((RegularImmutableMultiset) this).contents.get(obj) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public final int copyIntoArray(Object[] objArr, int i2) {
        UnmodifiableIterator<Multiset.Entry<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            Multiset.Entry<E> next = it.next();
            Arrays.fill(objArr, i2, next.getCount() + i2, next.getElement());
            i2 += next.getCount();
        }
        return i2;
    }

    @Override // com.google.common.collect.Multiset
    public abstract ImmutableSet<E> elementSet();

    @Override // com.google.common.collect.Multiset
    public final ImmutableSet<Multiset.Entry<E>> entrySet() {
        ImmutableSet<Multiset.Entry<E>> immutableSetOf = this.entrySet;
        if (immutableSetOf == null) {
            immutableSetOf = isEmpty() ? ImmutableSet.of() : new EntrySet();
            this.entrySet = immutableSetOf;
        }
        return immutableSetOf;
    }

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final boolean equals(Object obj) {
        return Multisets.equalsImpl(this, obj);
    }

    public abstract ObjectCountHashMap.MapEntry getEntry(int i2);

    @Override // java.util.Collection, com.google.common.collect.Multiset
    public final int hashCode() {
        return Sets.hashCodeImpl(entrySet());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final UnmodifiableIterator<E> iterator() {
        final UnmodifiableIterator<Multiset.Entry<E>> it = entrySet().iterator();
        return new UnmodifiableIterator<E>() { // from class: com.google.common.collect.ImmutableMultiset.1
            public E element;
            public int remaining;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.remaining > 0 || it.hasNext();
            }

            @Override // java.util.Iterator
            public final E next() {
                if (this.remaining <= 0) {
                    Multiset.Entry entry = (Multiset.Entry) it.next();
                    this.element = (E) entry.getElement();
                    this.remaining = entry.getCount();
                }
                this.remaining--;
                E e2 = this.element;
                Objects.requireNonNull(e2);
                return e2;
            }
        };
    }

    @Override // com.google.common.collect.Multiset
    @Deprecated
    public final int remove(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    @Deprecated
    public final int setCount(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multiset
    @Deprecated
    /* JADX INFO: renamed from: setCount */
    public final boolean mo20638setCount(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
