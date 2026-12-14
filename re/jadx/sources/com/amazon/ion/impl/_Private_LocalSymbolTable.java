package com.amazon.ion.impl;

import com.amazon.ion.SymbolTable;

/* JADX INFO: loaded from: classes24.dex */
interface _Private_LocalSymbolTable extends SymbolTable {
    SymbolTable[] getImportedTablesNoCopy();

    _Private_LocalSymbolTable makeCopy();
}
