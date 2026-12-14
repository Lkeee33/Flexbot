package com.amazon.identity.auth.device;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.net.Uri;
import com.amazon.identity.auth.device.api.DeviceDataKeys;
import com.amazon.identity.auth.device.api.DeviceDataStoreException;
import com.amazonaws.services.s3.model.InstructionFileId;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class p4 implements q3<r4> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Uri f2192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f2193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ q4 f2194c;

    public p4(q4 q4Var, Uri uri, String str) {
        this.f2194c = q4Var;
        this.f2192a = uri;
        this.f2193b = str;
    }

    @Override // com.amazon.identity.auth.device.q3
    public final r4 a(ContentProviderClient contentProviderClient) throws Exception {
        Cursor cursorQuery = contentProviderClient.query(this.f2192a, q4.f2247f, this.f2193b, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    q4.a(this.f2194c, cursorQuery);
                    int columnIndex = cursorQuery.getColumnIndex("value");
                    String string = null;
                    String string2 = columnIndex == -1 ? null : cursorQuery.getString(columnIndex);
                    int columnIndex2 = cursorQuery.getColumnIndex("isPersistent");
                    if (columnIndex2 != -1) {
                        string = cursorQuery.getString(columnIndex2);
                    }
                    boolean z2 = Boolean.parseBoolean(string);
                    o7.b("DeviceDataCommunication");
                    r4 r4Var = new r4(z2, string2);
                    cursorQuery.close();
                    return r4Var;
                }
            } catch (Throwable th) {
                if (cursorQuery == null) {
                    throw th;
                }
                cursorQuery.close();
                throw th;
            }
        }
        String strConcat = "Key " + this.f2193b + " was not found in the device data store.";
        if (this.f2193b.equals(DeviceDataKeys.KEY_KE_DEVICE) || this.f2193b.equals(DeviceDataKeys.KEY_RE_DEVICE)) {
            String str = this.f2193b;
            strConcat = strConcat.concat(" This device does not support " + str + ". This error is expected if the device not support " + str + InstructionFileId.DOT);
        }
        throw new DeviceDataStoreException(strConcat);
    }
}
