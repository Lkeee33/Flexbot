package okio;

import java.io.RandomAccessFile;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JvmFileHandle.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class JvmFileHandle extends FileHandle {
    public final RandomAccessFile randomAccessFile;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmFileHandle(boolean z2, RandomAccessFile randomAccessFile) {
        super(z2);
        Intrinsics.checkNotNullParameter(randomAccessFile, "randomAccessFile");
        this.randomAccessFile = randomAccessFile;
    }

    @Override // okio.FileHandle
    public final synchronized void protectedClose() {
        this.randomAccessFile.close();
    }

    @Override // okio.FileHandle
    public final synchronized void protectedFlush() {
        this.randomAccessFile.getFD().sync();
    }

    @Override // okio.FileHandle
    public final synchronized int protectedRead(int i2, int i3, long j2, byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.randomAccessFile.seek(j2);
        int i4 = 0;
        while (i4 < i3) {
            int i5 = this.randomAccessFile.read(array, i2, i3 - i4);
            if (i5 == -1) {
                if (i4 != 0) {
                    break;
                }
                return -1;
            }
            i4 += i5;
        }
        return i4;
    }

    @Override // okio.FileHandle
    public final synchronized long protectedSize() {
        return this.randomAccessFile.length();
    }

    @Override // okio.FileHandle
    public final synchronized void protectedWrite(int i2, int i3, long j2, byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.randomAccessFile.seek(j2);
        this.randomAccessFile.write(array, i2, i3);
    }
}
