package com.getkeepsafe.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public final class Elf64Header extends Elf$Header {
    public final ElfParser parser;

    public Elf64Header(boolean z2, ElfParser elfParser) throws IOException {
        this.bigEndian = z2;
        this.parser = elfParser;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z2 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        elfParser.readHalf(byteBufferAllocate, 16L);
        elfParser.read(byteBufferAllocate, 32L, 8);
        this.phoff = byteBufferAllocate.getLong();
        elfParser.read(byteBufferAllocate, 40L, 8);
        this.shoff = byteBufferAllocate.getLong();
        this.phentsize = elfParser.readHalf(byteBufferAllocate, 54L);
        this.phnum = elfParser.readHalf(byteBufferAllocate, 56L);
        elfParser.readHalf(byteBufferAllocate, 58L);
        elfParser.readHalf(byteBufferAllocate, 60L);
        elfParser.readHalf(byteBufferAllocate, 62L);
    }

    @Override // com.getkeepsafe.relinker.elf.Elf$Header
    public final Elf$DynamicStructure getDynamicStructure(int i2, long j2) throws IOException {
        Dynamic64Structure dynamic64Structure = new Dynamic64Structure();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(this.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j3 = j2 + ((long) (i2 * 16));
        ElfParser elfParser = this.parser;
        elfParser.read(byteBufferAllocate, j3, 8);
        dynamic64Structure.tag = byteBufferAllocate.getLong();
        elfParser.read(byteBufferAllocate, j3 + 8, 8);
        dynamic64Structure.val = byteBufferAllocate.getLong();
        return dynamic64Structure;
    }

    @Override // com.getkeepsafe.relinker.elf.Elf$Header
    public final Elf$ProgramHeader getProgramHeader(long j2) throws IOException {
        Program64Header program64Header = new Program64Header();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(this.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j3 = (j2 * ((long) this.phentsize)) + this.phoff;
        ElfParser elfParser = this.parser;
        program64Header.type = elfParser.readWord(byteBufferAllocate, j3);
        elfParser.read(byteBufferAllocate, 8 + j3, 8);
        program64Header.offset = byteBufferAllocate.getLong();
        elfParser.read(byteBufferAllocate, 16 + j3, 8);
        program64Header.vaddr = byteBufferAllocate.getLong();
        elfParser.read(byteBufferAllocate, j3 + 40, 8);
        program64Header.memsz = byteBufferAllocate.getLong();
        return program64Header;
    }

    @Override // com.getkeepsafe.relinker.elf.Elf$Header
    public final Elf$SectionHeader getSectionHeader() throws IOException {
        Section64Header section64Header = new Section64Header();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(this.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        section64Header.info = this.parser.readWord(byteBufferAllocate, this.shoff + ((long) 0) + 44);
        return section64Header;
    }
}
