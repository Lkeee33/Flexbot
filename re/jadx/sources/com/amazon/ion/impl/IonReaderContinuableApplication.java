package com.amazon.ion.impl;

import com.amazon.ion.SymbolTable;
import com.amazon.ion.SymbolToken;
import java.util.Iterator;

/* JADX INFO: loaded from: classes24.dex */
interface IonReaderContinuableApplication extends IonReaderContinuableCore {
    String getFieldName();

    SymbolToken getFieldNameSymbol();

    SymbolTable getSymbolTable();

    SymbolToken[] getTypeAnnotationSymbols();

    String[] getTypeAnnotations();

    Iterator<String> iterateTypeAnnotations();

    SymbolToken symbolValue();
}
