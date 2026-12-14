package com.amazon.ion;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes24.dex */
public interface IonDatagram extends IonSequence {
    @Override // com.amazon.ion.IonSequence
    ValueFactory add(int i2) throws ContainedValueException, NullPointerException;

    @Override // com.amazon.ion.IonSequence, java.util.List
    void add(int i2, IonValue ionValue) throws ContainedValueException, NullPointerException;

    @Override // com.amazon.ion.IonSequence, java.util.List
    boolean addAll(int i2, Collection<? extends IonValue> collection);

    @Override // com.amazon.ion.IonValue
    void addTypeAnnotation(String str);

    int byteSize() throws IonException;

    @Override // com.amazon.ion.IonSequence, com.amazon.ion.IonContainer, com.amazon.ion.IonValue
    IonDatagram clone() throws UnknownSymbolException;

    @Override // com.amazon.ion.IonSequence, java.util.List
    IonValue get(int i2) throws IndexOutOfBoundsException;

    int getBytes(OutputStream outputStream) throws IOException, IonException;

    @Deprecated
    int getBytes(byte[] bArr) throws IonException;

    @Deprecated
    int getBytes(byte[] bArr, int i2) throws IonException;

    byte[] getBytes() throws IonException;

    @Override // com.amazon.ion.IonValue
    IonContainer getContainer();

    @Override // com.amazon.ion.IonValue
    SymbolTable getSymbolTable();

    @Override // com.amazon.ion.IonValue
    boolean isNullValue();

    @Override // com.amazon.ion.IonContainer, java.lang.Iterable
    Iterator<IonValue> iterator();

    @Override // com.amazon.ion.IonContainer
    void makeNull();

    @Override // com.amazon.ion.IonSequence, java.util.List
    IonValue set(int i2, IonValue ionValue);

    @Override // com.amazon.ion.IonContainer, java.util.List, java.util.Collection
    int size();

    IonValue systemGet(int i2) throws IndexOutOfBoundsException;

    ListIterator<IonValue> systemIterator();

    int systemSize();

    @Deprecated
    byte[] toBytes() throws IonException;
}
