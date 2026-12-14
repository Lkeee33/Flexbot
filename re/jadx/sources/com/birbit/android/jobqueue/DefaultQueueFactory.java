package com.birbit.android.jobqueue;

import com.birbit.android.jobqueue.persistentQueue.sqlite.SqliteJobQueue;

/* JADX INFO: loaded from: classes26.dex */
public class DefaultQueueFactory {
    public final SqliteJobQueue.JavaSerializer jobSerializer = new SqliteJobQueue.JavaSerializer();
}
