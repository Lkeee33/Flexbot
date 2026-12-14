package com.amazon.ion.impl;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes24.dex */
abstract class UnifiedDataPageX {
    protected int _base_offset;
    protected byte[] _bytes;
    protected char[] _characters;
    protected long _file_offset;
    protected int _page_limit;
    protected PageType _page_type;
    protected int _unread_count;

    /* JADX INFO: renamed from: com.amazon.ion.impl.UnifiedDataPageX$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$ion$impl$UnifiedDataPageX$PageType;

        static {
            int[] iArr = new int[PageType.values().length];
            $SwitchMap$com$amazon$ion$impl$UnifiedDataPageX$PageType = iArr;
            try {
                iArr[PageType.CHARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$UnifiedDataPageX$PageType[PageType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final class Bytes extends UnifiedDataPageX {
        public Bytes(int i2) {
            this(new byte[i2], 0, i2);
        }

        public Bytes(byte[] bArr, int i2, int i3) {
            super(null);
            this._page_type = PageType.BYTES;
            this._bytes = bArr;
            this._base_offset = i2;
            this._page_limit = i2 + i3;
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ int getBufferLimit() {
            return super.getBufferLimit();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ int getOriginalStartingOffset() {
            return super.getOriginalStartingOffset();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ int getStartingOffset() {
            return super.getStartingOffset();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ int getUnreadCount() {
            return super.getUnreadCount();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public int getValue(int i2) {
            return this._bytes[i2] & 255;
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ void inc_unread_count() {
            super.inc_unread_count();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public void putValue(int i2, int i3) {
            this._bytes[this._base_offset] = (byte) i3;
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public final int readFrom(int i2, byte[] bArr, int i3, int i4) {
            int i5 = this._page_limit;
            if (i2 >= i5) {
                return -1;
            }
            if (i4 > i5 - i2) {
                i4 = i5 - i2;
            }
            System.arraycopy(this._bytes, i2, bArr, i3, i4);
            return i4;
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public final int readFrom(int i2, char[] cArr, int i3, int i4) {
            throw new UnsupportedOperationException("byte pages can't read characters");
        }
    }

    public static final class Chars extends UnifiedDataPageX {
        public Chars(int i2) {
            this(new char[i2], 0, i2);
        }

        public Chars(char[] cArr, int i2, int i3) {
            super(null);
            this._page_type = PageType.CHARS;
            this._characters = cArr;
            this._base_offset = i2;
            this._page_limit = i2 + i3;
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ int getBufferLimit() {
            return super.getBufferLimit();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ int getOriginalStartingOffset() {
            return super.getOriginalStartingOffset();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ int getStartingOffset() {
            return super.getStartingOffset();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ int getUnreadCount() {
            return super.getUnreadCount();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public int getValue(int i2) {
            if (i2 >= 0 && i2 <= this._page_limit - this._base_offset) {
                return this._characters[i2];
            }
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "offset ", " is not contained in page, limit is ");
            sbM.append(this._page_limit - this._base_offset);
            throw new IllegalArgumentException(sbM.toString());
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public /* bridge */ /* synthetic */ void inc_unread_count() {
            super.inc_unread_count();
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public void putValue(int i2, int i3) {
            this._characters[i2] = (char) i3;
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public final int readFrom(int i2, byte[] bArr, int i3, int i4) {
            throw new UnsupportedOperationException("character pages can't read bytes");
        }

        @Override // com.amazon.ion.impl.UnifiedDataPageX
        public final int readFrom(int i2, char[] cArr, int i3, int i4) {
            int i5 = this._page_limit;
            if (i2 >= i5) {
                return -1;
            }
            if (i4 > i5 - i2) {
                i4 = i5 - i2;
            }
            System.arraycopy(this._characters, i2, cArr, i3, i4);
            return i4;
        }
    }

    public enum PageType {
        BYTES,
        CHARS
    }

    private UnifiedDataPageX() {
    }

    public /* synthetic */ UnifiedDataPageX(AnonymousClass1 anonymousClass1) {
        this();
    }

    private final boolean isBytes() {
        return this._page_type == PageType.BYTES;
    }

    public static final UnifiedDataPageX makePage(PageType pageType, int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException("invalid page size must be > 0");
        }
        int i3 = AnonymousClass1.$SwitchMap$com$amazon$ion$impl$UnifiedDataPageX$PageType[pageType.ordinal()];
        if (i3 == 1) {
            return new Chars(i2);
        }
        if (i3 == 2) {
            return new Bytes(i2);
        }
        throw new IllegalArgumentException("invalid page type, s/b 1 or 2");
    }

    public static final UnifiedDataPageX makePage(byte[] bArr, int i2, int i3) {
        return new Bytes(bArr, i2, i3);
    }

    public static final UnifiedDataPageX makePage(char[] cArr, int i2, int i3) {
        return new Chars(cArr, i2, i3);
    }

    public final boolean containsOffset(long j2) {
        long j3 = this._file_offset;
        return ((long) this._base_offset) + j3 <= j2 && j2 < j3 + ((long) this._page_limit);
    }

    public int getBufferLimit() {
        return this._page_limit;
    }

    public final byte[] getByteBuffer() {
        return this._bytes;
    }

    public final char[] getCharBuffer() {
        return this._characters;
    }

    public final long getFilePosition(int i2) {
        return this._file_offset + ((long) i2);
    }

    public final int getLengthFollowingFilePosition(long j2) {
        return this._page_limit - getOffsetOfFilePosition(j2);
    }

    public final int getOffsetOfFilePosition(long j2) {
        if (containsOffset(j2)) {
            return (int) (j2 - this._file_offset);
        }
        throw new IllegalArgumentException("requested file position [" + Long.toString(j2) + "] is not in this page [" + Long.toString(getStartingFileOffset()) + "-" + Long.toString(getFilePosition(this._page_limit)) + "]");
    }

    public int getOriginalStartingOffset() {
        return this._base_offset;
    }

    public final PageType getPageType() {
        return this._page_type;
    }

    public final long getStartingFileOffset() {
        return this._file_offset + ((long) this._base_offset);
    }

    public int getStartingOffset() {
        return this._base_offset - this._unread_count;
    }

    public int getUnreadCount() {
        return this._unread_count;
    }

    public abstract int getValue(int i2);

    public void inc_unread_count() {
        this._unread_count++;
    }

    public int load(InputStream inputStream, int i2, long j2) throws IOException {
        if (!isBytes()) {
            throw new UnsupportedOperationException("character pages can't load bytes");
        }
        byte[] bArr = this._bytes;
        int i3 = inputStream.read(bArr, i2, bArr.length - i2);
        if (i3 > 0) {
            this._base_offset = i2;
            this._unread_count = 0;
            this._page_limit = i2 + i3;
            setFilePosition(j2, i2);
        }
        return i3;
    }

    public int load(Reader reader, int i2, long j2) throws IOException {
        if (isBytes()) {
            throw new UnsupportedOperationException("byte pages can't load characters");
        }
        char[] cArr = this._characters;
        int i3 = reader.read(cArr, i2, cArr.length - i2);
        if (i3 > 0) {
            this._page_limit = i2 + i3;
            this._base_offset = i2;
            this._unread_count = 0;
            setFilePosition(j2, i2);
        }
        return i3;
    }

    public abstract void putValue(int i2, int i3);

    public abstract int readFrom(int i2, byte[] bArr, int i3, int i4);

    public abstract int readFrom(int i2, char[] cArr, int i3, int i4);

    public final void reset(int i2) {
        this._base_offset = i2;
        this._page_limit = i2;
    }

    public final void setFilePosition(long j2, int i2) {
        if (j2 < 0) {
            throw new IllegalArgumentException();
        }
        this._file_offset = j2 - ((long) i2);
    }
}
