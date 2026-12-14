package com.google.inject.internal.asm;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$Label, reason: invalid class name */
/* JADX INFO: compiled from: Label.java */
/* JADX INFO: loaded from: classes15.dex */
public class C$Label {
    static final C$Label EMPTY_LIST = new C$Label();
    static final int FLAG_DEBUG_ONLY = 1;
    static final int FLAG_JUMP_TARGET = 2;
    static final int FLAG_REACHABLE = 8;
    static final int FLAG_RESOLVED = 4;
    static final int FLAG_SUBROUTINE_CALLER = 16;
    static final int FLAG_SUBROUTINE_END = 64;
    static final int FLAG_SUBROUTINE_START = 32;
    static final int FORWARD_REFERENCES_CAPACITY_INCREMENT = 6;
    static final int FORWARD_REFERENCE_HANDLE_MASK = 268435455;
    static final int FORWARD_REFERENCE_TYPE_MASK = -268435456;
    static final int FORWARD_REFERENCE_TYPE_SHORT = 268435456;
    static final int FORWARD_REFERENCE_TYPE_WIDE = 536870912;
    static final int LINE_NUMBERS_CAPACITY_INCREMENT = 4;
    public short flags;
    public short lineNumber;
    public int[] otherLineNumbers;

    public final String toString() {
        return "L" + System.identityHashCode(this);
    }
}
