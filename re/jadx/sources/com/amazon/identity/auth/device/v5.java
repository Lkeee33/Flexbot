package com.amazon.identity.auth.device;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class v5 implements q3<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Uri f2875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2876b;

    public v5(Uri uri, String str) {
        this.f2875a = uri;
        this.f2876b = str;
    }

    @Override // com.amazon.identity.auth.device.q3
    public final Bundle a(ContentProviderClient contentProviderClient) throws Exception {
        Cursor cursorQuery = contentProviderClient.query(this.f2875a, w5.f2931j, this.f2876b, null, null);
        try {
            if (cursorQuery == null) {
                throw new RuntimeException("Got a null cursor calling Generic IPC central store.");
            }
            if (!cursorQuery.moveToFirst()) {
                throw new RuntimeException("Got an empty cursor calling Generic IPC central store.");
            }
            int columnIndex = cursorQuery.getColumnIndex("bundle_value");
            Bundle bundleB = l9.b(columnIndex == -1 ? null : cursorQuery.getString(columnIndex));
            if (bundleB == null) {
                throw new RuntimeException("Corrupted value returned.");
            }
            cursorQuery.close();
            return bundleB;
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
    }
}
