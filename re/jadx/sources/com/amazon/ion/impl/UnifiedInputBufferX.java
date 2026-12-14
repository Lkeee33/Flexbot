package com.amazon.ion.impl;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes24.dex */
abstract class UnifiedInputBufferX {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected int _buffer_count;
    protected int _buffer_current;
    protected UnifiedDataPageX[] _buffers;
    protected int _locks;
    protected int _page_size;

    /* JADX INFO: renamed from: com.amazon.ion.impl.UnifiedInputBufferX$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$ion$impl$UnifiedInputBufferX$BufferType;

        static {
            int[] iArr = new int[BufferType.values().length];
            $SwitchMap$com$amazon$ion$impl$UnifiedInputBufferX$BufferType = iArr;
            try {
                iArr[BufferType.CHARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$UnifiedInputBufferX$BufferType[BufferType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum BufferType {
        BYTES,
        CHARS
    }

    public static class Bytes extends UnifiedInputBufferX {
        public Bytes(int i2) {
            super(i2, null);
        }

        public Bytes(byte[] bArr, int i2, int i3) {
            super(i3, null);
            this._buffers[0] = new UnifiedDataPageX.Bytes(bArr, i2, i3);
            this._buffer_current = 0;
            this._buffer_count = 1;
        }

        @Override // com.amazon.ion.impl.UnifiedInputBufferX
        public final BufferType getType() {
            return BufferType.BYTES;
        }

        @Override // com.amazon.ion.impl.UnifiedInputBufferX
        public final UnifiedDataPageX make_page(int i2) {
            return new UnifiedDataPageX.Bytes(i2);
        }

        @Override // com.amazon.ion.impl.UnifiedInputBufferX
        public final int maxValue() {
            return 255;
        }
    }

    public static class Chars extends UnifiedInputBufferX {
        public Chars(int i2) {
            super(i2, null);
        }

        public Chars(CharSequence charSequence, int i2, int i3) {
            this(UnifiedInputBufferX.chars_make_char_array(charSequence, i2, i3), 0, i3);
        }

        public Chars(char[] cArr, int i2, int i3) {
            super(i2 + i3, null);
            this._buffers[0] = new UnifiedDataPageX.Chars(cArr, i2, i3);
            this._buffer_current = 0;
            this._buffer_count = 1;
        }

        @Override // com.amazon.ion.impl.UnifiedInputBufferX
        public final BufferType getType() {
            return BufferType.CHARS;
        }

        @Override // com.amazon.ion.impl.UnifiedInputBufferX
        public final UnifiedDataPageX make_page(int i2) {
            return new UnifiedDataPageX.Chars(i2);
        }

        @Override // com.amazon.ion.impl.UnifiedInputBufferX
        public final int maxValue() {
            return 65535;
        }
    }

    private UnifiedInputBufferX(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("page size must be > 0");
        }
        if (i2 > 2147483639) {
            throw new IllegalArgumentException("page size must be < 2147483639");
        }
        this._page_size = i2;
        this._buffers = new UnifiedDataPageX[10];
    }

    public /* synthetic */ UnifiedInputBufferX(int i2, AnonymousClass1 anonymousClass1) {
        this(i2);
    }

    public static final char[] chars_make_char_array(CharSequence charSequence, int i2, int i3) {
        char[] cArr = new char[i3];
        while (i2 < i3) {
            cArr[i2] = charSequence.charAt(i2);
            i2++;
        }
        return cArr;
    }

    public static UnifiedInputBufferX makePageBuffer(BufferType bufferType, int i2) {
        int i3 = AnonymousClass1.$SwitchMap$com$amazon$ion$impl$UnifiedInputBufferX$BufferType[bufferType.ordinal()];
        if (i3 == 1) {
            return new Chars(i2);
        }
        if (i3 == 2) {
            return new Bytes(i2);
        }
        throw new IllegalArgumentException("invalid buffer type");
    }

    public static UnifiedInputBufferX makePageBuffer(CharSequence charSequence, int i2, int i3) {
        return makePageBuffer(chars_make_char_array(charSequence, i2, i3), 0, i3);
    }

    public static UnifiedInputBufferX makePageBuffer(byte[] bArr, int i2, int i3) {
        return new Bytes(bArr, i2, i3);
    }

    public static UnifiedInputBufferX makePageBuffer(char[] cArr, int i2, int i3) {
        return new Chars(cArr, i2, i3);
    }

    private final void release_pages_to(int i2) {
        int i3;
        int i4 = 0;
        UnifiedDataPageX unifiedDataPageX = this._buffers[0];
        int i5 = i2;
        while (true) {
            i3 = this._buffer_count;
            if (i5 >= i3) {
                break;
            }
            UnifiedDataPageX[] unifiedDataPageXArr = this._buffers;
            unifiedDataPageXArr[i4] = unifiedDataPageXArr[i5];
            i4++;
            i5++;
        }
        int length = i3 + 1;
        UnifiedDataPageX[] unifiedDataPageXArr2 = this._buffers;
        if (length >= unifiedDataPageXArr2.length) {
            length = unifiedDataPageXArr2.length;
        }
        while (i4 < length) {
            this._buffers[i4] = null;
            i4++;
        }
        this._buffer_current -= i2;
        int i6 = this._buffer_count - i2;
        this._buffer_count = i6;
        this._buffers[i6] = unifiedDataPageX;
    }

    public final void clear() {
        UnifiedDataPageX[] unifiedDataPageXArr;
        UnifiedDataPageX currentPage = getCurrentPage();
        int i2 = 0;
        while (true) {
            unifiedDataPageXArr = this._buffers;
            if (i2 >= unifiedDataPageXArr.length) {
                break;
            }
            unifiedDataPageXArr[i2] = null;
            i2++;
        }
        if (currentPage != null) {
            unifiedDataPageXArr[0] = currentPage;
            currentPage.reset(0);
        }
        this._buffer_count = 0;
        this._buffer_current = 0;
    }

    public final boolean decLock() {
        int i2 = this._locks - 1;
        this._locks = i2;
        return i2 == 0;
    }

    public final UnifiedDataPageX getCurrentPage() {
        return this._buffers[this._buffer_current];
    }

    public final int getCurrentPageIdx() {
        return this._buffer_current;
    }

    public final UnifiedDataPageX getEmptyPageIdx() {
        int i2 = this._buffer_count;
        UnifiedDataPageX[] unifiedDataPageXArr = this._buffers;
        UnifiedDataPageX unifiedDataPageX = i2 < unifiedDataPageXArr.length ? unifiedDataPageXArr[i2] : null;
        return unifiedDataPageX == null ? make_page(this._page_size) : unifiedDataPageX;
    }

    public final int getNextFilledPageIdx() {
        int i2 = this._buffer_current + 1;
        if (i2 >= this._buffer_count || this._buffers[i2] == null) {
            return -1;
        }
        this._buffer_current = i2;
        return i2;
    }

    public final UnifiedDataPageX getPage(int i2) {
        if (i2 < 0 || i2 >= this._buffer_count) {
            throw new IndexOutOfBoundsException();
        }
        return this._buffers[i2];
    }

    public final int getPageCount() {
        return this._buffer_count;
    }

    public abstract BufferType getType();

    public final void incLock() {
        this._locks++;
    }

    public abstract UnifiedDataPageX make_page(int i2);

    public abstract int maxValue();

    public final void putCharAt(long j2, int i2) {
        UnifiedDataPageX unifiedDataPageX;
        if (i2 < 0 || i2 > maxValue()) {
            throw new IllegalArgumentException(ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, maxValue(), Recorder$$ExternalSyntheticLambda17.m(i2, "value (", ")is out of range (0 to ")));
        }
        int i3 = this._buffer_current;
        while (true) {
            if (i3 < 0) {
                unifiedDataPageX = null;
                break;
            } else {
                if (this._buffers[i3].containsOffset(j2)) {
                    unifiedDataPageX = this._buffers[i3];
                    break;
                }
                i3--;
            }
        }
        if (unifiedDataPageX == null) {
            throw new IllegalArgumentException();
        }
        unifiedDataPageX.putValue((int) (j2 - unifiedDataPageX.getStartingFileOffset()), i2);
    }

    public final void resetToCurrentPage() {
        int currentPageIdx = getCurrentPageIdx();
        if (currentPageIdx > 0) {
            release_pages_to(currentPageIdx);
        }
    }

    public final UnifiedDataPageX setCurrentPage(int i2, UnifiedDataPageX unifiedDataPageX) {
        setPage(i2, unifiedDataPageX, true);
        if (i2 != this._buffer_current) {
            this._buffer_current = i2;
            if (i2 >= this._buffer_count) {
                this._buffer_count = i2 + 1;
            }
        }
        return this._buffers[i2];
    }

    public final void setPage(int i2, UnifiedDataPageX unifiedDataPageX, boolean z2) {
        int i3;
        UnifiedDataPageX[] unifiedDataPageXArr = this._buffers;
        int length = unifiedDataPageXArr.length;
        if (i2 >= length) {
            UnifiedDataPageX[] unifiedDataPageXArr2 = new UnifiedDataPageX[length * 2];
            System.arraycopy(unifiedDataPageXArr, 0, unifiedDataPageXArr2, 0, length);
            this._buffers = unifiedDataPageXArr2;
        }
        UnifiedDataPageX[] unifiedDataPageXArr3 = this._buffers;
        UnifiedDataPageX unifiedDataPageX2 = unifiedDataPageXArr3[i2];
        unifiedDataPageXArr3[i2] = unifiedDataPageX;
        if (i2 >= this._buffer_count) {
            this._buffer_count = i2 + 1;
        }
        if (!z2 || unifiedDataPageX2 == null || unifiedDataPageX2 == unifiedDataPageX || (i3 = i2 + 1) >= unifiedDataPageXArr3.length) {
            return;
        }
        unifiedDataPageXArr3[i3] = unifiedDataPageX2;
    }
}
