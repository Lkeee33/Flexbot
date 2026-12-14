package net.zetetic.database.sqlcipher;

import a.C0742g$$ExternalSyntheticOutline0;
import android.database.sqlite.SQLiteBindOrColumnIndexOutOfRangeException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.LruCache;
import android.util.Printer;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.itinerary.injection.RouteInjectionReconnectSyncTrigger;
import com.amazon.rabbit.flexOnboardingRabbitAndroid.singpass.SingpassFlowHandler;
import com.amazon.rabbit.lmp.earnings.data.constants.EarningsConstants;
import com.amplifyframework.core.model.ModelIdentifier;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import net.zetetic.database.CursorWindow;
import net.zetetic.database.DatabaseUtils;
import net.zetetic.database.Logger;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes20.dex */
public final class SQLiteConnection implements CancellationSignal.OnCancelListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG = false;
    private static final String TAG = "SQLiteConnection";
    public int mCancellationSignalAttachCount;
    public final CloseGuard mCloseGuard;
    public final SQLiteDatabaseConfiguration mConfiguration;
    public final int mConnectionId;
    public long mConnectionPtr;
    public final boolean mIsPrimaryConnection;
    public final boolean mIsReadOnlyConnection;
    public boolean mOnlyAllowReadOnlyOperations;
    public final SQLiteConnectionPool mPool;
    public final PreparedStatementCache mPreparedStatementCache;
    public PreparedStatement mPreparedStatementPool;
    public final OperationLog mRecentOperations;
    private static final String[] EMPTY_STRING_ARRAY = new String[0];
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    public static final class Operation {
        private static final int MAX_TRACE_METHOD_NAME_LEN = 256;
        public ArrayList<Object> mBindArgs;
        public int mCookie;
        public long mEndTime;
        public RuntimeException mException;
        public boolean mFinished;
        public String mKind;
        public String mSql;
        public long mStartTime;
        public long mStartWallTime;

        private Operation() {
        }

        public /* synthetic */ Operation(int i2) {
            this();
        }

        public final void describe(StringBuilder sb, boolean z2) {
            ArrayList<Object> arrayList;
            sb.append(this.mKind);
            if (this.mFinished) {
                sb.append(" took ");
                sb.append(this.mEndTime - this.mStartTime);
                sb.append("ms");
            } else {
                sb.append(" started ");
                sb.append(System.currentTimeMillis() - this.mStartWallTime);
                sb.append("ms ago");
            }
            sb.append(" - ");
            sb.append(this.mFinished ? this.mException != null ? SingpassFlowHandler.STATUS_FAILED : RouteInjectionReconnectSyncTrigger.RECONNECT_SUCCEEDED : "running");
            if (this.mSql != null) {
                sb.append(", sql=\"");
                sb.append(SQLiteConnection.trimSqlForDisplay(this.mSql));
                sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
            }
            if (z2 && (arrayList = this.mBindArgs) != null && arrayList.size() != 0) {
                sb.append(", bindArgs=[");
                int size = this.mBindArgs.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj = this.mBindArgs.get(i2);
                    if (i2 != 0) {
                        sb.append(", ");
                    }
                    if (obj == null) {
                        sb.append("null");
                    } else if (obj instanceof byte[]) {
                        sb.append("<byte[]>");
                    } else if (obj instanceof String) {
                        sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                        sb.append((String) obj);
                        sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                    } else {
                        sb.append(obj);
                    }
                }
                sb.append("]");
            }
            if (this.mException != null) {
                sb.append(", exception=\"");
                sb.append(this.mException.getMessage());
                sb.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
            }
        }
    }

    public static final class OperationLog {
        private static final int COOKIE_GENERATION_SHIFT = 8;
        private static final int COOKIE_INDEX_MASK = 255;
        private static final int MAX_RECENT_OPERATIONS = 20;
        public int mGeneration;
        public int mIndex;
        public final Operation[] mOperations;

        private OperationLog() {
            this.mOperations = new Operation[20];
        }

        public /* synthetic */ OperationLog(int i2) {
            this();
        }

        public final int beginOperation(String str, String str2, Object[] objArr) {
            int i2;
            synchronized (this.mOperations) {
                try {
                    int i3 = (this.mIndex + 1) % 20;
                    Operation operation = this.mOperations[i3];
                    int i4 = 0;
                    if (operation == null) {
                        operation = new Operation(i4);
                        this.mOperations[i3] = operation;
                    } else {
                        operation.mFinished = false;
                        operation.mException = null;
                        ArrayList<Object> arrayList = operation.mBindArgs;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                    }
                    operation.mStartWallTime = System.currentTimeMillis();
                    operation.mStartTime = SystemClock.uptimeMillis();
                    operation.mKind = str;
                    operation.mSql = str2;
                    if (objArr != null) {
                        ArrayList<Object> arrayList2 = operation.mBindArgs;
                        if (arrayList2 == null) {
                            operation.mBindArgs = new ArrayList<>();
                        } else {
                            arrayList2.clear();
                        }
                        while (i4 < objArr.length) {
                            Object obj = objArr[i4];
                            if (obj == null || !(obj instanceof byte[])) {
                                operation.mBindArgs.add(obj);
                            } else {
                                operation.mBindArgs.add(SQLiteConnection.EMPTY_BYTE_ARRAY);
                            }
                            i4++;
                        }
                    }
                    int i5 = this.mGeneration;
                    this.mGeneration = i5 + 1;
                    i2 = (i5 << 8) | i3;
                    operation.mCookie = i2;
                    this.mIndex = i3;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i2;
        }

        public final void endOperation(int i2) {
            synchronized (this.mOperations) {
                Operation operation = this.mOperations[i2 & 255];
                if (operation.mCookie != i2) {
                    operation = null;
                }
                if (operation != null) {
                    operation.mEndTime = SystemClock.uptimeMillis();
                    operation.mFinished = true;
                }
            }
        }

        public final void endOperationDeferLog(int i2) {
            synchronized (this.mOperations) {
                Operation operation = this.mOperations[i2 & 255];
                if (operation.mCookie != i2) {
                    operation = null;
                }
                if (operation != null) {
                    operation.mEndTime = SystemClock.uptimeMillis();
                    operation.mFinished = true;
                }
            }
        }

        public final void failOperation(int i2, RuntimeException runtimeException) {
            synchronized (this.mOperations) {
                try {
                    Operation operation = this.mOperations[i2 & 255];
                    if (operation.mCookie != i2) {
                        operation = null;
                    }
                    if (operation != null) {
                        operation.mException = runtimeException;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class PreparedStatement {
        public boolean mInCache;
        public boolean mInUse;
        public int mNumParameters;
        public PreparedStatement mPoolNext;
        public boolean mReadOnly;
        public String mSql;
        public long mStatementPtr;
        public int mType;

        private PreparedStatement() {
        }

        public /* synthetic */ PreparedStatement(int i2) {
            this();
        }
    }

    public final class PreparedStatementCache extends LruCache<String, PreparedStatement> {
        public PreparedStatementCache(int i2) {
            super(i2);
        }

        @Override // android.util.LruCache
        public final void entryRemoved(boolean z2, String str, PreparedStatement preparedStatement, PreparedStatement preparedStatement2) {
            PreparedStatement preparedStatement3 = preparedStatement;
            preparedStatement3.mInCache = false;
            if (preparedStatement3.mInUse) {
                return;
            }
            SQLiteConnection.this.finalizePreparedStatement(preparedStatement3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SQLiteConnection(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i2, boolean z2) {
        CloseGuard closeGuard = CloseGuard.get();
        this.mCloseGuard = closeGuard;
        this.mRecentOperations = new OperationLog(0 == true ? 1 : 0);
        this.mPool = sQLiteConnectionPool;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        this.mConfiguration = sQLiteDatabaseConfiguration2;
        this.mConnectionId = i2;
        this.mIsPrimaryConnection = z2;
        this.mIsReadOnlyConnection = (sQLiteDatabaseConfiguration.openFlags & 1) != 0;
        this.mPreparedStatementCache = new PreparedStatementCache(sQLiteDatabaseConfiguration2.maxSqlCacheSize);
        closeGuard.open();
    }

    private static String canonicalizeSyncMode(String str) {
        if (str.equals(WebrtcBuildVersion.maint_version)) {
            return "OFF";
        }
        if (str.equals("1")) {
            return EarningsConstants.PRIORITY_NORMAL;
        }
        return str.equals("2") ? "FULL" : str;
    }

    public static boolean hasCodec() {
        return nativeHasCodec();
    }

    private static boolean isCacheable(int i2) {
        return i2 == 2 || i2 == 1;
    }

    private static native void nativeBindBlob(long j2, long j3, int i2, byte[] bArr);

    private static native void nativeBindDouble(long j2, long j3, int i2, double d2);

    private static native void nativeBindLong(long j2, long j3, int i2, long j4);

    private static native void nativeBindNull(long j2, long j3, int i2);

    private static native void nativeBindString(long j2, long j3, int i2, String str);

    private static native void nativeCancel(long j2);

    private static native void nativeClose(long j2);

    private static native void nativeExecute(long j2, long j3);

    private static native int nativeExecuteForBlobFileDescriptor(long j2, long j3);

    private static native int nativeExecuteForChangedRowCount(long j2, long j3);

    private static native long nativeExecuteForCursorWindow(long j2, long j3, long j4, int i2, int i3, boolean z2);

    private static native long nativeExecuteForLastInsertedRowId(long j2, long j3);

    private static native long nativeExecuteForLong(long j2, long j3);

    private static native String nativeExecuteForString(long j2, long j3);

    private static native void nativeExecuteRaw(long j2, long j3);

    private static native void nativeFinalizeStatement(long j2, long j3);

    private static native int nativeGetColumnCount(long j2, long j3);

    private static native String nativeGetColumnName(long j2, long j3, int i2);

    private static native int nativeGetDbLookaside(long j2);

    private static native int nativeGetParameterCount(long j2, long j3);

    private static native boolean nativeHasCodec();

    private static native boolean nativeIsReadOnly(long j2, long j3);

    private static native int nativeKey(long j2, byte[] bArr);

    private static native long nativeOpen(String str, int i2, String str2, boolean z2, boolean z3);

    private static native long nativePrepareStatement(long j2, String str);

    private static native int nativeReKey(long j2, byte[] bArr);

    private static native void nativeRegisterCustomFunction(long j2, SQLiteCustomFunction sQLiteCustomFunction);

    private static native void nativeRegisterLocalizedCollators(long j2, String str);

    private static native void nativeResetCancel(long j2, boolean z2);

    private static native void nativeResetStatementAndClearBindings(long j2, long j3);

    public static SQLiteConnection open(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i2, boolean z2) {
        SQLiteConnection sQLiteConnection = new SQLiteConnection(sQLiteConnectionPool, sQLiteDatabaseConfiguration, i2, z2);
        try {
            sQLiteConnection.open();
            return sQLiteConnection;
        } catch (SQLiteException e2) {
            sQLiteConnection.dispose(false);
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String trimSqlForDisplay(String str) {
        return str.replaceAll("[\\s]*\\n+[\\s]*", " ");
    }

    public final PreparedStatement acquirePreparedStatement(String str) {
        boolean z2;
        PreparedStatementCache preparedStatementCache = this.mPreparedStatementCache;
        PreparedStatement preparedStatement = preparedStatementCache.get(str);
        int i2 = 0;
        if (preparedStatement == null) {
            z2 = false;
        } else {
            if (!preparedStatement.mInUse) {
                return preparedStatement;
            }
            z2 = true;
        }
        long jNativePrepareStatement = nativePrepareStatement(this.mConnectionPtr, str);
        try {
            int iNativeGetParameterCount = nativeGetParameterCount(this.mConnectionPtr, jNativePrepareStatement);
            int sqlStatementType = DatabaseUtils.getSqlStatementType(str);
            boolean zNativeIsReadOnly = nativeIsReadOnly(this.mConnectionPtr, jNativePrepareStatement);
            PreparedStatement preparedStatement2 = this.mPreparedStatementPool;
            if (preparedStatement2 != null) {
                this.mPreparedStatementPool = preparedStatement2.mPoolNext;
                preparedStatement2.mPoolNext = null;
                preparedStatement2.mInCache = false;
            } else {
                preparedStatement2 = new PreparedStatement(i2);
            }
            preparedStatement2.mSql = str;
            preparedStatement2.mStatementPtr = jNativePrepareStatement;
            preparedStatement2.mNumParameters = iNativeGetParameterCount;
            preparedStatement2.mType = sqlStatementType;
            preparedStatement2.mReadOnly = zNativeIsReadOnly;
            if (!z2) {
                try {
                    if (isCacheable(sqlStatementType)) {
                        preparedStatementCache.put(str, preparedStatement2);
                        preparedStatement2.mInCache = true;
                    }
                } catch (RuntimeException e2) {
                    e = e2;
                    preparedStatement = preparedStatement2;
                    if (preparedStatement == null || !preparedStatement.mInCache) {
                        nativeFinalizeStatement(this.mConnectionPtr, jNativePrepareStatement);
                    }
                    throw e;
                }
            }
            preparedStatement2.mInUse = true;
            return preparedStatement2;
        } catch (RuntimeException e3) {
            e = e3;
        }
    }

    public final void attachCancellationSignal(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
            int i2 = this.mCancellationSignalAttachCount + 1;
            this.mCancellationSignalAttachCount = i2;
            if (i2 == 1) {
                nativeResetCancel(this.mConnectionPtr, true);
                cancellationSignal.setOnCancelListener(this);
            }
        }
    }

    public final void bindArguments(PreparedStatement preparedStatement, Object[] objArr) {
        int length = objArr != null ? objArr.length : 0;
        if (length != preparedStatement.mNumParameters) {
            throw new SQLiteBindOrColumnIndexOutOfRangeException(BackEventCompat$$ExternalSyntheticOutline3.m(preparedStatement.mNumParameters, length, " bind arguments but ", " were provided.", new StringBuilder("Expected ")));
        }
        if (length == 0) {
            return;
        }
        long j2 = preparedStatement.mStatementPtr;
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = objArr[i2];
            int typeOfObject = DatabaseUtils.getTypeOfObject(obj);
            if (typeOfObject == 0) {
                nativeBindNull(this.mConnectionPtr, j2, i2 + 1);
            } else if (typeOfObject == 1) {
                nativeBindLong(this.mConnectionPtr, j2, i2 + 1, ((Number) obj).longValue());
            } else if (typeOfObject == 2) {
                nativeBindDouble(this.mConnectionPtr, j2, i2 + 1, ((Number) obj).doubleValue());
            } else if (typeOfObject == 4) {
                nativeBindBlob(this.mConnectionPtr, j2, i2 + 1, (byte[]) obj);
            } else if (obj instanceof Boolean) {
                nativeBindLong(this.mConnectionPtr, j2, i2 + 1, ((Boolean) obj).booleanValue() ? 1L : 0L);
            } else {
                nativeBindString(this.mConnectionPtr, j2, i2 + 1, obj.toString());
            }
        }
    }

    public final void changePassword(byte[] bArr) {
        int iNativeReKey = nativeReKey(this.mConnectionPtr, bArr);
        Logger.i(TAG, "Database rekey operation returned:" + iNativeReKey);
        if (iNativeReKey != 0) {
            throw new SQLiteException(j$a$$ExternalSyntheticOutline1.m(iNativeReKey, "Failed to rekey database, result code:"));
        }
    }

    public final void collectDbStats(ArrayList<SQLiteDebug.DbStats> arrayList) {
        long jExecuteForLong;
        long jExecuteForLong2;
        long jExecuteForLong3;
        long jExecuteForLong4;
        int iNativeGetDbLookaside = nativeGetDbLookaside(this.mConnectionPtr);
        try {
            jExecuteForLong = executeForLong("PRAGMA page_count;", null);
            try {
                jExecuteForLong2 = executeForLong("PRAGMA page_size;", null);
            } catch (SQLiteException unused) {
                jExecuteForLong2 = 0;
            }
        } catch (SQLiteException unused2) {
            jExecuteForLong = 0;
        }
        arrayList.add(getMainDbStatsUnsafe(iNativeGetDbLookaside, jExecuteForLong, jExecuteForLong2));
        CursorWindow cursorWindow = new CursorWindow("collectDbStats");
        try {
            try {
                executeForCursorWindow("PRAGMA database_list;", null, cursorWindow, 0, 0, false, null);
                for (int i2 = 1; i2 < cursorWindow.getNumRows(); i2++) {
                    String string = cursorWindow.getString(i2, 1);
                    String string2 = cursorWindow.getString(i2, 2);
                    try {
                        jExecuteForLong3 = executeForLong("PRAGMA " + string + ".page_count;", null);
                        try {
                            jExecuteForLong4 = executeForLong("PRAGMA " + string + ".page_size;", null);
                        } catch (SQLiteException unused3) {
                            jExecuteForLong4 = 0;
                        }
                    } catch (SQLiteException unused4) {
                        jExecuteForLong3 = 0;
                    }
                    long j2 = jExecuteForLong3;
                    String str = "  (attached) " + string;
                    if (!string2.isEmpty()) {
                        str = str + ": " + string2;
                    }
                    arrayList.add(new SQLiteDebug.DbStats(str, j2, jExecuteForLong4, 0, 0, 0, 0));
                }
            } catch (SQLiteException unused5) {
            }
        } finally {
            cursorWindow.releaseReference();
        }
    }

    public final void detachCancellationSignal(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            int i2 = this.mCancellationSignalAttachCount - 1;
            this.mCancellationSignalAttachCount = i2;
            if (i2 == 0) {
                cancellationSignal.setOnCancelListener(null);
                nativeResetCancel(this.mConnectionPtr, false);
            }
        }
    }

    public final void dispose(boolean z2) {
        CloseGuard closeGuard = this.mCloseGuard;
        if (closeGuard != null) {
            if (z2) {
                closeGuard.warnIfOpen();
            }
            closeGuard.allocationSite = null;
        }
        if (this.mConnectionPtr != 0) {
            OperationLog operationLog = this.mRecentOperations;
            int iBeginOperation = operationLog.beginOperation("close", null, null);
            try {
                this.mPreparedStatementCache.evictAll();
                nativeClose(this.mConnectionPtr);
                this.mConnectionPtr = 0L;
            } finally {
                operationLog.endOperation(iBeginOperation);
            }
        }
    }

    public final void dumpUnsafe(Printer printer, boolean z2) {
        int i2;
        printer.println("Connection #" + this.mConnectionId + ":");
        if (z2) {
            printer.println("  connectionPtr: 0x" + Long.toHexString(this.mConnectionPtr));
        }
        printer.println("  isPrimaryConnection: " + this.mIsPrimaryConnection);
        printer.println("  onlyAllowReadOnlyOperations: " + this.mOnlyAllowReadOnlyOperations);
        OperationLog operationLog = this.mRecentOperations;
        synchronized (operationLog.mOperations) {
            try {
                printer.println("  Most recently executed operations:");
                int i3 = operationLog.mIndex;
                Operation operation = operationLog.mOperations[i3];
                i2 = 0;
                if (operation != null) {
                    int i4 = 0;
                    do {
                        StringBuilder sb = new StringBuilder();
                        sb.append("    ");
                        sb.append(i4);
                        sb.append(": [");
                        sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date(operation.mStartWallTime)));
                        sb.append("] ");
                        operation.describe(sb, z2);
                        printer.println(sb.toString());
                        i3 = i3 > 0 ? i3 - 1 : 19;
                        i4++;
                        operation = operationLog.mOperations[i3];
                        if (operation == null) {
                            break;
                        }
                    } while (i4 < 20);
                } else {
                    printer.println("    <none>");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            PreparedStatementCache preparedStatementCache = this.mPreparedStatementCache;
            preparedStatementCache.getClass();
            printer.println("  Prepared statement cache:");
            Map<String, PreparedStatement> mapSnapshot = preparedStatementCache.snapshot();
            if (mapSnapshot.isEmpty()) {
                printer.println("    <none>");
                return;
            }
            for (Map.Entry<String, PreparedStatement> entry : mapSnapshot.entrySet()) {
                PreparedStatement value = entry.getValue();
                if (value.mInCache) {
                    String key = entry.getKey();
                    StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i2, "    ", ": statementPtr=0x");
                    sbM.append(Long.toHexString(value.mStatementPtr));
                    sbM.append(", numParameters=");
                    sbM.append(value.mNumParameters);
                    sbM.append(", type=");
                    sbM.append(value.mType);
                    sbM.append(", readOnly=");
                    sbM.append(value.mReadOnly);
                    sbM.append(", sql=\"");
                    sbM.append(trimSqlForDisplay(key));
                    sbM.append(ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR);
                    printer.println(sbM.toString());
                }
                i2++;
            }
        }
    }

    public final void execute(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        OperationLog operationLog = this.mRecentOperations;
        int iBeginOperation = operationLog.beginOperation("execute", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        nativeExecute(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                        detachCancellationSignal(cancellationSignal);
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        operationLog.endOperation(iBeginOperation);
                    } catch (Throwable th) {
                        detachCancellationSignal(cancellationSignal);
                        throw th;
                    }
                } catch (Throwable th2) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th2;
                }
            } catch (Throwable th3) {
                operationLog.endOperation(iBeginOperation);
                throw th3;
            }
        } catch (RuntimeException e2) {
            operationLog.failOperation(iBeginOperation, e2);
            throw e2;
        }
    }

    public final ParcelFileDescriptor executeForBlobFileDescriptor(String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        OperationLog operationLog = this.mRecentOperations;
        int iBeginOperation = operationLog.beginOperation("executeForBlobFileDescriptor", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    int iNativeExecuteForBlobFileDescriptor = nativeExecuteForBlobFileDescriptor(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                    ParcelFileDescriptor parcelFileDescriptorAdoptFd = iNativeExecuteForBlobFileDescriptor >= 0 ? ParcelFileDescriptor.adoptFd(iNativeExecuteForBlobFileDescriptor) : null;
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    operationLog.endOperation(iBeginOperation);
                    return parcelFileDescriptorAdoptFd;
                } catch (Throwable th) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th;
                }
            } catch (RuntimeException e2) {
                operationLog.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th2) {
            operationLog.endOperation(iBeginOperation);
            throw th2;
        }
    }

    public final int executeForChangedRowCount(String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        OperationLog operationLog = this.mRecentOperations;
        int iBeginOperation = operationLog.beginOperation("executeForChangedRowCount", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    int iNativeExecuteForChangedRowCount = nativeExecuteForChangedRowCount(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    operationLog.endOperationDeferLog(iBeginOperation);
                    return iNativeExecuteForChangedRowCount;
                } catch (Throwable th) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th;
                }
            } catch (RuntimeException e2) {
                operationLog.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th2) {
            operationLog.endOperationDeferLog(iBeginOperation);
            throw th2;
        }
    }

    public final int executeForCursorWindow(String str, Object[] objArr, CursorWindow cursorWindow, int i2, int i3, boolean z2, CancellationSignal cancellationSignal) {
        OperationLog operationLog = this.mRecentOperations;
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cursorWindow == null) {
            throw new IllegalArgumentException("window must not be null.");
        }
        cursorWindow.acquireReference();
        try {
            int iBeginOperation = operationLog.beginOperation("executeForCursorWindow", str, objArr);
            try {
                try {
                    PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                    try {
                        throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                        bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                        attachCancellationSignal(cancellationSignal);
                        try {
                            long jNativeExecuteForCursorWindow = nativeExecuteForCursorWindow(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr, cursorWindow.mWindowPtr, i2, i3, z2);
                            int i4 = (int) jNativeExecuteForCursorWindow;
                            cursorWindow.getNumRows();
                            cursorWindow.mStartPos = (int) (jNativeExecuteForCursorWindow >> 32);
                            detachCancellationSignal(cancellationSignal);
                            releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                            operationLog.endOperationDeferLog(iBeginOperation);
                            cursorWindow.releaseReference();
                            return i4;
                        } catch (Throwable th) {
                            detachCancellationSignal(cancellationSignal);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    operationLog.endOperationDeferLog(iBeginOperation);
                    throw th3;
                }
            } catch (RuntimeException e2) {
                operationLog.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th4) {
            cursorWindow.releaseReference();
            throw th4;
        }
    }

    public final long executeForLastInsertedRowId(String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        OperationLog operationLog = this.mRecentOperations;
        int iBeginOperation = operationLog.beginOperation("executeForLastInsertedRowId", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    long jNativeExecuteForLastInsertedRowId = nativeExecuteForLastInsertedRowId(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    operationLog.endOperation(iBeginOperation);
                    return jNativeExecuteForLastInsertedRowId;
                } catch (Throwable th) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th;
                }
            } catch (RuntimeException e2) {
                operationLog.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th2) {
            operationLog.endOperation(iBeginOperation);
            throw th2;
        }
    }

    public final long executeForLong(String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        OperationLog operationLog = this.mRecentOperations;
        int iBeginOperation = operationLog.beginOperation("executeForLong", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    long jNativeExecuteForLong = nativeExecuteForLong(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    operationLog.endOperation(iBeginOperation);
                    return jNativeExecuteForLong;
                } catch (Throwable th) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th;
                }
            } catch (RuntimeException e2) {
                operationLog.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th2) {
            operationLog.endOperation(iBeginOperation);
            throw th2;
        }
    }

    public final String executeForString(String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        OperationLog operationLog = this.mRecentOperations;
        int iBeginOperation = operationLog.beginOperation("executeForString", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    String strNativeExecuteForString = nativeExecuteForString(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    operationLog.endOperation(iBeginOperation);
                    return strNativeExecuteForString;
                } catch (Throwable th) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th;
                }
            } catch (RuntimeException e2) {
                operationLog.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th2) {
            operationLog.endOperation(iBeginOperation);
            throw th2;
        }
    }

    public final void executeRaw(String str, Object[] objArr) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        OperationLog operationLog = this.mRecentOperations;
        int iBeginOperation = operationLog.beginOperation("executeRaw", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    nativeExecuteRaw(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    operationLog.endOperationDeferLog(iBeginOperation);
                } catch (Throwable th) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th;
                }
            } catch (RuntimeException e2) {
                operationLog.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th2) {
            operationLog.endOperationDeferLog(iBeginOperation);
            throw th2;
        }
    }

    public final void finalize() throws Throwable {
        try {
            SQLiteConnectionPool sQLiteConnectionPool = this.mPool;
            if (sQLiteConnectionPool != null && this.mConnectionPtr != 0) {
                Logger.w("SQLiteConnectionPool", "A SQLiteConnection object for database '" + sQLiteConnectionPool.mConfiguration.label + "' was leaked!  Please fix your application to end transactions in progress properly and to close the database when it is no longer needed.");
                sQLiteConnectionPool.mConnectionLeaked.set(true);
            }
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    public final void finalizePreparedStatement(PreparedStatement preparedStatement) {
        nativeFinalizeStatement(this.mConnectionPtr, preparedStatement.mStatementPtr);
        preparedStatement.mSql = null;
        preparedStatement.mPoolNext = this.mPreparedStatementPool;
        this.mPreparedStatementPool = preparedStatement;
    }

    public final SQLiteDebug.DbStats getMainDbStatsUnsafe(int i2, long j2, long j3) {
        String strM = this.mConfiguration.path;
        if (!this.mIsPrimaryConnection) {
            strM = ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.mConnectionId, C0742g$$ExternalSyntheticOutline0.m(strM, " ("));
        }
        PreparedStatementCache preparedStatementCache = this.mPreparedStatementCache;
        return new SQLiteDebug.DbStats(strM, j2, j3, i2, preparedStatementCache.hitCount(), preparedStatementCache.missCount(), preparedStatementCache.size());
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        nativeCancel(this.mConnectionPtr);
    }

    public final void open() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        String str = sQLiteDatabaseConfiguration.path;
        ArrayList<SQLiteCustomFunction> arrayList = sQLiteDatabaseConfiguration.customFunctions;
        this.mConnectionPtr = nativeOpen(str, sQLiteDatabaseConfiguration.openFlags, sQLiteDatabaseConfiguration.label, SQLiteDebug.DEBUG_SQL_STATEMENTS, SQLiteDebug.DEBUG_SQL_TIME);
        SQLiteDatabaseHook sQLiteDatabaseHook = sQLiteDatabaseConfiguration.databaseHook;
        if (sQLiteDatabaseHook != null) {
            sQLiteDatabaseHook.preKey();
        }
        byte[] bArr = sQLiteDatabaseConfiguration.password;
        if (bArr != null && bArr.length > 0) {
            Logger.i(TAG, "Database keying operation returned:" + nativeKey(this.mConnectionPtr, bArr));
        }
        SQLiteDatabaseHook sQLiteDatabaseHook2 = sQLiteDatabaseConfiguration.databaseHook;
        if (sQLiteDatabaseHook2 != null) {
            sQLiteDatabaseHook2.postKey();
        }
        byte[] bArr2 = sQLiteDatabaseConfiguration.password;
        if (bArr2 != null && bArr2.length > 0) {
            executeForLong("SELECT COUNT(*) FROM sqlite_schema;", null);
        }
        boolean zIsInMemoryDb = sQLiteDatabaseConfiguration.isInMemoryDb();
        boolean z2 = this.mIsReadOnlyConnection;
        if (!zIsInMemoryDb && !z2 && !SQLiteDatabase.hasCodec()) {
            long defaultPageSize = SQLiteGlobal.getDefaultPageSize();
            if (executeForLong("PRAGMA page_size", null) != defaultPageSize) {
                execute(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(defaultPageSize, "PRAGMA page_size="), null, null);
            }
        }
        setForeignKeyModeFromConfiguration();
        if (!sQLiteDatabaseConfiguration.isInMemoryDb() && !z2) {
            long journalSizeLimit = SQLiteGlobal.getJournalSizeLimit();
            if (executeForLong("PRAGMA journal_size_limit", null) != journalSizeLimit) {
                executeForLong("PRAGMA journal_size_limit=" + journalSizeLimit, null);
            }
        }
        if (!sQLiteDatabaseConfiguration.isInMemoryDb() && !z2) {
            long wALAutoCheckpoint = SQLiteGlobal.getWALAutoCheckpoint();
            if (executeForLong("PRAGMA wal_autocheckpoint", null) != wALAutoCheckpoint) {
                executeForLong("PRAGMA wal_autocheckpoint=" + wALAutoCheckpoint, null);
            }
        }
        setWalModeFromConfiguration();
        if (!nativeHasCodec()) {
            setLocaleFromConfiguration();
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            nativeRegisterCustomFunction(this.mConnectionPtr, arrayList.get(i2));
        }
    }

    public final void prepare(String str, SQLiteStatementInfo sQLiteStatementInfo) {
        OperationLog operationLog = this.mRecentOperations;
        int iBeginOperation = operationLog.beginOperation("prepare", str, null);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    sQLiteStatementInfo.numParameters = preparedStatementAcquirePreparedStatement.mNumParameters;
                    sQLiteStatementInfo.readOnly = preparedStatementAcquirePreparedStatement.mReadOnly;
                    int iNativeGetColumnCount = nativeGetColumnCount(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                    if (iNativeGetColumnCount == 0) {
                        sQLiteStatementInfo.columnNames = EMPTY_STRING_ARRAY;
                    } else {
                        sQLiteStatementInfo.columnNames = new String[iNativeGetColumnCount];
                        for (int i2 = 0; i2 < iNativeGetColumnCount; i2++) {
                            sQLiteStatementInfo.columnNames[i2] = nativeGetColumnName(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr, i2);
                        }
                    }
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    operationLog.endOperation(iBeginOperation);
                } catch (Throwable th) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th;
                }
            } catch (RuntimeException e2) {
                operationLog.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th2) {
            operationLog.endOperation(iBeginOperation);
            throw th2;
        }
    }

    public final void reconfigure(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2;
        this.mOnlyAllowReadOnlyOperations = false;
        int size = sQLiteDatabaseConfiguration.customFunctions.size();
        int i2 = 0;
        while (true) {
            sQLiteDatabaseConfiguration2 = this.mConfiguration;
            if (i2 >= size) {
                break;
            }
            SQLiteCustomFunction sQLiteCustomFunction = sQLiteDatabaseConfiguration.customFunctions.get(i2);
            if (!sQLiteDatabaseConfiguration2.customFunctions.contains(sQLiteCustomFunction)) {
                nativeRegisterCustomFunction(this.mConnectionPtr, sQLiteCustomFunction);
            }
            i2++;
        }
        boolean z2 = sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled != sQLiteDatabaseConfiguration2.foreignKeyConstraintsEnabled;
        boolean z3 = ((sQLiteDatabaseConfiguration.openFlags ^ sQLiteDatabaseConfiguration2.openFlags) & 536870912) != 0;
        boolean zEquals = sQLiteDatabaseConfiguration.locale.equals(sQLiteDatabaseConfiguration2.locale);
        sQLiteDatabaseConfiguration2.updateParametersFrom(sQLiteDatabaseConfiguration);
        if (z2) {
            setForeignKeyModeFromConfiguration();
        }
        if (z3) {
            setWalModeFromConfiguration();
        }
        if (zEquals) {
            return;
        }
        setLocaleFromConfiguration();
    }

    public final void releasePreparedStatement(PreparedStatement preparedStatement) {
        preparedStatement.mInUse = false;
        if (!preparedStatement.mInCache) {
            finalizePreparedStatement(preparedStatement);
            return;
        }
        try {
            nativeResetStatementAndClearBindings(this.mConnectionPtr, preparedStatement.mStatementPtr);
        } catch (SQLiteException unused) {
            this.mPreparedStatementCache.remove(preparedStatement.mSql);
        }
    }

    public final void setForeignKeyModeFromConfiguration() {
        if (this.mIsReadOnlyConnection) {
            return;
        }
        long j2 = this.mConfiguration.foreignKeyConstraintsEnabled ? 1L : 0L;
        if (executeForLong("PRAGMA foreign_keys", null) != j2) {
            execute(AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(j2, "PRAGMA foreign_keys="), null, null);
        }
    }

    public final void setJournalMode(String str) {
        String strExecuteForString = executeForString("PRAGMA journal_mode", null);
        if (strExecuteForString.equalsIgnoreCase(str)) {
            return;
        }
        try {
            if (executeForString("PRAGMA journal_mode=" + str, null).equalsIgnoreCase(str)) {
                return;
            }
        } catch (SQLiteDatabaseLockedException unused) {
        }
        StringBuilder sb = new StringBuilder("Could not change the database journal mode of '");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.mConfiguration.label, "' from '", strExecuteForString, "' to '");
        sb.append(str);
        sb.append("' because the database is locked.  This usually means that there are other open connections to the database which prevents the database from enabling or disabling write-ahead logging mode.  Proceeding without changing the journal mode.");
        Logger.w(TAG, sb.toString());
    }

    public final void setLocaleFromConfiguration() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        if ((sQLiteDatabaseConfiguration.openFlags & 16) != 0) {
            return;
        }
        String string = sQLiteDatabaseConfiguration.locale.toString();
        nativeRegisterLocalizedCollators(this.mConnectionPtr, string);
        if (this.mIsReadOnlyConnection) {
            return;
        }
        try {
            execute("CREATE TABLE IF NOT EXISTS android_metadata (locale TEXT)", null, null);
            String strExecuteForString = executeForString("SELECT locale FROM android_metadata UNION SELECT NULL ORDER BY locale DESC LIMIT 1", null);
            if (strExecuteForString == null || !strExecuteForString.equals(string)) {
                execute("BEGIN", null, null);
                try {
                    execute("DELETE FROM android_metadata", null, null);
                    execute("INSERT INTO android_metadata (locale) VALUES(?)", new Object[]{string}, null);
                    execute("REINDEX LOCALIZED", null, null);
                    execute("COMMIT", null, null);
                } catch (Throwable th) {
                    execute("ROLLBACK", null, null);
                    throw th;
                }
            }
        } catch (RuntimeException e2) {
            throw new SQLiteException(C0742g$$ExternalSyntheticOutline0.m(new StringBuilder("Failed to change locale for db '"), sQLiteDatabaseConfiguration.label, "' to '", string, "'."), e2);
        }
    }

    public final void setSyncMode(String str) {
        if (canonicalizeSyncMode(executeForString("PRAGMA synchronous", null)).equalsIgnoreCase(canonicalizeSyncMode(str))) {
            return;
        }
        execute("PRAGMA synchronous=" + str, null, null);
    }

    public final void setWalModeFromConfiguration() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        if (sQLiteDatabaseConfiguration.isInMemoryDb() || this.mIsReadOnlyConnection) {
            return;
        }
        if ((sQLiteDatabaseConfiguration.openFlags & 536870912) != 0) {
            setJournalMode("WAL");
            setSyncMode(SQLiteGlobal.getWALSyncMode());
        } else {
            setJournalMode(SQLiteGlobal.getDefaultJournalMode());
            setSyncMode(SQLiteGlobal.getDefaultSyncMode());
        }
    }

    public final void throwIfStatementForbidden(PreparedStatement preparedStatement) {
        if (this.mOnlyAllowReadOnlyOperations && !preparedStatement.mReadOnly) {
            throw new SQLiteException("Cannot execute this statement because it might modify the database but the connection is read-only.");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SQLiteConnection: ");
        sb.append(this.mConfiguration.path);
        sb.append(" (");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.mConnectionId, sb);
    }
}
