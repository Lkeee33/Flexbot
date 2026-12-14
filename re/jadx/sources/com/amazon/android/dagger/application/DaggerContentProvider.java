package com.amazon.android.dagger.application;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.amazon.android.dagger.DaggerAndroid;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerContentProvider extends ContentProvider {
    private static final String TAG = "DaggerContentProvider";

    private static void waitForDaggerGraphCreation() {
        try {
            DaggerAndroid.awaitGraphCreation();
        } catch (InterruptedException e2) {
            Log.e(TAG, "Interrupted while awaiting completion of Dagger object graph creation", e2);
        }
    }

    @Override // android.content.ContentProvider
    public int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        waitForDaggerGraphCreation();
        return bulkInsertOnGraphCreate(uri, contentValuesArr);
    }

    public abstract int bulkInsertOnGraphCreate(Uri uri, ContentValues[] contentValuesArr);

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        waitForDaggerGraphCreation();
        return deleteOnGraphCreate(uri, str, strArr);
    }

    public abstract int deleteOnGraphCreate(Uri uri, String str, String[] strArr);

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        waitForDaggerGraphCreation();
        return getTypeOnGraphCreate(uri);
    }

    public abstract String getTypeOnGraphCreate(Uri uri);

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        waitForDaggerGraphCreation();
        return insertOnGraphCreate(uri, contentValues);
    }

    public abstract Uri insertOnGraphCreate(Uri uri, ContentValues contentValues);

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        waitForDaggerGraphCreation();
        return queryOnGraphCreate(uri, strArr, str, strArr2, str2);
    }

    public abstract Cursor queryOnGraphCreate(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        waitForDaggerGraphCreation();
        return updateOnGraphCreate(uri, contentValues, str, strArr);
    }

    public abstract int updateOnGraphCreate(Uri uri, ContentValues contentValues, String str, String[] strArr);
}
