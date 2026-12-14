package com.amazon.ion;

import java.io.IOException;

/* JADX INFO: loaded from: classes24.dex */
public interface IonBlob extends IonLob {
    @Override // com.amazon.ion.IonLob, com.amazon.ion.IonValue
    IonBlob clone() throws UnknownSymbolException;

    void printBase64(Appendable appendable) throws NullValueException, IOException;
}
