package a;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f222d;

    public V(String premisesId, List users, int i2, String customerSystemId) {
        Intrinsics.checkNotNullParameter(premisesId, "premisesId");
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        this.f219a = premisesId;
        this.f220b = users;
        this.f221c = i2;
        this.f222d = customerSystemId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v2 = (V) obj;
        return Intrinsics.areEqual(this.f219a, v2.f219a) && Intrinsics.areEqual(this.f220b, v2.f220b) && this.f221c == v2.f221c && Intrinsics.areEqual(this.f222d, v2.f222d);
    }

    public final int hashCode() {
        return this.f222d.hashCode() + F$$ExternalSyntheticOutline0.m(this.f221c, B.a(this.f220b, this.f219a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("PremisesUsersEntity(premisesId=", this.f219a, ", users=", ", keySharingQuotaRemaining=", this.f220b);
        sbM.append(this.f221c);
        sbM.append(", customerSystemId=");
        sbM.append(this.f222d);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
