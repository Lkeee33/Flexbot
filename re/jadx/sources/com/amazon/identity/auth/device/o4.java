package com.amazon.identity.auth.device;

import android.content.Context;
import android.text.TextUtils;
import com.amazon.identity.auth.device.attribute.DeviceAttribute;
import java.util.EnumMap;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class o4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o4 f2163b = new o4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EnumMap<DeviceAttribute, Object> f2164a = new EnumMap<>(DeviceAttribute.class);

    private o4() {
    }

    private synchronized Object a(Context context, DeviceAttribute deviceAttribute) {
        Object objFetchValue = deviceAttribute.fetchValue(context);
        if ((objFetchValue instanceof String) && TextUtils.isEmpty((String) objFetchValue)) {
            return objFetchValue;
        }
        o7.b("DeviceAttributeCache", String.format("Setting device attribute %s to %s", deviceAttribute, objFetchValue));
        this.f2164a.put(deviceAttribute, objFetchValue);
        return objFetchValue;
    }

    public static o4 b() {
        return f2163b;
    }

    public final synchronized void a() {
        this.f2164a.clear();
    }

    public final synchronized Object b(Context context, DeviceAttribute deviceAttribute) {
        Object obj = this.f2164a.get(deviceAttribute);
        if (obj != null) {
            return obj;
        }
        return a(context, deviceAttribute);
    }
}
