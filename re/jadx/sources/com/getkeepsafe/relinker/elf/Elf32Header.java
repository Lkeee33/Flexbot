package com.getkeepsafe.relinker.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public final class Elf32Header extends Elf$Header {
    public final ElfParser parser;

    public Elf32Header(boolean z2, ElfParser elfParser) throws IOException {
        this.bigEndian = z2;
        this.parser = elfParser;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z2 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        elfParser.readHalf(byteBufferAllocate, 16L);
        this.phoff = elfParser.readWord(byteBufferAllocate, 28L);
        this.shoff = elfParser.readWord(byteBufferAllocate, 32L);
        this.phentsize = elfParser.readHalf(byteBufferAllocate, 42L);
        this.phnum = elfParser.readHalf(byteBufferAllocate, 44L);
        elfParser.readHalf(byteBufferAllocate, 46L);
        elfParser.readHalf(byteBufferAllocate, 48L);
        elfParser.readHalf(byteBufferAllocate, 50L);
    }

    @Override // com.getkeepsafe.relinker.elf.Elf$Header
    public final Elf$DynamicStructure getDynamicStructure(int i2, long j2) throws IOException {
        Dynamic32Structure dynamic32Structure = new Dynamic32Structure();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(this.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j3 = j2 + ((long) (i2 * 8));
        ElfParser elfParser = this.parser;
        dynamic32Structure.tag = elfParser.readWord(byteBufferAllocate, j3);
        dynamic32Structure.val = elfParser.readWord(byteBufferAllocate, j3 + 4);
        return dynamic32Structure;
    }

    @Override // com.getkeepsafe.relinker.elf.Elf$Header
    public final Elf$ProgramHeader getProgramHeader(long j2) throws IOException {
        Program32Header program32Header = new Program32Header();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(this.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j3 = (j2 * ((long) this.phentsize)) + this.phoff;
        ElfParser elfParser = this.parser;
        program32Header.type = elfParser.readWord(byteBufferAllocate, j3);
        program32Header.offset = elfParser.readWord(byteBufferAllocate, 4 + j3);
        program32Header.vaddr = elfParser.readWord(byteBufferAllocate, 8 + j3);
        program32Header.memsz = elfParser.readWord(byteBufferAllocate, j3 + 20);
        return program32Header;
    }

    @Override // com.getkeepsafe.relinker.elf.Elf$Header
    public final Elf$SectionHeader getSectionHeader() throws IOException {
        Section32Header section32Header = new Section32Header();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(this.bigEndian ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        section32Header.info = this.parser.readWord(byteBufferAllocate, this.shoff + ((long) 0) + 28);
        return section32Header;
    }
}
