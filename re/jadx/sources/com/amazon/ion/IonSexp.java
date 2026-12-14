package com.amazon.ion;

import java.util.Collection;

/* JADX INFO: loaded from: classes24.dex */
public interface IonSexp extends IonSequence, IonValue, Collection<IonValue> {
    @Override // com.amazon.ion.IonSequence, com.amazon.ion.IonContainer, com.amazon.ion.IonValue
    IonSexp clone() throws UnknownSymbolException;
}
