package com.google.inject.internal.asm;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$Attribute, reason: invalid class name */
/* JADX INFO: compiled from: Attribute.java */
/* JADX INFO: loaded from: classes15.dex */
public final class C$Attribute {
    public C$Attribute nextAttribute;
    public final String type;

    public C$Attribute(String str) {
        this.type = str;
    }

    public static int computeAttributesSize(C$SymbolTable c$SymbolTable, int i2, int i3) {
        if ((i2 & 4096) == 0 && i3 == 0 && (131072 & i2) == 0) {
            return 0;
        }
        throw null;
    }

    public static void putAttributes(C$SymbolTable c$SymbolTable, int i2, int i3, C$ByteVector c$ByteVector) {
        if ((i2 & 4096) != 0 || i3 != 0 || (131072 & i2) != 0) {
            throw null;
        }
    }
}
