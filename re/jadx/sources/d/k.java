package d;

import a.AbstractC0737c;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class k extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7803c;

    public k(String customerSystemId, String deviceName, long j2) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.f7801a = customerSystemId;
        this.f7802b = deviceName;
        this.f7803c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.areEqual(this.f7801a, kVar.f7801a) && Intrinsics.areEqual(this.f7802b, kVar.f7802b) && this.f7803c == kVar.f7803c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7803c) + AbstractC0737c.a(this.f7802b, this.f7801a.hashCode() * 31, 31);
    }

    public final String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.f7803c, CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("RegistrationPending(customerSystemId=", this.f7801a, ", deviceName=", this.f7802b, ", validFrom="));
    }
}
