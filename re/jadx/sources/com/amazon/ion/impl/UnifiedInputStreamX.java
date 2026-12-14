package com.amazon.ion.impl;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes24.dex */
abstract class UnifiedInputStreamX implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static int DEFAULT_PAGE_SIZE = 32768;
    public static final int EOF = -1;
    static final int UNREAD_LIMIT = 10;
    private static final boolean _debug = false;
    UnifiedInputBufferX _buffer;
    byte[] _bytes;
    char[] _chars;
    boolean _eof;
    boolean _is_byte_data;
    boolean _is_stream;
    int _limit;
    int _max_char_value;
    int _pos;
    Reader _reader;
    UnifiedSavePointManagerX _save_points;
    InputStream _stream;

    public static class FromByteArray extends UnifiedInputStreamX {
        public FromByteArray(byte[] bArr, int i2, int i3) {
            this._is_byte_data = true;
            this._is_stream = false;
            UnifiedInputBufferX unifiedInputBufferXMakePageBuffer = UnifiedInputBufferX.makePageBuffer(bArr, i2, i3);
            this._buffer = unifiedInputBufferXMakePageBuffer;
            make_page_current(unifiedInputBufferXMakePageBuffer.getCurrentPage(), 0, i2, i3 + i2);
            init();
        }
    }

    public static class FromByteStream extends UnifiedInputStreamX {
        public FromByteStream(InputStream inputStream) throws IOException {
            this._is_byte_data = true;
            this._is_stream = true;
            this._stream = inputStream;
            this._buffer = UnifiedInputBufferX.makePageBuffer(UnifiedInputBufferX.BufferType.BYTES, UnifiedInputStreamX.DEFAULT_PAGE_SIZE);
            init();
            this._limit = refill();
        }

        @Override // com.amazon.ion.impl.UnifiedInputStreamX, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this._stream.close();
        }
    }

    public static class FromCharArray extends UnifiedInputStreamX {
        public FromCharArray(CharSequence charSequence, int i2, int i3) {
            this._is_byte_data = false;
            this._is_stream = false;
            UnifiedInputBufferX unifiedInputBufferXMakePageBuffer = UnifiedInputBufferX.makePageBuffer(charSequence, i2, i3);
            this._buffer = unifiedInputBufferXMakePageBuffer;
            make_page_current(unifiedInputBufferXMakePageBuffer.getCurrentPage(), 0, i2, i3 + i2);
            init();
        }

        public FromCharArray(char[] cArr, int i2, int i3) {
            this._is_byte_data = false;
            this._is_stream = false;
            UnifiedInputBufferX unifiedInputBufferXMakePageBuffer = UnifiedInputBufferX.makePageBuffer(cArr, i2, i3);
            this._buffer = unifiedInputBufferXMakePageBuffer;
            make_page_current(unifiedInputBufferXMakePageBuffer.getCurrentPage(), 0, i2, i3 + i2);
            init();
        }
    }

    public static class FromCharStream extends UnifiedInputStreamX {
        public FromCharStream(Reader reader) throws IOException {
            this._is_byte_data = false;
            this._is_stream = true;
            this._reader = reader;
            this._buffer = UnifiedInputBufferX.makePageBuffer(UnifiedInputBufferX.BufferType.CHARS, UnifiedInputStreamX.DEFAULT_PAGE_SIZE);
            init();
            this._limit = refill();
        }

        @Override // com.amazon.ion.impl.UnifiedInputStreamX, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this._reader.close();
        }
    }

    private final boolean can_fill_new_page() {
        return this._is_stream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void init() {
        this._eof = false;
        this._max_char_value = this._buffer.maxValue();
        this._save_points = new UnifiedSavePointManagerX(this);
    }

    private final boolean is_byte_data() {
        return this._is_byte_data;
    }

    public static UnifiedInputStreamX makeStream(InputStream inputStream) throws IOException {
        return new FromByteStream(inputStream);
    }

    public static UnifiedInputStreamX makeStream(Reader reader) throws IOException {
        return new FromCharStream(reader);
    }

    public static UnifiedInputStreamX makeStream(CharSequence charSequence) {
        return new FromCharArray(charSequence, 0, charSequence.length());
    }

    public static UnifiedInputStreamX makeStream(CharSequence charSequence, int i2, int i3) {
        return new FromCharArray(charSequence, i2, i3);
    }

    public static UnifiedInputStreamX makeStream(byte[] bArr) {
        return new FromByteArray(bArr, 0, bArr.length);
    }

    public static UnifiedInputStreamX makeStream(byte[] bArr, int i2, int i3) {
        return new FromByteArray(bArr, i2, i3);
    }

    public static UnifiedInputStreamX makeStream(char[] cArr) {
        return new FromCharArray(cArr, 0, cArr.length);
    }

    public static UnifiedInputStreamX makeStream(char[] cArr, int i2, int i3) {
        return new FromCharArray(cArr, i2, i3);
    }

    private final boolean refill_helper() throws IOException {
        int iRefill = refill();
        this._limit = iRefill;
        if (this._pos < iRefill) {
            return false;
        }
        this._eof = true;
        return true;
    }

    private int refill_is_eof() {
        this._eof = true;
        this._limit = -1;
        return -1;
    }

    private void set_current_page(int i2, UnifiedDataPageX unifiedDataPageX, int i3) {
        if (unifiedDataPageX != (i2 < this._buffer.getPageCount() ? this._buffer.getPage(i2) : null)) {
            this._buffer.setPage(i2, unifiedDataPageX, true);
        }
        make_page_current(unifiedDataPageX, i2, i3, unifiedDataPageX.getBufferLimit());
    }

    private final void verify_matched_unread(int i2) {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this._eof = true;
        this._buffer.clear();
    }

    public final byte[] getByteArray() {
        return this._bytes;
    }

    public final char[] getCharArray() {
        return this._chars;
    }

    public final InputStream getInputStream() {
        return this._stream;
    }

    public long getPosition() {
        UnifiedDataPageX currentPage = this._buffer.getCurrentPage();
        if (currentPage != null) {
            return currentPage.getFilePosition(this._pos);
        }
        return 0L;
    }

    public final Reader getReader() {
        return this._reader;
    }

    public final boolean isEOF() {
        return this._eof;
    }

    public final int load(UnifiedDataPageX unifiedDataPageX, int i2, long j2) throws IOException {
        if (can_fill_new_page()) {
            return is_byte_data() ? unifiedDataPageX.load(this._stream, i2, j2) : unifiedDataPageX.load(this._reader, i2, j2);
        }
        return 0;
    }

    public final void make_page_current(UnifiedDataPageX unifiedDataPageX, int i2, int i3, int i4) {
        this._limit = i4;
        this._pos = i3;
        this._eof = false;
        if (is_byte_data()) {
            this._bytes = unifiedDataPageX.getByteBuffer();
        } else {
            this._chars = unifiedDataPageX.getCharBuffer();
        }
        this._buffer.setCurrentPage(i2, unifiedDataPageX);
        if (i3 > i4) {
            refill_is_eof();
        }
    }

    public final int read() throws IOException {
        int i2 = this._pos;
        if (i2 >= this._limit) {
            return read_helper();
        }
        if (this._is_byte_data) {
            byte[] bArr = this._bytes;
            this._pos = i2 + 1;
            return bArr[i2] & 255;
        }
        char[] cArr = this._chars;
        this._pos = i2 + 1;
        return cArr[i2];
    }

    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        if (!is_byte_data()) {
            throw new IOException("byte read is not support over character sources");
        }
        int i4 = i3;
        while (i4 > 0 && !isEOF()) {
            int i5 = this._limit;
            int i6 = this._pos;
            int i7 = i5 - i6;
            if (i7 > i4) {
                i7 = i4;
            }
            System.arraycopy(this._bytes, i6, bArr, i2, i7);
            int i8 = this._pos + i7;
            this._pos = i8;
            i2 += i7;
            i4 -= i7;
            if (i4 == 0 || i8 < this._limit || refill_helper()) {
                break;
            }
        }
        return i3 - i4;
    }

    public final int read_helper() throws IOException {
        if (this._eof || refill_helper()) {
            return -1;
        }
        if (is_byte_data()) {
            byte[] bArr = this._bytes;
            int i2 = this._pos;
            this._pos = i2 + 1;
            return bArr[i2] & 255;
        }
        char[] cArr = this._chars;
        int i3 = this._pos;
        this._pos = i3 + 1;
        return cArr[i3];
    }

    public int refill() throws IOException {
        int i2;
        int endIdx;
        UnifiedDataPageX currentPage = this._buffer.getCurrentPage();
        UnifiedSavePointManagerX.SavePoint savePointSavePointActiveTop = this._save_points.savePointActiveTop();
        if (!can_fill_new_page()) {
            return refill_is_eof();
        }
        if (savePointSavePointActiveTop != null && savePointSavePointActiveTop.getEndIdx() == this._buffer.getCurrentPageIdx()) {
            return refill_is_eof();
        }
        long j2 = 0;
        if (currentPage == null) {
            i2 = 0;
        } else {
            long filePosition = currentPage.getFilePosition(this._pos);
            i2 = filePosition == 0 ? 0 : 10;
            j2 = filePosition;
        }
        int nextFilledPageIdx = this._buffer.getNextFilledPageIdx();
        if (nextFilledPageIdx < 0) {
            UnifiedDataPageX currentPage2 = this._buffer.getCurrentPage();
            boolean z2 = currentPage2 == null;
            int currentPageIdx = this._buffer.getCurrentPageIdx();
            if (this._save_points.isSavePointOpen()) {
                currentPageIdx++;
                z2 = true;
            }
            if (z2) {
                currentPage2 = this._buffer.getEmptyPageIdx();
            }
            if (load(currentPage2, i2, j2) < 1) {
                return refill_is_eof();
            }
            set_current_page(currentPageIdx, currentPage2, i2);
        } else {
            if (savePointSavePointActiveTop != null && (endIdx = savePointSavePointActiveTop.getEndIdx()) != -1 && endIdx < nextFilledPageIdx) {
                return refill_is_eof();
            }
            UnifiedDataPageX page = this._buffer.getPage(nextFilledPageIdx);
            set_current_page(nextFilledPageIdx, page, page.getStartingOffset());
            if (savePointSavePointActiveTop != null && savePointSavePointActiveTop.getEndIdx() == nextFilledPageIdx) {
                this._limit = savePointSavePointActiveTop.getEndPos();
            }
        }
        return this._limit;
    }

    public final UnifiedSavePointManagerX.SavePoint savePointAllocate() {
        return this._save_points.savePointAllocate();
    }

    public final void save_point_reset_to_prev(UnifiedSavePointManagerX.SavePoint savePoint) {
        int prevIdx = savePoint.getPrevIdx();
        make_page_current(this._buffer.getPage(prevIdx), prevIdx, savePoint.getPrevPos(), savePoint.getPrevLimit());
    }

    public final void skip(int i2) throws IOException {
        int i3;
        int i4 = this._limit;
        int i5 = this._pos;
        if (i4 - i5 < i2) {
            i3 = i2;
            while (i3 > 0) {
                int i6 = this._limit;
                int i7 = this._pos;
                int i8 = i6 - i7;
                if (i8 > i3) {
                    i8 = i3;
                }
                this._pos = i7 + i8;
                i3 -= i8;
                if (i3 > 0 && refill_helper()) {
                    break;
                }
            }
        } else {
            this._pos = i5 + i2;
            i3 = 0;
        }
        if (i3 <= 0) {
            return;
        }
        StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "unexpected EOF encountered during skip of ", " at position ");
        sbM.append(getPosition());
        throw new IOException(sbM.toString());
    }

    public final void unread(int i2) {
        if (i2 == -1) {
            return;
        }
        if (i2 < 0 || i2 > this._max_char_value) {
            throw new IllegalArgumentException();
        }
        if (this._eof) {
            this._eof = false;
            if (this._limit == -1) {
                this._limit = this._pos;
            }
        }
        int i3 = this._pos - 1;
        this._pos = i3;
        if (i3 < 0) {
            this._buffer.putCharAt(getPosition(), i2);
            return;
        }
        UnifiedDataPageX currentPage = this._buffer.getCurrentPage();
        if (this._pos >= currentPage.getStartingOffset()) {
            verify_matched_unread(i2);
            return;
        }
        currentPage.inc_unread_count();
        if (is_byte_data()) {
            this._bytes[this._pos] = (byte) i2;
        } else {
            this._chars[this._pos] = (char) i2;
        }
    }

    public final boolean unread_optional_cr() {
        if (this._pos > this._buffer.getCurrentPage().getStartingOffset()) {
            if ((is_byte_data() ? this._bytes[this._pos - 1] & 255 : this._chars[this._pos - 1]) == 13) {
                this._pos--;
            }
        }
        return false;
    }
}
