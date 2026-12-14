package com.amazon.identity.auth.device;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f1024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1025b;

    public ac(Long l2, String str) {
        this.f1024a = l2;
        this.f1025b = str;
    }

    public final String a() {
        return this.f1025b;
    }

    public final Long b() {
        return this.f1024a;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ac)) {
            return false;
        }
        ac acVar = (ac) obj;
        String str = this.f1025b;
        if (str == null) {
            zEquals = acVar.f1025b == null;
        } else {
            zEquals = str.equals(acVar.f1025b);
        }
        if (!zEquals) {
            return false;
        }
        if (this.f1024a == null) {
            return acVar.f1025b == null;
        }
        return this.f1025b.equals(acVar.f1025b);
    }

    public final int hashCode() {
        String str = this.f1025b;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        Long l2 = this.f1024a;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        Long l2 = this.f1024a;
        return Camera2CameraImpl$$ExternalSyntheticOutline1.m("Version: ", l2 == null ? StandardDeliveryMetrics.NONE : l2.toString(), ", ComponentId: ", this.f1025b);
    }
}
