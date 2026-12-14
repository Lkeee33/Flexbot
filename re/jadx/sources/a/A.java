package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.B f167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f169d;

    public A(String customerSystemId, i.B registrationState, String deviceName, Long l2) {
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(registrationState, "registrationState");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.f166a = customerSystemId;
        this.f167b = registrationState;
        this.f168c = deviceName;
        this.f169d = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return Intrinsics.areEqual(this.f166a, a2.f166a) && this.f167b == a2.f167b && Intrinsics.areEqual(this.f168c, a2.f168c) && Intrinsics.areEqual(this.f169d, a2.f169d);
    }

    public final int hashCode() {
        int iA = AbstractC0737c.a(this.f168c, (this.f167b.hashCode() + (this.f166a.hashCode() * 31)) * 31, 31);
        Long l2 = this.f169d;
        return iA + (l2 == null ? 0 : l2.hashCode());
    }

    public final String toString() {
        return "DeviceRegistrationStateEntity(customerSystemId=" + this.f166a + ", registrationState=" + this.f167b + ", deviceName=" + this.f168c + ", validFrom=" + this.f169d + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
