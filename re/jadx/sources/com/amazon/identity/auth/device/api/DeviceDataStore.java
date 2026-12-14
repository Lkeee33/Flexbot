package com.amazon.identity.auth.device.api;

import android.content.Context;
import com.amazon.fireos.sdk.annotations.FireOsSdk;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.qb;
import com.amazon.identity.auth.device.r4;
import com.amazon.identity.auth.device.t4;
import com.amazon.identity.auth.device.t7;
import com.amazon.identity.auth.device.u4;
import com.amazon.identity.auth.device.v4;
import com.amazon.identity.auth.device.wc;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class DeviceDataStore {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static DeviceDataStore f1172c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t4 f1173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u4 f1174b;

    public DeviceDataStore(Context context) {
        MAPInit.getInstance(context).initialize();
        this.f1173a = t4.a();
        this.f1174b = v4.b(context);
    }

    @FireOsSdk
    public static void generateNewInstance(Context context) {
        f1172c = new DeviceDataStore(context.getApplicationContext());
    }

    @FireOsSdk
    public static synchronized DeviceDataStore getInstance(Context context) {
        try {
            if (f1172c == null) {
                generateNewInstance(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1172c;
    }

    public void clearCache() {
        this.f1173a.b();
    }

    @FireOsSdk
    public String getValue(String str) throws DeviceDataStoreException {
        if (str == null) {
            o7.d("DeviceDataStore", "Key passed in is null");
            throw new DeviceDataStoreException("Key passed in is null");
        }
        if (this.f1173a.a(str)) {
            return this.f1173a.b(str);
        }
        wc wcVarA = wc.a("DeviceDataStore:getValue");
        if (DeviceDataKeys.KEY_DEVICE_SERIAL_NUMBER.equals(str)) {
            t7.a().a("DeviceDataStore:getValue").f(str).a(qb.f2277a).build().e();
        }
        try {
            r4 value = this.f1174b.getValue(str);
            if (value == null) {
                String str2 = "Key " + str + " was not found in the device data store";
                o7.d("DeviceDataStore", str2);
                throw new DeviceDataStoreException(str2);
            }
            String str3 = value.f2308a;
            if (str3 == null) {
                wcVarA.a(str.concat(":Null"), 1.0d);
                wcVarA.a(false);
                o7.b("DeviceDataStore", "Getting null value for key %s ", str);
            } else if (value.f2309b) {
                this.f1173a.a(str, str3);
            }
            wcVarA.a();
            return str3;
        } catch (Throwable th) {
            wcVarA.a();
            throw th;
        }
    }
}
