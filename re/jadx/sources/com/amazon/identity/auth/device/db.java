package com.amazon.identity.auth.device;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.net.Uri;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class db implements q3<Collection<Map<String, String>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Uri f1505a;

    public db(Uri uri) {
        this.f1505a = uri;
    }

    @Override // com.amazon.identity.auth.device.q3
    public final Collection<Map<String, String>> a(ContentProviderClient contentProviderClient) throws Exception {
        Uri uri = this.f1505a;
        List<String> list = e7.f1532b;
        Cursor cursorQuery = contentProviderClient.query(uri, (String[]) list.toArray(new String[list.size()]), null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            LinkedList linkedList = new LinkedList();
            if (cursorQuery.moveToFirst()) {
                do {
                    HashMap map = new HashMap();
                    for (String str : e7.f1532b) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(str));
                        if (str != null) {
                            map.put(str, string);
                        }
                    }
                    linkedList.add(map);
                } while (cursorQuery.moveToNext());
            }
            return linkedList;
        } finally {
            c4.a(cursorQuery);
        }
    }
}
