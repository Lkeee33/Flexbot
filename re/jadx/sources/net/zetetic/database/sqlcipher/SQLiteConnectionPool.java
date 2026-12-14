package net.zetetic.database.sqlcipher;

import android.os.CancellationSignal;
import android.os.OperationCanceledException;
import android.os.SystemClock;
import android.util.Printer;
import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;
import kotlin.text.StringsKt__StringsKt$$ExternalSyntheticOutline1;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: classes20.dex */
public final class SQLiteConnectionPool implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CONNECTION_FLAG_INTERACTIVE = 4;
    public static final int CONNECTION_FLAG_PRIMARY_CONNECTION_AFFINITY = 2;
    public static final int CONNECTION_FLAG_READ_ONLY = 1;
    private static final long CONNECTION_POOL_BUSY_MILLIS = 30000;
    private static final String TAG = "SQLiteConnectionPool";
    public SQLiteConnection mAvailablePrimaryConnection;
    public final SQLiteDatabaseConfiguration mConfiguration;
    public ConnectionWaiter mConnectionWaiterPool;
    public ConnectionWaiter mConnectionWaiterQueue;
    public boolean mIsOpen;
    public int mMaxConnectionPoolSize;
    public int mNextConnectionId;
    public final CloseGuard mCloseGuard = CloseGuard.get();
    public final Object mLock = new Object();
    public final AtomicBoolean mConnectionLeaked = new AtomicBoolean();
    public final ArrayList<SQLiteConnection> mAvailableNonPrimaryConnections = new ArrayList<>();
    public final WeakHashMap<SQLiteConnection, AcquiredConnectionStatus> mAcquiredConnections = new WeakHashMap<>();

    public enum AcquiredConnectionStatus {
        NORMAL,
        RECONFIGURE,
        DISCARD
    }

    public static final class ConnectionWaiter {
        public SQLiteConnection mAssignedConnection;
        public int mConnectionFlags;
        public RuntimeException mException;
        public ConnectionWaiter mNext;
        public int mNonce;
        public int mPriority;
        public String mSql;
        public long mStartTime;
        public Thread mThread;
        public boolean mWantPrimaryConnection;

        private ConnectionWaiter() {
        }

        public /* synthetic */ ConnectionWaiter(int i2) {
            this();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mcancelConnectionWaiterLocked, reason: not valid java name */
    public static void m23037$$Nest$mcancelConnectionWaiterLocked(SQLiteConnectionPool sQLiteConnectionPool, ConnectionWaiter connectionWaiter) {
        sQLiteConnectionPool.getClass();
        if (connectionWaiter.mAssignedConnection == null && connectionWaiter.mException == null) {
            ConnectionWaiter connectionWaiter2 = null;
            for (ConnectionWaiter connectionWaiter3 = sQLiteConnectionPool.mConnectionWaiterQueue; connectionWaiter3 != connectionWaiter; connectionWaiter3 = connectionWaiter3.mNext) {
                connectionWaiter2 = connectionWaiter3;
            }
            if (connectionWaiter2 != null) {
                connectionWaiter2.mNext = connectionWaiter.mNext;
            } else {
                sQLiteConnectionPool.mConnectionWaiterQueue = connectionWaiter.mNext;
            }
            connectionWaiter.mException = new OperationCanceledException();
            LockSupport.unpark(connectionWaiter.mThread);
            sQLiteConnectionPool.wakeConnectionWaitersLocked();
        }
    }

    public SQLiteConnectionPool(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.mConfiguration = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        setMaxConnectionPoolSizeLocked();
    }

    public static void closeConnectionAndLogExceptionsLocked(SQLiteConnection sQLiteConnection) {
        try {
            sQLiteConnection.dispose(false);
        } catch (RuntimeException e2) {
            Logger.e(TAG, "Failed to close connection, its fate is now in the hands of the merciful GC: " + sQLiteConnection, e2);
        }
    }

    private static int getPriority(int i2) {
        return (i2 & 4) != 0 ? 1 : 0;
    }

    public static SQLiteConnectionPool open(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        SQLiteConnectionPool sQLiteConnectionPool = new SQLiteConnectionPool(sQLiteDatabaseConfiguration);
        int i2 = sQLiteConnectionPool.mNextConnectionId;
        sQLiteConnectionPool.mNextConnectionId = i2 + 1;
        sQLiteConnectionPool.mAvailablePrimaryConnection = SQLiteConnection.open(sQLiteConnectionPool, sQLiteConnectionPool.mConfiguration, i2, true);
        sQLiteConnectionPool.mIsOpen = true;
        sQLiteConnectionPool.mCloseGuard.open();
        return sQLiteConnectionPool;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00f6  */
    public final SQLiteConnection acquireConnection(String str, int i2, CancellationSignal cancellationSignal) {
        SQLiteConnection sQLiteConnection;
        RuntimeException runtimeException;
        SQLiteConnection sQLiteConnectionTryAcquireNonPrimaryConnectionLocked;
        SQLiteConnection sQLiteConnectionTryAcquirePrimaryConnectionLocked;
        int i3 = 0;
        boolean z2 = (i2 & 2) != 0;
        synchronized (this.mLock) {
            try {
                throwIfClosedLocked();
                if (cancellationSignal != null) {
                    cancellationSignal.throwIfCanceled();
                }
                if (((this.mAvailablePrimaryConnection != null && this.mAvailableNonPrimaryConnections.isEmpty()) || z2) && (sQLiteConnectionTryAcquirePrimaryConnectionLocked = tryAcquirePrimaryConnectionLocked(i2)) != null) {
                    return sQLiteConnectionTryAcquirePrimaryConnectionLocked;
                }
                if (!z2 && (sQLiteConnectionTryAcquireNonPrimaryConnectionLocked = tryAcquireNonPrimaryConnectionLocked(i2, str)) != null) {
                    return sQLiteConnectionTryAcquireNonPrimaryConnectionLocked;
                }
                int priority = getPriority(i2);
                long jUptimeMillis = SystemClock.uptimeMillis();
                Thread threadCurrentThread = Thread.currentThread();
                final ConnectionWaiter connectionWaiter = this.mConnectionWaiterPool;
                if (connectionWaiter != null) {
                    this.mConnectionWaiterPool = connectionWaiter.mNext;
                    connectionWaiter.mNext = null;
                } else {
                    connectionWaiter = new ConnectionWaiter(i3);
                }
                connectionWaiter.mThread = threadCurrentThread;
                connectionWaiter.mStartTime = jUptimeMillis;
                connectionWaiter.mPriority = priority;
                connectionWaiter.mWantPrimaryConnection = z2;
                connectionWaiter.mSql = str;
                connectionWaiter.mConnectionFlags = i2;
                ConnectionWaiter connectionWaiter2 = null;
                for (ConnectionWaiter connectionWaiter3 = this.mConnectionWaiterQueue; connectionWaiter3 != null; connectionWaiter3 = connectionWaiter3.mNext) {
                    if (priority > connectionWaiter3.mPriority) {
                        connectionWaiter.mNext = connectionWaiter3;
                        break;
                    }
                    connectionWaiter2 = connectionWaiter3;
                }
                if (connectionWaiter2 != null) {
                    connectionWaiter2.mNext = connectionWaiter;
                } else {
                    this.mConnectionWaiterQueue = connectionWaiter;
                }
                final int i4 = connectionWaiter.mNonce;
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: net.zetetic.database.sqlcipher.SQLiteConnectionPool.1
                        @Override // android.os.CancellationSignal.OnCancelListener
                        public final void onCancel() {
                            synchronized (SQLiteConnectionPool.this.mLock) {
                                try {
                                    ConnectionWaiter connectionWaiter4 = connectionWaiter;
                                    if (connectionWaiter4.mNonce == i4) {
                                        SQLiteConnectionPool.m23037$$Nest$mcancelConnectionWaiterLocked(SQLiteConnectionPool.this, connectionWaiter4);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    });
                }
                try {
                    long j2 = connectionWaiter.mStartTime + 30000;
                    long j3 = 30000;
                    while (true) {
                        if (this.mConnectionLeaked.compareAndSet(true, false)) {
                            synchronized (this.mLock) {
                                wakeConnectionWaitersLocked();
                            }
                        }
                        LockSupport.parkNanos(this, j3 * 1000000);
                        Thread.interrupted();
                        synchronized (this.mLock) {
                            try {
                                throwIfClosedLocked();
                                sQLiteConnection = connectionWaiter.mAssignedConnection;
                                runtimeException = connectionWaiter.mException;
                                if (sQLiteConnection != null || runtimeException != null) {
                                    break;
                                    break;
                                }
                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                if (jUptimeMillis2 < j2) {
                                    j3 = jUptimeMillis2 - j2;
                                } else {
                                    logConnectionPoolBusyLocked(i2, jUptimeMillis2 - connectionWaiter.mStartTime);
                                    j2 = jUptimeMillis2 + 30000;
                                    j3 = 30000;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (cancellationSignal != null) {
                            cancellationSignal.setOnCancelListener(null);
                        }
                        return sQLiteConnection;
                    }
                    connectionWaiter.mNext = this.mConnectionWaiterPool;
                    connectionWaiter.mThread = null;
                    connectionWaiter.mSql = null;
                    connectionWaiter.mAssignedConnection = null;
                    connectionWaiter.mException = null;
                    connectionWaiter.mNonce++;
                    this.mConnectionWaiterPool = connectionWaiter;
                    if (sQLiteConnection == null) {
                        throw runtimeException;
                    }
                    if (cancellationSignal != null) {
                        cancellationSignal.setOnCancelListener(null);
                    }
                    return sQLiteConnection;
                } catch (Throwable th2) {
                    if (cancellationSignal != null) {
                        cancellationSignal.setOnCancelListener(null);
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        dispose(false);
    }

    public final void closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked() {
        ArrayList<SQLiteConnection> arrayList = this.mAvailableNonPrimaryConnections;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            closeConnectionAndLogExceptionsLocked(arrayList.get(i2));
        }
        arrayList.clear();
    }

    public final void collectDbStats(ArrayList<SQLiteDebug.DbStats> arrayList) {
        synchronized (this.mLock) {
            try {
                SQLiteConnection sQLiteConnection = this.mAvailablePrimaryConnection;
                if (sQLiteConnection != null) {
                    sQLiteConnection.collectDbStats(arrayList);
                }
                Iterator<SQLiteConnection> it = this.mAvailableNonPrimaryConnections.iterator();
                while (it.hasNext()) {
                    it.next().collectDbStats(arrayList);
                }
                Iterator<SQLiteConnection> it2 = this.mAcquiredConnections.keySet().iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().getMainDbStatsUnsafe(0, 0L, 0L));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void dispose(boolean z2) {
        CloseGuard closeGuard = this.mCloseGuard;
        if (closeGuard != null) {
            if (z2) {
                closeGuard.warnIfOpen();
            }
            this.mCloseGuard.allocationSite = null;
        }
        if (z2) {
            return;
        }
        synchronized (this.mLock) {
            try {
                throwIfClosedLocked();
                this.mIsOpen = false;
                closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
                SQLiteConnection sQLiteConnection = this.mAvailablePrimaryConnection;
                if (sQLiteConnection != null) {
                    closeConnectionAndLogExceptionsLocked(sQLiteConnection);
                    this.mAvailablePrimaryConnection = null;
                }
                int size = this.mAcquiredConnections.size();
                if (size != 0) {
                    Logger.i(TAG, "The connection pool for " + this.mConfiguration.label + " has been closed but there are still " + size + " connections in use.  They will be closed as they are released back to the pool.");
                }
                wakeConnectionWaitersLocked();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void dump(Printer printer, boolean z2) {
        synchronized (this.mLock) {
            try {
                printer.println("Connection pool for " + this.mConfiguration.path + ":");
                StringBuilder sb = new StringBuilder("  Open: ");
                sb.append(this.mIsOpen);
                printer.println(sb.toString());
                printer.println("  Max connections: " + this.mMaxConnectionPoolSize);
                printer.println("  Available primary connection:");
                SQLiteConnection sQLiteConnection = this.mAvailablePrimaryConnection;
                if (sQLiteConnection != null) {
                    sQLiteConnection.dumpUnsafe(printer, z2);
                } else {
                    printer.println("<none>");
                }
                printer.println("  Available non-primary connections:");
                int i2 = 0;
                if (this.mAvailableNonPrimaryConnections.isEmpty()) {
                    printer.println("<none>");
                } else {
                    int size = this.mAvailableNonPrimaryConnections.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        this.mAvailableNonPrimaryConnections.get(i3).dumpUnsafe(printer, z2);
                    }
                }
                printer.println("  Acquired connections:");
                if (this.mAcquiredConnections.isEmpty()) {
                    printer.println("<none>");
                } else {
                    for (Map.Entry<SQLiteConnection, AcquiredConnectionStatus> entry : this.mAcquiredConnections.entrySet()) {
                        entry.getKey().dumpUnsafe(printer, z2);
                        printer.println("  Status: " + entry.getValue());
                    }
                }
                printer.println("  Connection waiters:");
                if (this.mConnectionWaiterQueue != null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    ConnectionWaiter connectionWaiter = this.mConnectionWaiterQueue;
                    while (connectionWaiter != null) {
                        printer.println(i2 + ": waited for " + ((jUptimeMillis - connectionWaiter.mStartTime) * 0.001f) + " ms - thread=" + connectionWaiter.mThread + ", priority=" + connectionWaiter.mPriority + ", sql='" + connectionWaiter.mSql + "'");
                        connectionWaiter = connectionWaiter.mNext;
                        i2++;
                    }
                } else {
                    printer.println("<none>");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void finalize() throws Throwable {
        try {
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    public final void finishAcquireConnectionLocked(SQLiteConnection sQLiteConnection, int i2) {
        try {
            sQLiteConnection.mOnlyAllowReadOnlyOperations = (i2 & 1) != 0;
            this.mAcquiredConnections.put(sQLiteConnection, AcquiredConnectionStatus.NORMAL);
        } catch (RuntimeException e2) {
            Logger.e(TAG, "Failed to prepare acquired connection for session, closing it: " + sQLiteConnection + ", connectionFlags=" + i2);
            closeConnectionAndLogExceptionsLocked(sQLiteConnection);
            throw e2;
        }
    }

    public final void logConnectionPoolBusyLocked(int i2, long j2) {
        int i3;
        String string;
        Thread threadCurrentThread = Thread.currentThread();
        StringBuilder sb = new StringBuilder("The connection pool for database '");
        sb.append(this.mConfiguration.label);
        sb.append("' has been unable to grant a connection to thread ");
        sb.append(threadCurrentThread.getId());
        sb.append(" (");
        sb.append(threadCurrentThread.getName());
        sb.append(") with flags 0x");
        sb.append(Integer.toHexString(i2));
        sb.append(" for ");
        sb.append(j2 * 0.001f);
        sb.append(" seconds.\n");
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        if (this.mAcquiredConnections.isEmpty()) {
            i3 = 0;
        } else {
            Iterator<SQLiteConnection> it = this.mAcquiredConnections.keySet().iterator();
            int i5 = 0;
            i3 = 0;
            while (it.hasNext()) {
                SQLiteConnection.OperationLog operationLog = it.next().mRecentOperations;
                synchronized (operationLog.mOperations) {
                    try {
                        SQLiteConnection.Operation operation = operationLog.mOperations[operationLog.mIndex];
                        if (operation == null || operation.mFinished) {
                            string = null;
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            operation.describe(sb2, false);
                            string = sb2.toString();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (string != null) {
                    arrayList.add(string);
                    i5++;
                } else {
                    i3++;
                }
            }
            i4 = i5;
        }
        int size = this.mAvailableNonPrimaryConnections.size();
        if (this.mAvailablePrimaryConnection != null) {
            size++;
        }
        ProduceFrameSignal$$ExternalSyntheticOutline0.m(i4, i3, "Connections: ", " active, ", sb);
        sb.append(" idle, ");
        sb.append(size);
        sb.append(" available.\n");
        if (!arrayList.isEmpty()) {
            sb.append("\nRequests in progress:\n");
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                StringsKt__StringsKt$$ExternalSyntheticOutline1.m(sb, "  ", (String) it2.next(), "\n");
            }
        }
        Logger.w(TAG, sb.toString());
    }

    public final void markAcquiredConnectionsLocked(AcquiredConnectionStatus acquiredConnectionStatus) {
        WeakHashMap<SQLiteConnection, AcquiredConnectionStatus> weakHashMap = this.mAcquiredConnections;
        if (weakHashMap.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(weakHashMap.size());
        for (Map.Entry<SQLiteConnection, AcquiredConnectionStatus> entry : weakHashMap.entrySet()) {
            AcquiredConnectionStatus value = entry.getValue();
            if (acquiredConnectionStatus != value && value != AcquiredConnectionStatus.DISCARD) {
                arrayList.add(entry.getKey());
            }
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            weakHashMap.put((SQLiteConnection) arrayList.get(i2), acquiredConnectionStatus);
        }
    }

    public final void reconfigure(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        if (sQLiteDatabaseConfiguration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        synchronized (this.mLock) {
            try {
                throwIfClosedLocked();
                boolean z2 = ((sQLiteDatabaseConfiguration.openFlags ^ this.mConfiguration.openFlags) & 536870912) != 0;
                if (z2) {
                    if (!this.mAcquiredConnections.isEmpty()) {
                        throw new IllegalStateException("Write Ahead Logging (WAL) mode cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                    }
                    closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
                }
                if (sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled != this.mConfiguration.foreignKeyConstraintsEnabled && !this.mAcquiredConnections.isEmpty()) {
                    throw new IllegalStateException("Foreign Key Constraints cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                }
                if (!Arrays.equals(sQLiteDatabaseConfiguration.password, this.mConfiguration.password)) {
                    this.mAvailablePrimaryConnection.changePassword(sQLiteDatabaseConfiguration.password);
                    this.mConfiguration.updateParametersFrom(sQLiteDatabaseConfiguration);
                    closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
                    reconfigureAllConnectionsLocked();
                }
                SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.mConfiguration;
                if (sQLiteDatabaseConfiguration2.openFlags != sQLiteDatabaseConfiguration.openFlags) {
                    if (z2) {
                        closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
                        SQLiteConnection sQLiteConnection = this.mAvailablePrimaryConnection;
                        if (sQLiteConnection != null) {
                            closeConnectionAndLogExceptionsLocked(sQLiteConnection);
                            this.mAvailablePrimaryConnection = null;
                        }
                    }
                    int i2 = this.mNextConnectionId;
                    this.mNextConnectionId = i2 + 1;
                    SQLiteConnection sQLiteConnectionOpen = SQLiteConnection.open(this, sQLiteDatabaseConfiguration, i2, true);
                    closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
                    SQLiteConnection sQLiteConnection2 = this.mAvailablePrimaryConnection;
                    if (sQLiteConnection2 != null) {
                        closeConnectionAndLogExceptionsLocked(sQLiteConnection2);
                        this.mAvailablePrimaryConnection = null;
                    }
                    markAcquiredConnectionsLocked(AcquiredConnectionStatus.DISCARD);
                    this.mAvailablePrimaryConnection = sQLiteConnectionOpen;
                    this.mConfiguration.updateParametersFrom(sQLiteDatabaseConfiguration);
                    setMaxConnectionPoolSizeLocked();
                } else {
                    sQLiteDatabaseConfiguration2.updateParametersFrom(sQLiteDatabaseConfiguration);
                    setMaxConnectionPoolSizeLocked();
                    ArrayList<SQLiteConnection> arrayList = this.mAvailableNonPrimaryConnections;
                    int size = arrayList.size();
                    while (true) {
                        int i3 = size - 1;
                        if (size <= this.mMaxConnectionPoolSize - 1) {
                            break;
                        }
                        closeConnectionAndLogExceptionsLocked(arrayList.remove(i3));
                        size = i3;
                    }
                    reconfigureAllConnectionsLocked();
                }
                wakeConnectionWaitersLocked();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void reconfigureAllConnectionsLocked() {
        SQLiteConnection sQLiteConnection = this.mAvailablePrimaryConnection;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        if (sQLiteConnection != null) {
            try {
                sQLiteConnection.reconfigure(sQLiteDatabaseConfiguration);
            } catch (RuntimeException e2) {
                Logger.e(TAG, "Failed to reconfigure available primary connection, closing it: " + this.mAvailablePrimaryConnection, e2);
                closeConnectionAndLogExceptionsLocked(this.mAvailablePrimaryConnection);
                this.mAvailablePrimaryConnection = null;
            }
        }
        ArrayList<SQLiteConnection> arrayList = this.mAvailableNonPrimaryConnections;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            SQLiteConnection sQLiteConnection2 = arrayList.get(i2);
            try {
                sQLiteConnection2.reconfigure(sQLiteDatabaseConfiguration);
            } catch (RuntimeException e3) {
                Logger.e(TAG, "Failed to reconfigure available non-primary connection, closing it: " + sQLiteConnection2, e3);
                closeConnectionAndLogExceptionsLocked(sQLiteConnection2);
                arrayList.remove(i2);
                size--;
                i2--;
            }
            i2++;
        }
        markAcquiredConnectionsLocked(AcquiredConnectionStatus.RECONFIGURE);
    }

    public final boolean recycleConnectionLocked(SQLiteConnection sQLiteConnection, AcquiredConnectionStatus acquiredConnectionStatus) {
        if (acquiredConnectionStatus == AcquiredConnectionStatus.RECONFIGURE) {
            try {
                sQLiteConnection.reconfigure(this.mConfiguration);
            } catch (RuntimeException e2) {
                Logger.e(TAG, "Failed to reconfigure released connection, closing it: " + sQLiteConnection, e2);
                acquiredConnectionStatus = AcquiredConnectionStatus.DISCARD;
            }
        }
        if (acquiredConnectionStatus != AcquiredConnectionStatus.DISCARD) {
            return true;
        }
        closeConnectionAndLogExceptionsLocked(sQLiteConnection);
        return false;
    }

    public final void releaseConnection(SQLiteConnection sQLiteConnection) {
        synchronized (this.mLock) {
            try {
                AcquiredConnectionStatus acquiredConnectionStatusRemove = this.mAcquiredConnections.remove(sQLiteConnection);
                if (acquiredConnectionStatusRemove == null) {
                    throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
                }
                if (!this.mIsOpen) {
                    closeConnectionAndLogExceptionsLocked(sQLiteConnection);
                } else if (sQLiteConnection.mIsPrimaryConnection) {
                    if (recycleConnectionLocked(sQLiteConnection, acquiredConnectionStatusRemove)) {
                        this.mAvailablePrimaryConnection = sQLiteConnection;
                    }
                    wakeConnectionWaitersLocked();
                } else if (this.mAvailableNonPrimaryConnections.size() >= this.mMaxConnectionPoolSize - 1) {
                    closeConnectionAndLogExceptionsLocked(sQLiteConnection);
                } else {
                    if (recycleConnectionLocked(sQLiteConnection, acquiredConnectionStatusRemove)) {
                        this.mAvailableNonPrimaryConnections.add(sQLiteConnection);
                    }
                    wakeConnectionWaitersLocked();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setMaxConnectionPoolSizeLocked() {
        if ((this.mConfiguration.openFlags & 536870912) != 0) {
            this.mMaxConnectionPoolSize = SQLiteGlobal.getWALConnectionPoolSize();
        } else {
            this.mMaxConnectionPoolSize = 1;
        }
    }

    public final boolean shouldYieldConnection(SQLiteConnection sQLiteConnection, int i2) {
        synchronized (this.mLock) {
            try {
                if (!this.mAcquiredConnections.containsKey(sQLiteConnection)) {
                    throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
                }
                boolean z2 = false;
                if (!this.mIsOpen) {
                    return false;
                }
                boolean z3 = sQLiteConnection.mIsPrimaryConnection;
                ConnectionWaiter connectionWaiter = this.mConnectionWaiterQueue;
                if (connectionWaiter != null) {
                    int priority = getPriority(i2);
                    while (priority <= connectionWaiter.mPriority) {
                        if (z3 || !connectionWaiter.mWantPrimaryConnection) {
                            z2 = true;
                            break;
                        }
                        connectionWaiter = connectionWaiter.mNext;
                        if (connectionWaiter == null) {
                            break;
                        }
                    }
                }
                return z2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void throwIfClosedLocked() {
        if (!this.mIsOpen) {
            throw new IllegalStateException("Cannot perform this operation because the connection pool has been closed.");
        }
    }

    public final String toString() {
        return "SQLiteConnectionPool: " + this.mConfiguration.path;
    }

    public final SQLiteConnection tryAcquireNonPrimaryConnectionLocked(int i2, String str) {
        ArrayList<SQLiteConnection> arrayList = this.mAvailableNonPrimaryConnections;
        int size = arrayList.size();
        if (size > 1 && str != null) {
            for (int i3 = 0; i3 < size; i3++) {
                SQLiteConnection sQLiteConnection = arrayList.get(i3);
                if (sQLiteConnection.mPreparedStatementCache.get(str) != null) {
                    arrayList.remove(i3);
                    finishAcquireConnectionLocked(sQLiteConnection, i2);
                    return sQLiteConnection;
                }
            }
        }
        if (size > 0) {
            SQLiteConnection sQLiteConnectionRemove = arrayList.remove(size - 1);
            finishAcquireConnectionLocked(sQLiteConnectionRemove, i2);
            return sQLiteConnectionRemove;
        }
        int size2 = this.mAcquiredConnections.size();
        if (this.mAvailablePrimaryConnection != null) {
            size2++;
        }
        if (size2 >= this.mMaxConnectionPoolSize) {
            return null;
        }
        int i4 = this.mNextConnectionId;
        this.mNextConnectionId = i4 + 1;
        SQLiteConnection sQLiteConnectionOpen = SQLiteConnection.open(this, this.mConfiguration, i4, false);
        finishAcquireConnectionLocked(sQLiteConnectionOpen, i2);
        return sQLiteConnectionOpen;
    }

    public final SQLiteConnection tryAcquirePrimaryConnectionLocked(int i2) {
        SQLiteConnection sQLiteConnection = this.mAvailablePrimaryConnection;
        if (sQLiteConnection != null) {
            this.mAvailablePrimaryConnection = null;
            finishAcquireConnectionLocked(sQLiteConnection, i2);
            return sQLiteConnection;
        }
        Iterator<SQLiteConnection> it = this.mAcquiredConnections.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().mIsPrimaryConnection) {
                return null;
            }
        }
        int i3 = this.mNextConnectionId;
        this.mNextConnectionId = i3 + 1;
        SQLiteConnection sQLiteConnectionOpen = SQLiteConnection.open(this, this.mConfiguration, i3, true);
        finishAcquireConnectionLocked(sQLiteConnectionOpen, i2);
        return sQLiteConnectionOpen;
    }

    public final void wakeConnectionWaitersLocked() {
        SQLiteConnection sQLiteConnectionTryAcquirePrimaryConnectionLocked;
        ConnectionWaiter connectionWaiter = this.mConnectionWaiterQueue;
        ConnectionWaiter connectionWaiter2 = null;
        boolean z2 = false;
        boolean z3 = false;
        while (connectionWaiter != null) {
            boolean z4 = true;
            if (this.mIsOpen) {
                try {
                    if (connectionWaiter.mWantPrimaryConnection || z2) {
                        sQLiteConnectionTryAcquirePrimaryConnectionLocked = null;
                    } else {
                        sQLiteConnectionTryAcquirePrimaryConnectionLocked = tryAcquireNonPrimaryConnectionLocked(connectionWaiter.mConnectionFlags, connectionWaiter.mSql);
                        if (sQLiteConnectionTryAcquirePrimaryConnectionLocked == null) {
                            z2 = true;
                        }
                    }
                    if (sQLiteConnectionTryAcquirePrimaryConnectionLocked == null && !z3 && (sQLiteConnectionTryAcquirePrimaryConnectionLocked = tryAcquirePrimaryConnectionLocked(connectionWaiter.mConnectionFlags)) == null) {
                        z3 = true;
                    }
                    if (sQLiteConnectionTryAcquirePrimaryConnectionLocked != null) {
                        connectionWaiter.mAssignedConnection = sQLiteConnectionTryAcquirePrimaryConnectionLocked;
                    } else if (z2 && z3) {
                        return;
                    } else {
                        z4 = false;
                    }
                } catch (RuntimeException e2) {
                    connectionWaiter.mException = e2;
                }
            }
            ConnectionWaiter connectionWaiter3 = connectionWaiter.mNext;
            if (z4) {
                if (connectionWaiter2 != null) {
                    connectionWaiter2.mNext = connectionWaiter3;
                } else {
                    this.mConnectionWaiterQueue = connectionWaiter3;
                }
                connectionWaiter.mNext = null;
                LockSupport.unpark(connectionWaiter.mThread);
            } else {
                connectionWaiter2 = connectionWaiter;
            }
            connectionWaiter = connectionWaiter3;
        }
    }
}
