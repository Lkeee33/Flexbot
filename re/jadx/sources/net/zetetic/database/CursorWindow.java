package net.zetetic.database;

import net.zetetic.database.sqlcipher.SQLiteClosable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes20.dex */
public class CursorWindow extends SQLiteClosable {
    public static final int DEFAULT_CURSOR_WINDOW_SIZE = 16384;
    public static int PREFERRED_CURSOR_WINDOW_SIZE = 16384;
    private static final int WINDOW_SIZE_KB = 16;
    public final String mName;
    public int mStartPos;
    public long mWindowPtr;

    public CursorWindow(String str) {
        this(str, 16384);
    }

    public CursorWindow(String str, int i2) {
        this.mStartPos = 0;
        str = (str == null || str.length() == 0) ? "<unnamed>" : str;
        this.mName = str;
        long jNativeCreate = nativeCreate(str, i2);
        this.mWindowPtr = jNativeCreate;
        if (jNativeCreate != 0) {
            return;
        }
        throw new CursorWindowAllocationException("Cursor window allocation of " + (i2 / 1024) + " kb failed. ");
    }

    private static native boolean nativeAllocRow(long j2);

    private static native void nativeClear(long j2);

    private static native long nativeCreate(String str, int i2);

    private static native void nativeDispose(long j2);

    private static native void nativeFreeLastRow(long j2);

    private static native byte[] nativeGetBlob(long j2, int i2, int i3);

    private static native double nativeGetDouble(long j2, int i2, int i3);

    private static native long nativeGetLong(long j2, int i2, int i3);

    private static native String nativeGetName(long j2);

    private static native int nativeGetNumRows(long j2);

    private static native String nativeGetString(long j2, int i2, int i3);

    private static native int nativeGetType(long j2, int i2, int i3);

    private static native boolean nativePutBlob(long j2, byte[] bArr, int i2, int i3);

    private static native boolean nativePutDouble(long j2, double d2, int i2, int i3);

    private static native boolean nativePutLong(long j2, long j3, int i2, int i3);

    private static native boolean nativePutNull(long j2, int i2, int i3);

    private static native boolean nativePutString(long j2, String str, int i2, int i3);

    private static native boolean nativeSetNumColumns(long j2, int i2);

    public final boolean allocRow() {
        return nativeAllocRow(this.mWindowPtr);
    }

    public final void clear() {
        this.mStartPos = 0;
        nativeClear(this.mWindowPtr);
    }

    public final void finalize() throws Throwable {
        try {
            long j2 = this.mWindowPtr;
            if (j2 != 0) {
                nativeDispose(j2);
                this.mWindowPtr = 0L;
            }
        } finally {
            super.finalize();
        }
    }

    public final void freeLastRow() {
        nativeFreeLastRow(this.mWindowPtr);
    }

    public final byte[] getBlob(int i2, int i3) {
        return nativeGetBlob(this.mWindowPtr, i2 - this.mStartPos, i3);
    }

    public final double getDouble(int i2, int i3) {
        return nativeGetDouble(this.mWindowPtr, i2 - this.mStartPos, i3);
    }

    public final long getLong(int i2, int i3) {
        return nativeGetLong(this.mWindowPtr, i2 - this.mStartPos, i3);
    }

    public final int getNumRows() {
        return nativeGetNumRows(this.mWindowPtr);
    }

    public final String getString(int i2, int i3) {
        return nativeGetString(this.mWindowPtr, i2 - this.mStartPos, i3);
    }

    public final int getType(int i2, int i3) {
        return nativeGetType(this.mWindowPtr, i2 - this.mStartPos, i3);
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    public final void onAllReferencesReleased() {
        long j2 = this.mWindowPtr;
        if (j2 != 0) {
            nativeDispose(j2);
            this.mWindowPtr = 0L;
        }
    }

    public final boolean putBlob(int i2, int i3, byte[] bArr) {
        return nativePutBlob(this.mWindowPtr, bArr, i2 - this.mStartPos, i3);
    }

    public final boolean putDouble(double d2, int i2, int i3) {
        return nativePutDouble(this.mWindowPtr, d2, i2 - this.mStartPos, i3);
    }

    public final boolean putLong(int i2, int i3, long j2) {
        return nativePutLong(this.mWindowPtr, j2, i2 - this.mStartPos, i3);
    }

    public final boolean putNull(int i2, int i3) {
        return nativePutNull(this.mWindowPtr, i2 - this.mStartPos, i3);
    }

    public final boolean putString(int i2, int i3, String str) {
        return nativePutString(this.mWindowPtr, str, i2 - this.mStartPos, i3);
    }

    public final void setNumColumns(int i2) {
        nativeSetNumColumns(this.mWindowPtr, i2);
    }

    public final String toString() {
        return this.mName + " {" + Long.toHexString(this.mWindowPtr) + VectorFormat.DEFAULT_SUFFIX;
    }
}
