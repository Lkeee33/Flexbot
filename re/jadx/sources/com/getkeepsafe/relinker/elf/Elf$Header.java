package com.getkeepsafe.relinker.elf;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Elf$Header {
    public static final int ELFCLASS32 = 1;
    public static final int ELFCLASS64 = 2;
    public static final int ELFDATA2MSB = 2;
    public boolean bigEndian;
    public int phentsize;
    public int phnum;
    public long phoff;
    public long shoff;

    public abstract Elf$DynamicStructure getDynamicStructure(int i2, long j2) throws IOException;

    public abstract Elf$ProgramHeader getProgramHeader(long j2) throws IOException;

    public abstract Elf$SectionHeader getSectionHeader() throws IOException;
}
