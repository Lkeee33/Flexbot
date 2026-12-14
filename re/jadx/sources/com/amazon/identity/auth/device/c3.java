package com.amazon.identity.auth.device;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class c3 implements q3<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Uri f1378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1379b;

    public c3(Uri uri, String str) {
        this.f1378a = uri;
        this.f1379b = str;
    }

    @Override // com.amazon.identity.auth.device.q3
    public final Bundle a(ContentProviderClient contentProviderClient) throws Exception {
        Cursor cursorQuery = contentProviderClient.query(this.f1378a, (String[]) d3.f1438f.toArray(new String[0]), this.f1379b, null, null);
        Bundle bundleB = null;
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    int columnIndex = cursorQuery.getColumnIndex("bundle_value");
                    String string = columnIndex == -1 ? null : cursorQuery.getString(columnIndex);
                    if (string == null) {
                        o7.b("CentralCustomerAttributeStoreCommunication");
                    } else {
                        bundleB = l9.b(string);
                    }
                } else {
                    o7.b("CentralCustomerAttributeStoreCommunication");
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } else {
            o7.b("CentralCustomerAttributeStoreCommunication");
        }
        return bundleB;
    }
}
