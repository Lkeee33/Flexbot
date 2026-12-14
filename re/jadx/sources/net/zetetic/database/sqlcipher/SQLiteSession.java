package net.zetetic.database.sqlcipher;

import android.database.DatabaseUtils;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import net.zetetic.database.CursorWindow;

/* JADX INFO: loaded from: classes20.dex */
public final class SQLiteSession {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int TRANSACTION_MODE_DEFERRED = 0;
    public static final int TRANSACTION_MODE_EXCLUSIVE = 2;
    public static final int TRANSACTION_MODE_IMMEDIATE = 1;
    public SQLiteConnection mConnection;
    public int mConnectionFlags;
    public final SQLiteConnectionPool mConnectionPool;
    public int mConnectionUseCount;
    public Transaction mTransactionPool;
    public Transaction mTransactionStack;

    public static final class Transaction {
        public boolean mChildFailed;
        public SQLiteTransactionListener mListener;
        public boolean mMarkedSuccessful;
        public int mMode;
        public Transaction mParent;

        private Transaction() {
        }

        public /* synthetic */ Transaction(int i2) {
            this();
        }
    }

    public SQLiteSession(SQLiteConnectionPool sQLiteConnectionPool) {
        if (sQLiteConnectionPool == null) {
            throw new IllegalArgumentException("connectionPool must not be null");
        }
        this.mConnectionPool = sQLiteConnectionPool;
    }

    public final void acquireConnection(String str, int i2, CancellationSignal cancellationSignal) {
        if (this.mConnection == null) {
            this.mConnection = this.mConnectionPool.acquireConnection(str, i2, cancellationSignal);
            this.mConnectionFlags = i2;
        }
        this.mConnectionUseCount++;
    }

    public final void beginTransactionUnchecked(int i2, SQLiteTransactionListener sQLiteTransactionListener, int i3, CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        if (this.mTransactionStack == null) {
            acquireConnection(null, i3, cancellationSignal);
        }
        try {
            if (this.mTransactionStack == null) {
                if (i2 == 1) {
                    this.mConnection.execute("BEGIN IMMEDIATE;", null, cancellationSignal);
                } else if (i2 != 2) {
                    this.mConnection.execute("BEGIN;", null, cancellationSignal);
                } else {
                    this.mConnection.execute("BEGIN EXCLUSIVE;", null, cancellationSignal);
                }
            }
            if (sQLiteTransactionListener != null) {
                try {
                    sQLiteTransactionListener.onBegin();
                } catch (RuntimeException e2) {
                    if (this.mTransactionStack == null) {
                        this.mConnection.execute("ROLLBACK;", null, cancellationSignal);
                    }
                    throw e2;
                }
            }
            Transaction transaction = this.mTransactionPool;
            int i4 = 0;
            if (transaction != null) {
                this.mTransactionPool = transaction.mParent;
                transaction.mParent = null;
                transaction.mMarkedSuccessful = false;
                transaction.mChildFailed = false;
            } else {
                transaction = new Transaction(i4);
            }
            transaction.mMode = i2;
            transaction.mListener = sQLiteTransactionListener;
            transaction.mParent = this.mTransactionStack;
            this.mTransactionStack = transaction;
        } catch (Throwable th) {
            if (this.mTransactionStack == null) {
                releaseConnection();
            }
            throw th;
        }
    }

    public final void endTransactionUnchecked(CancellationSignal cancellationSignal, boolean z2) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        Transaction transaction = this.mTransactionStack;
        boolean z3 = false;
        boolean z4 = (transaction.mMarkedSuccessful || z2) && !transaction.mChildFailed;
        SQLiteTransactionListener sQLiteTransactionListener = transaction.mListener;
        if (sQLiteTransactionListener != null) {
            try {
                if (z4) {
                    sQLiteTransactionListener.onCommit();
                } else {
                    sQLiteTransactionListener.onRollback();
                }
            } catch (RuntimeException e2) {
                e = e2;
            }
        }
        z3 = z4;
        e = null;
        Transaction transaction2 = transaction.mParent;
        this.mTransactionStack = transaction2;
        transaction.mParent = this.mTransactionPool;
        transaction.mListener = null;
        this.mTransactionPool = transaction;
        if (transaction2 == null) {
            try {
                if (z3) {
                    this.mConnection.execute("COMMIT;", null, cancellationSignal);
                } else {
                    this.mConnection.execute("ROLLBACK;", null, cancellationSignal);
                }
                releaseConnection();
            } catch (Throwable th) {
                releaseConnection();
                throw th;
            }
        } else if (!z3) {
            transaction2.mChildFailed = true;
        }
        if (e != null) {
            throw e;
        }
    }

    public final void execute(int i2, String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (executeSpecial(str, i2, null)) {
            return;
        }
        acquireConnection(str, i2, null);
        try {
            this.mConnection.execute(str, objArr, null);
        } finally {
            releaseConnection();
        }
    }

    public final ParcelFileDescriptor executeForBlobFileDescriptor(int i2, String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (executeSpecial(str, i2, null)) {
            return null;
        }
        acquireConnection(str, i2, null);
        try {
            return this.mConnection.executeForBlobFileDescriptor(str, objArr);
        } finally {
            releaseConnection();
        }
    }

    public final int executeForChangedRowCount(int i2, String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (executeSpecial(str, i2, null)) {
            return 0;
        }
        acquireConnection(str, i2, null);
        try {
            return this.mConnection.executeForChangedRowCount(str, objArr);
        } finally {
            releaseConnection();
        }
    }

    public final int executeForCursorWindow(String str, Object[] objArr, CursorWindow cursorWindow, int i2, int i3, boolean z2, int i4, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cursorWindow == null) {
            throw new IllegalArgumentException("window must not be null.");
        }
        if (executeSpecial(str, i4, cancellationSignal)) {
            cursorWindow.clear();
            return 0;
        }
        acquireConnection(str, i4, cancellationSignal);
        try {
            return this.mConnection.executeForCursorWindow(str, objArr, cursorWindow, i2, i3, z2, cancellationSignal);
        } finally {
            releaseConnection();
        }
    }

    public final long executeForLastInsertedRowId(int i2, String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (executeSpecial(str, i2, null)) {
            return 0L;
        }
        acquireConnection(str, i2, null);
        try {
            return this.mConnection.executeForLastInsertedRowId(str, objArr);
        } finally {
            releaseConnection();
        }
    }

    public final long executeForLong(int i2, String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (executeSpecial(str, i2, null)) {
            return 0L;
        }
        acquireConnection(str, i2, null);
        try {
            return this.mConnection.executeForLong(str, objArr);
        } finally {
            releaseConnection();
        }
    }

    public final String executeForString(int i2, String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (executeSpecial(str, i2, null)) {
            return null;
        }
        acquireConnection(str, i2, null);
        try {
            return this.mConnection.executeForString(str, objArr);
        } finally {
            releaseConnection();
        }
    }

    public final void executeRaw(int i2, String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        acquireConnection(str, i2, null);
        try {
            this.mConnection.executeRaw(str, objArr);
        } finally {
            releaseConnection();
        }
    }

    public final boolean executeSpecial(String str, int i2, CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        int sqlStatementType = DatabaseUtils.getSqlStatementType(str);
        if (sqlStatementType == 4) {
            throwIfTransactionMarkedSuccessful();
            beginTransactionUnchecked(2, null, i2, cancellationSignal);
            return true;
        }
        if (sqlStatementType != 5) {
            if (sqlStatementType != 6) {
                return false;
            }
            if (this.mTransactionStack == null) {
                throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
            }
            endTransactionUnchecked(cancellationSignal, false);
            return true;
        }
        if (this.mTransactionStack == null) {
            throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
        }
        throwIfTransactionMarkedSuccessful();
        Transaction transaction = this.mTransactionStack;
        transaction.mMarkedSuccessful = true;
        if (transaction == null) {
            throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
        }
        endTransactionUnchecked(cancellationSignal, false);
        return true;
    }

    public final void releaseConnection() {
        int i2 = this.mConnectionUseCount - 1;
        this.mConnectionUseCount = i2;
        if (i2 == 0) {
            try {
                this.mConnectionPool.releaseConnection(this.mConnection);
            } finally {
                this.mConnection = null;
            }
        }
    }

    public final void throwIfTransactionMarkedSuccessful() {
        Transaction transaction = this.mTransactionStack;
        if (transaction != null && transaction.mMarkedSuccessful) {
            throw new IllegalStateException("Cannot perform this operation because the transaction has already been marked successful.  The only thing you can do now is call endTransaction().");
        }
    }

    public final boolean yieldTransaction(long j2) {
        if (this.mTransactionStack == null) {
            throw new IllegalStateException("Cannot perform this operation because there is no current transaction.");
        }
        throwIfTransactionMarkedSuccessful();
        Transaction transaction = this.mTransactionStack;
        if (transaction != null && transaction.mParent != null) {
            throw new IllegalStateException("Cannot perform this operation because a nested transaction is in progress.");
        }
        if (transaction.mChildFailed) {
            return false;
        }
        if (!this.mConnectionPool.shouldYieldConnection(this.mConnection, this.mConnectionFlags)) {
            return false;
        }
        Transaction transaction2 = this.mTransactionStack;
        int i2 = transaction2.mMode;
        SQLiteTransactionListener sQLiteTransactionListener = transaction2.mListener;
        int i3 = this.mConnectionFlags;
        endTransactionUnchecked(null, true);
        if (j2 > 0) {
            try {
                Thread.sleep(j2);
            } catch (InterruptedException unused) {
            }
        }
        beginTransactionUnchecked(i2, sQLiteTransactionListener, i3, null);
        return true;
    }
}
