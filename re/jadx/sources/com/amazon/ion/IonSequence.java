package com.amazon.ion;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes24.dex */
public interface IonSequence extends IonContainer, List<IonValue> {
    ValueFactory add();

    ValueFactory add(int i2);

    @Override // java.util.List
    void add(int i2, IonValue ionValue) throws ContainedValueException, NullPointerException;

    @Override // java.util.List, java.util.Collection
    boolean add(IonValue ionValue) throws ContainedValueException, NullPointerException;

    boolean addAll(int i2, Collection<? extends IonValue> collection);

    @Override // java.util.List, java.util.Collection
    boolean addAll(Collection<? extends IonValue> collection);

    @Override // com.amazon.ion.IonContainer, com.amazon.ion.IonValue
    IonSequence clone() throws UnknownSymbolException;

    @Override // java.util.List, java.util.Collection
    boolean contains(Object obj);

    @Override // java.util.List, java.util.Collection
    boolean containsAll(Collection<?> collection);

    <T extends IonValue> T[] extract(Class<T> cls);

    @Override // java.util.List
    IonValue get(int i2) throws IndexOutOfBoundsException, NullValueException;

    @Override // java.util.List
    int indexOf(Object obj);

    @Override // java.util.List
    int lastIndexOf(Object obj);

    @Override // java.util.List
    ListIterator<IonValue> listIterator();

    @Override // java.util.List
    ListIterator<IonValue> listIterator(int i2);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    IonValue remove(int i2);

    @Override // java.util.List, java.util.Collection
    boolean remove(Object obj);

    @Override // java.util.List, java.util.Collection
    boolean removeAll(Collection<?> collection);

    @Override // java.util.List, java.util.Collection
    boolean retainAll(Collection<?> collection);

    @Override // java.util.List
    IonValue set(int i2, IonValue ionValue);

    @Override // java.util.List
    List<IonValue> subList(int i2, int i3);

    @Override // java.util.List, java.util.Collection
    IonValue[] toArray();

    @Override // java.util.List, java.util.Collection
    <T> T[] toArray(T[] tArr);
}
