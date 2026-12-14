package com.amazon.ion;

import java.util.Collection;

/* JADX INFO: loaded from: classes24.dex */
public interface IonList extends IonSequence, IonValue, Collection<IonValue> {
    @Override // com.amazon.ion.IonSequence, com.amazon.ion.IonContainer, com.amazon.ion.IonValue
    IonList clone() throws UnknownSymbolException;
}
