package com.getkeepsafe.relinker.elf;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes5.dex */
public final class ElfParser implements Closeable {
    public final FileChannel channel;

    public ElfParser(File file) throws FileNotFoundException {
        if (!file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.channel = new FileInputStream(file).getChannel();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.channel.close();
    }

    public final List<String> parseNeededDependencies() throws IOException {
        Elf$Header elf64Header;
        long j2;
        FileChannel fileChannel = this.channel;
        long j3 = 0;
        fileChannel.position(0L);
        ArrayList arrayList = new ArrayList();
        fileChannel.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        if (readWord(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        read(byteBufferAllocate, 4L, 1);
        short s2 = (short) (byteBufferAllocate.get() & 255);
        read(byteBufferAllocate, 5L, 1);
        int i2 = 0;
        boolean z2 = ((short) (byteBufferAllocate.get() & 255)) == 2;
        if (s2 == 1) {
            elf64Header = new Elf32Header(z2, this);
        } else {
            if (s2 != 2) {
                throw new IllegalStateException("Invalid class type!");
            }
            elf64Header = new Elf64Header(z2, this);
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(8);
        if (elf64Header.bigEndian) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        byteBufferAllocate2.order(byteOrder);
        long j4 = elf64Header.phnum;
        if (j4 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j4 = elf64Header.getSectionHeader().info;
        }
        long j5 = 0;
        while (true) {
            if (j5 >= j4) {
                j2 = j3;
                break;
            }
            Elf$ProgramHeader programHeader = elf64Header.getProgramHeader(j5);
            j2 = j3;
            if (programHeader.type == 2) {
                j3 = programHeader.offset;
                break;
            }
            j5++;
            j3 = j2;
        }
        if (j3 == j2) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j6 = j2;
        while (true) {
            Elf$DynamicStructure dynamicStructure = elf64Header.getDynamicStructure(i2, j3);
            long j7 = j3;
            long j8 = dynamicStructure.tag;
            if (j8 == 1) {
                arrayList2.add(Long.valueOf(dynamicStructure.val));
            } else if (j8 == 5) {
                j6 = dynamicStructure.val;
            }
            i2++;
            if (dynamicStructure.tag == j2) {
                break;
            }
            j3 = j7;
        }
        if (j6 == j2) {
            throw new IllegalStateException("String table offset not found!");
        }
        for (long j9 = j2; j9 < j4; j9++) {
            Elf$ProgramHeader programHeader2 = elf64Header.getProgramHeader(j9);
            if (programHeader2.type == 1) {
                long j10 = programHeader2.vaddr;
                if (j10 <= j6 && j6 <= j10 + programHeader2.memsz) {
                    long j11 = (j6 - j10) + programHeader2.offset;
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Long) it.next()).longValue() + j11;
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            long j12 = jLongValue + 1;
                            read(byteBufferAllocate2, jLongValue, 1);
                            short s3 = (short) (byteBufferAllocate2.get() & 255);
                            if (s3 != 0) {
                                sb.append((char) s3);
                                jLongValue = j12;
                            }
                        }
                        arrayList.add(sb.toString());
                    }
                    return arrayList;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public final void read(ByteBuffer byteBuffer, long j2, int i2) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i2);
        long j3 = 0;
        while (j3 < i2) {
            int i3 = this.channel.read(byteBuffer, j2 + j3);
            if (i3 == -1) {
                throw new EOFException();
            }
            j3 += (long) i3;
        }
        byteBuffer.position(0);
    }

    public final int readHalf(ByteBuffer byteBuffer, long j2) throws IOException {
        read(byteBuffer, j2, 2);
        return byteBuffer.getShort() & 65535;
    }

    public final long readWord(ByteBuffer byteBuffer, long j2) throws IOException {
        read(byteBuffer, j2, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }
}
