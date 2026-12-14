package com.amazon.ion;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes24.dex */
public interface SymbolTable {
    public static final int UNKNOWN_SYMBOL_ID = -1;

    SymbolToken find(String str);

    String findKnownSymbol(int i2);

    int findSymbol(String str);

    int getImportedMaxId();

    SymbolTable[] getImportedTables();

    String getIonVersionId();

    int getMaxId();

    String getName();

    SymbolTable getSystemSymbolTable();

    int getVersion();

    SymbolToken intern(String str);

    boolean isLocalTable();

    boolean isReadOnly();

    boolean isSharedTable();

    boolean isSubstitute();

    boolean isSystemTable();

    Iterator<String> iterateDeclaredSymbolNames();

    void makeReadOnly();

    void writeTo(IonWriter ionWriter) throws IOException;
}
