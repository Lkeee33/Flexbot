package com.amazon.identity.auth.device;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class b4 implements q3<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Uri f1306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1307b = "value";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1308c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String[] f1309d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f1310e = null;

    public b4(Uri uri) {
        this.f1306a = uri;
    }

    @Override // com.amazon.identity.auth.device.q3
    public final String a(ContentProviderClient contentProviderClient) throws Exception {
        Cursor cursorQuery = contentProviderClient.query(this.f1306a, new String[]{this.f1307b}, this.f1308c, this.f1309d, this.f1310e);
        String string = null;
        if (cursorQuery == null) {
            return null;
        }
        try {
            String str = this.f1307b;
            if (cursorQuery.moveToFirst()) {
                string = cursorQuery.getString(cursorQuery.getColumnIndex(str));
            }
            return string;
        } finally {
            cursorQuery.close();
        }
    }
}
