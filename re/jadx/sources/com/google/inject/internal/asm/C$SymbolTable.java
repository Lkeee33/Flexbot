package com.google.inject.internal.asm;

import a.a$$ExternalSyntheticOutline0;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$SymbolTable, reason: invalid class name */
/* JADX INFO: compiled from: SymbolTable.java */
/* JADX INFO: loaded from: classes15.dex */
public final class C$SymbolTable {
    private static int hash(int i2, int i3) {
        return (i2 + i3) & Integer.MAX_VALUE;
    }

    private static int hash(int i2, long j2) {
        return (i2 + ((int) j2) + ((int) (j2 >>> 32))) & Integer.MAX_VALUE;
    }

    private static int hash(int i2, String str) {
        return Integer.MAX_VALUE & (str.hashCode() + i2);
    }

    private static int hash(int i2, String str, int i3) {
        return Integer.MAX_VALUE & (str.hashCode() + i2 + i3);
    }

    private static int hash(int i2, String str, String str2) {
        return Integer.MAX_VALUE & ((str2.hashCode() * str.hashCode()) + i2);
    }

    private static int hash(int i2, String str, String str2, int i3) {
        return a$$ExternalSyntheticOutline0.m$1(i3, 1, str2.hashCode() * str.hashCode(), i2) & Integer.MAX_VALUE;
    }

    private static int hash(int i2, String str, String str2, String str3) {
        return Integer.MAX_VALUE & ((str3.hashCode() * str2.hashCode() * str.hashCode()) + i2);
    }

    private static int hash(int i2, String str, String str2, String str3, int i3) {
        return Integer.MAX_VALUE & ((str3.hashCode() * str2.hashCode() * str.hashCode() * i3) + i2);
    }
}
