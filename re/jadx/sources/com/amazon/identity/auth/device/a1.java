package com.amazon.identity.auth.device;

import android.content.ContentProviderClient;
import android.database.Cursor;
import com.amazon.identity.auth.device.framework.RemoteMAPException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class a1 implements q3<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1006a;

    public a1(String str) {
        this.f1006a = str;
    }

    @Override // com.amazon.identity.auth.device.q3
    public final String a(ContentProviderClient contentProviderClient) throws Exception {
        String[] strArr = {this.f1006a};
        Cursor cursorQuery = contentProviderClient.query(y4.a.f3020a, strArr, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    int columnIndex = cursorQuery.getColumnIndex(strArr[0]);
                    String string = columnIndex == -1 ? null : cursorQuery.getString(columnIndex);
                    cursorQuery.close();
                    return string;
                }
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        }
        throw new RemoteMAPException("Null or empty result returned from Amazon Device Information Provider.");
    }
}
