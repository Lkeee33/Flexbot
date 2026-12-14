package com.amazon.identity.auth.device;

import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.amazon.identity.auth.device.api.DeviceDataStoreException;
import com.amazon.identity.auth.device.framework.RemoteMAPException;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.Serializable;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class q4 implements u4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uri f2245d = Uri.parse("content://com.amazon.sso.device.data");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uri f2246e = Uri.parse("content://com.amazon.sso.device.data.directboot");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f2247f = {"value", "isPersistent"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final rb f2248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final da f2249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ub f2250c;

    public q4(ub ubVar) {
        this(ubVar, new rb(ubVar), new da(ubVar));
    }

    public q4(ub ubVar, rb rbVar, da daVar) {
        this.f2248a = rbVar;
        this.f2249b = daVar;
        this.f2250c = ubVar;
    }

    public static void a(q4 q4Var, Cursor cursor) throws DeviceDataStoreException {
        DeviceDataStoreException deviceDataStoreException;
        q4Var.getClass();
        int columnIndex = cursor.getColumnIndex("exception");
        String string = columnIndex == -1 ? null : cursor.getString(columnIndex);
        int columnIndex2 = cursor.getColumnIndex("exception_message");
        String string2 = columnIndex2 != -1 ? cursor.getString(columnIndex2) : null;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            Serializable serializableA = l9.a(string);
            if (serializableA instanceof DeviceDataStoreException) {
                deviceDataStoreException = (DeviceDataStoreException) serializableA;
            } else {
                deviceDataStoreException = new DeviceDataStoreException("The output of deserialized exception from DeviceDataProvider is not a DeviceDataStoreException instance. Original exception message is " + string2 + InstructionFileId.DOT);
            }
            throw deviceDataStoreException;
        } catch (Exception e2) {
            o7.a("DeviceDataCommunication", "Unable to deserialize exception from DeviceDataProvider", e2);
        }
    }

    @Override // com.amazon.identity.auth.device.u4
    public final r4 getValue(String str) throws DeviceDataStoreException {
        if (!this.f2249b.l()) {
            this.f2250c.getPackageName();
            o7.b("DeviceDataCommunication");
            Uri uri = f2245d;
            try {
                return (r4) this.f2248a.a(uri, new p4(this, uri, str));
            } catch (RemoteMAPException e2) {
                o7.a("DeviceDataCommunication", "Got a RemoteMAPException", e2);
                if (e2.getCause() instanceof DeviceDataStoreException) {
                    throw ((DeviceDataStoreException) e2.getCause());
                }
                throw new DeviceDataStoreException("Failed to query device data store: " + e2.getMessage());
            }
        }
        o7.b("DeviceDataCommunication", this.f2250c.getPackageName() + " try get device data in direct mode for " + str);
        Uri uri2 = f2246e;
        try {
            return (r4) this.f2248a.a(uri2, new p4(this, uri2, str));
        } catch (RemoteMAPException e3) {
            o7.a("DeviceDataCommunication", "Got a RemoteMAPException", e3);
            if (e3.getCause() instanceof DeviceDataStoreException) {
                throw ((DeviceDataStoreException) e3.getCause());
            }
            throw new DeviceDataStoreException("Failed to query device data store: " + e3.getMessage());
        }
    }
}
