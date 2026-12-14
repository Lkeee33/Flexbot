package com.amazon.ion;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;

/* JADX INFO: loaded from: classes24.dex */
public interface ValueFactory {
    <T extends IonValue> T clone(T t2) throws IonException;

    IonBlob newBlob(byte[] bArr);

    IonBlob newBlob(byte[] bArr, int i2, int i3);

    IonBool newBool(Boolean bool);

    IonBool newBool(boolean z2);

    IonClob newClob(byte[] bArr);

    IonClob newClob(byte[] bArr, int i2, int i3);

    IonDecimal newDecimal(double d2);

    IonDecimal newDecimal(long j2);

    IonDecimal newDecimal(BigDecimal bigDecimal);

    IonDecimal newDecimal(BigInteger bigInteger);

    IonList newEmptyList();

    IonSexp newEmptySexp();

    IonStruct newEmptyStruct();

    IonFloat newFloat(double d2);

    IonFloat newFloat(long j2);

    IonInt newInt(int i2);

    IonInt newInt(long j2);

    IonInt newInt(Number number);

    IonList newList(IonSequence ionSequence) throws ContainedValueException, NullPointerException;

    @Deprecated
    IonList newList(Collection<? extends IonValue> collection) throws ContainedValueException, NullPointerException;

    IonList newList(int[] iArr);

    IonList newList(long[] jArr);

    IonList newList(IonValue... ionValueArr) throws ContainedValueException, NullPointerException;

    IonNull newNull();

    IonValue newNull(IonType ionType);

    IonBlob newNullBlob();

    IonBool newNullBool();

    IonClob newNullClob();

    IonDecimal newNullDecimal();

    IonFloat newNullFloat();

    IonInt newNullInt();

    IonList newNullList();

    IonSexp newNullSexp();

    IonString newNullString();

    IonStruct newNullStruct();

    IonSymbol newNullSymbol();

    IonTimestamp newNullTimestamp();

    IonSexp newSexp(IonSequence ionSequence) throws ContainedValueException, NullPointerException;

    @Deprecated
    IonSexp newSexp(Collection<? extends IonValue> collection) throws ContainedValueException, NullPointerException;

    IonSexp newSexp(int[] iArr);

    IonSexp newSexp(long[] jArr);

    IonSexp newSexp(IonValue... ionValueArr) throws ContainedValueException, NullPointerException;

    IonString newString(String str);

    IonSymbol newSymbol(SymbolToken symbolToken);

    IonSymbol newSymbol(String str);

    IonTimestamp newTimestamp(Timestamp timestamp);
}
