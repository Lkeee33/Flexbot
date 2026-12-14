package com.iloq.sdk.plus.api.data;

import a.B;
import a.D$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class EnvironmentSetup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f3355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3356c;

    public EnvironmentSetup(String linkUrl, List<String> serviceUrls, List<String> list) {
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        Intrinsics.checkNotNullParameter(serviceUrls, "serviceUrls");
        this.f3354a = linkUrl;
        this.f3355b = serviceUrls;
        this.f3356c = list;
    }

    public static EnvironmentSetup copy$default(EnvironmentSetup environmentSetup, String linkUrl, List serviceUrls, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            linkUrl = environmentSetup.f3354a;
        }
        if ((i2 & 2) != 0) {
            serviceUrls = environmentSetup.f3355b;
        }
        if ((i2 & 4) != 0) {
            list = environmentSetup.f3356c;
        }
        environmentSetup.getClass();
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        Intrinsics.checkNotNullParameter(serviceUrls, "serviceUrls");
        return new EnvironmentSetup(linkUrl, serviceUrls, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnvironmentSetup)) {
            return false;
        }
        EnvironmentSetup environmentSetup = (EnvironmentSetup) obj;
        return Intrinsics.areEqual(this.f3354a, environmentSetup.f3354a) && Intrinsics.areEqual(this.f3355b, environmentSetup.f3355b) && Intrinsics.areEqual(this.f3356c, environmentSetup.f3356c);
    }

    public final int hashCode() {
        int iA = B.a(this.f3355b, this.f3354a.hashCode() * 31, 31);
        List list = this.f3356c;
        return iA + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return D$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("EnvironmentSetup(linkUrl=", this.f3354a, ", serviceUrls=", ", keyProgrammingGatewayBaseUrls=", this.f3355b), this.f3356c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
