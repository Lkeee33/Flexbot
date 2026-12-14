package com.amazon.identity.auth.device;

import android.content.Context;
import com.amazon.identity.auth.device.attribute.DeviceAttribute;
import com.amazonaws.cognito.clientcontext.datacollection.DataRecordKey;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class z9 {
    public static String a(Context context, DeviceAttribute deviceAttribute) {
        Object objB = o4.b().b(context, deviceAttribute);
        if (objB instanceof String) {
            return (String) objB;
        }
        o7.a(DataRecordKey.PLATFORM, "Device Attribute %s is not of type String.", deviceAttribute.toString());
        throw new RuntimeException("Incorrectly called getDeviceAttribute in Platform.  Try calling hasDeviceAttribute.");
    }
}
