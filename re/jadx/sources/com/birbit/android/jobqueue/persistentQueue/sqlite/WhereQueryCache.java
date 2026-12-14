package com.birbit.android.jobqueue.persistentQueue.sqlite;

import android.database.sqlite.SQLiteStatement;
import androidx.collection.LruCache;

/* JADX INFO: loaded from: classes26.dex */
public final class WhereQueryCache {
    private static final int BOOL_SIZE = 1;
    static final int DEADLINE_COLUMN_INDEX = 1;
    private static final int EXCLUDE_RUNNING = 20;
    private static final int GROUP_COUNT = 8;
    private static final int INT_LIMIT = 64;
    private static final int INT_SIZE = 6;
    private static final int JOB_COUNT = 14;
    private static final int TAG_COUNT = 2;
    private static final int TAG_TYPE = 0;
    private static final int TIME_LIMIT = 21;
    public final AnonymousClass1 queryCache = new AnonymousClass1(15);
    public final String sessionId;

    /* JADX INFO: renamed from: com.birbit.android.jobqueue.persistentQueue.sqlite.WhereQueryCache$1, reason: invalid class name */
    public class AnonymousClass1 extends LruCache<Long, Where> {
        @Override // androidx.collection.LruCache
        public final void entryRemoved(boolean z2, Long l2, Where where, Where where2) {
            Where where3 = where;
            SQLiteStatement sQLiteStatement = where3.countReadyStmt;
            if (sQLiteStatement != null) {
                sQLiteStatement.close();
                where3.countReadyStmt = null;
            }
            SQLiteStatement sQLiteStatement2 = where3.nextJobDelayUntilStmt;
            if (sQLiteStatement2 != null) {
                sQLiteStatement2.close();
                where3.nextJobDelayUntilStmt = null;
            }
        }
    }

    public WhereQueryCache(long j2) {
        this.sessionId = Long.toString(j2);
    }
}
