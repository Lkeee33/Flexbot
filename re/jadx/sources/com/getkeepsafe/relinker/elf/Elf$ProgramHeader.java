package com.getkeepsafe.relinker.elf;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Elf$ProgramHeader {
    public static final int PT_DYNAMIC = 2;
    public static final int PT_LOAD = 1;
    public long memsz;
    public long offset;
    public long type;
    public long vaddr;
}
