package com.amazon.ion.impl;

import java.io.IOException;
import java.io.PushbackReader;
import java.io.Reader;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes24.dex */
final class IonCharacterReader extends PushbackReader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int BUFFER_PADDING = 1;
    public static final int DEFAULT_BUFFER_SIZE = 12;
    private int m_column;
    private LinkedList<Integer> m_columns;
    private long m_consumed;
    private int m_line;
    private int m_size;

    public IonCharacterReader(Reader reader) {
        this(reader, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IonCharacterReader(Reader reader, int i2) {
        int i3 = i2 + 1;
        super(reader, i3);
        this.m_consumed = 0L;
        this.m_line = 1;
        this.m_column = 0;
        this.m_columns = new LinkedList<>();
        this.m_size = i3;
    }

    private final int popColumn() throws IOException {
        if (this.m_columns.isEmpty()) {
            throw new IOException("Cannot unread past buffer");
        }
        return this.m_columns.removeLast().intValue();
    }

    private final void pushColumn(int i2) {
        if (this.m_columns.size() == this.m_size) {
            this.m_columns.removeFirst();
        }
        this.m_columns.addLast(Integer.valueOf(i2));
    }

    private void unreadImpl(int i2, boolean z2) throws IOException {
        if (i2 != -1) {
            if (z2) {
                if (i2 == 10) {
                    this.m_line--;
                    this.m_column = popColumn();
                } else {
                    this.m_column--;
                }
                this.m_consumed--;
            }
            super.unread(i2);
        }
    }

    public final int getColumn() {
        return this.m_column;
    }

    public final long getConsumedAmount() {
        return this.m_consumed;
    }

    public final int getLineNumber() {
        return this.m_line;
    }

    @Override // java.io.PushbackReader, java.io.FilterReader, java.io.Reader
    public int read() throws IOException {
        int i2 = super.read();
        if (i2 != -1) {
            if (i2 == 10) {
                this.m_line++;
                pushColumn(this.m_column);
                this.m_column = 0;
            } else if (i2 == 13) {
                int i3 = super.read();
                if (i3 != 10) {
                    unreadImpl(i3, false);
                }
                this.m_line++;
                pushColumn(this.m_column);
                this.m_column = 0;
                i2 = 10;
            } else {
                this.m_column++;
            }
            this.m_consumed++;
        }
        return i2;
    }

    @Override // java.io.PushbackReader, java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i2, int i3) throws IOException {
        int i4;
        int i5 = i3 + i2;
        int i6 = 0;
        while (i2 < i5 && (i4 = read()) != -1) {
            cArr[i2] = (char) i4;
            i6++;
            i2++;
        }
        if (i6 == 0) {
            return -1;
        }
        return i6;
    }

    @Override // java.io.PushbackReader, java.io.FilterReader, java.io.Reader
    public long skip(long j2) throws IOException {
        long j3 = j2;
        while (j3 > 0 && read() != -1) {
            j3--;
        }
        return j2 - j3;
    }

    @Override // java.io.PushbackReader
    public void unread(int i2) throws IOException {
        if (i2 == 13) {
            throw new IOException("Cannot unread a carriage return");
        }
        unreadImpl(i2, true);
    }

    @Override // java.io.PushbackReader
    public void unread(char[] cArr) throws IOException {
        unread(cArr, 0, cArr.length);
    }

    @Override // java.io.PushbackReader
    public void unread(char[] cArr, int i2, int i3) throws IOException {
        for (int i4 = (i3 + i2) - 1; i4 >= i2; i4--) {
            unread(cArr[i4]);
        }
    }
}
