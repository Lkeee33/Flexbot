package net.zetetic.database.sqlcipher;

import java.io.Closeable;

/* JADX INFO: loaded from: classes20.dex */
public abstract class SQLiteClosable implements Closeable {
    public int mReferenceCount = 1;

    public final void acquireReference() {
        synchronized (this) {
            try {
                int i2 = this.mReferenceCount;
                if (i2 <= 0) {
                    throw new IllegalStateException("attempt to re-open an already-closed object: " + this);
                }
                this.mReferenceCount = i2 + 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        releaseReference();
    }

    public abstract void onAllReferencesReleased();

    public final void releaseReference() {
        boolean z2;
        synchronized (this) {
            z2 = true;
            int i2 = this.mReferenceCount - 1;
            this.mReferenceCount = i2;
            if (i2 != 0) {
                z2 = false;
            }
        }
        if (z2) {
            onAllReferencesReleased();
        }
    }
}
