package com.amazon.driversafety.enforcement.models;

import android.os.Parcel;
import java.util.UUID;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class EnforcementMetadata$$ExternalSyntheticOutline0 {
    public static String m(String str, String str2, UUID uuid) {
        return str + uuid + str2;
    }

    public static void m(Parcel parcel, int i2, Integer num) {
        parcel.writeInt(i2);
        parcel.writeInt(num.intValue());
    }
}
