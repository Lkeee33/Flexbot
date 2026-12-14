package com.google.protobuf;

import android.credentials.CreateCredentialException;
import java.util.ArrayList;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class DescriptorProtos$$ExternalSyntheticOutline0 {
    public static int m(ArrayList arrayList, int i2, int i3) {
        return (arrayList.hashCode() + i2) * i3;
    }

    public static /* bridge */ /* synthetic */ CreateCredentialException m(Object obj) {
        return (CreateCredentialException) obj;
    }

    public static Object m(int i2) {
        return DescriptorProtos.getDescriptor().getMessageTypes().get(i2);
    }

    public static void m(int i2, String str, String str2, StringBuilder sb, boolean z2) {
        sb.append(z2);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }
}
