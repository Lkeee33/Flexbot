package com.iloq.sdk.plus.api.data;

import a.AbstractC0737c;
import a.B;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class SharedAccessRights {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ShareAccessRightsStatus f3412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f3413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3414f;

    public SharedAccessRights(String shareId, String email, String nickname, ShareAccessRightsStatus shareStatus, List<Role.AccessPoint> accessPoints, boolean z2) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(shareStatus, "shareStatus");
        Intrinsics.checkNotNullParameter(accessPoints, "accessPoints");
        this.f3409a = shareId;
        this.f3410b = email;
        this.f3411c = nickname;
        this.f3412d = shareStatus;
        this.f3413e = accessPoints;
        this.f3414f = z2;
    }

    public static SharedAccessRights copy$default(SharedAccessRights sharedAccessRights, String shareId, String email, String nickname, ShareAccessRightsStatus shareStatus, List accessPoints, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            shareId = sharedAccessRights.f3409a;
        }
        if ((i2 & 2) != 0) {
            email = sharedAccessRights.f3410b;
        }
        if ((i2 & 4) != 0) {
            nickname = sharedAccessRights.f3411c;
        }
        if ((i2 & 8) != 0) {
            shareStatus = sharedAccessRights.f3412d;
        }
        if ((i2 & 16) != 0) {
            accessPoints = sharedAccessRights.f3413e;
        }
        if ((i2 & 32) != 0) {
            z2 = sharedAccessRights.f3414f;
        }
        boolean z3 = z2;
        sharedAccessRights.getClass();
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(shareStatus, "shareStatus");
        Intrinsics.checkNotNullParameter(accessPoints, "accessPoints");
        List list = accessPoints;
        String str = nickname;
        return new SharedAccessRights(shareId, email, str, shareStatus, list, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedAccessRights)) {
            return false;
        }
        SharedAccessRights sharedAccessRights = (SharedAccessRights) obj;
        return Intrinsics.areEqual(this.f3409a, sharedAccessRights.f3409a) && Intrinsics.areEqual(this.f3410b, sharedAccessRights.f3410b) && Intrinsics.areEqual(this.f3411c, sharedAccessRights.f3411c) && this.f3412d == sharedAccessRights.f3412d && Intrinsics.areEqual(this.f3413e, sharedAccessRights.f3413e) && this.f3414f == sharedAccessRights.f3414f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3414f) + B.a(this.f3413e, (this.f3412d.hashCode() + AbstractC0737c.a(this.f3411c, AbstractC0737c.a(this.f3410b, this.f3409a.hashCode() * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SharedAccessRights(shareId=", this.f3409a, ", email=", this.f3410b, ", nickname=");
        sbM.append(this.f3411c);
        sbM.append(", shareStatus=");
        sbM.append(this.f3412d);
        sbM.append(", accessPoints=");
        sbM.append(this.f3413e);
        sbM.append(", isSharedByMe=");
        sbM.append(this.f3414f);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
