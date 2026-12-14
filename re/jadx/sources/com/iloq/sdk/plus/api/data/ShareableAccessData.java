package com.iloq.sdk.plus.api.data;

import a.AbstractC0737c;
import a.D$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class ShareableAccessData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3405c;

    public static final class AccessRightData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3408c;

        public AccessRightData(String id, String accessPointId, String accessPointName) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
            this.f3406a = id;
            this.f3407b = accessPointId;
            this.f3408c = accessPointName;
        }

        public static AccessRightData copy$default(AccessRightData accessRightData, String id, String accessPointId, String accessPointName, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                id = accessRightData.f3406a;
            }
            if ((i2 & 2) != 0) {
                accessPointId = accessRightData.f3407b;
            }
            if ((i2 & 4) != 0) {
                accessPointName = accessRightData.f3408c;
            }
            accessRightData.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
            Intrinsics.checkNotNullParameter(accessPointName, "accessPointName");
            return new AccessRightData(id, accessPointId, accessPointName);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AccessRightData)) {
                return false;
            }
            AccessRightData accessRightData = (AccessRightData) obj;
            return Intrinsics.areEqual(this.f3406a, accessRightData.f3406a) && Intrinsics.areEqual(this.f3407b, accessRightData.f3407b) && Intrinsics.areEqual(this.f3408c, accessRightData.f3408c);
        }

        public final int hashCode() {
            return this.f3408c.hashCode() + AbstractC0737c.a(this.f3407b, this.f3406a.hashCode() * 31, 31);
        }

        public final String toString() {
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("AccessRightData(id=", this.f3406a, ", accessPointId=", this.f3407b, ", accessPointName="), this.f3408c, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public ShareableAccessData(String privateRoleId, String roleId, List<AccessRightData> accessRights) {
        Intrinsics.checkNotNullParameter(privateRoleId, "privateRoleId");
        Intrinsics.checkNotNullParameter(roleId, "roleId");
        Intrinsics.checkNotNullParameter(accessRights, "accessRights");
        this.f3403a = privateRoleId;
        this.f3404b = roleId;
        this.f3405c = accessRights;
    }

    public static ShareableAccessData copy$default(ShareableAccessData shareableAccessData, String privateRoleId, String roleId, List accessRights, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            privateRoleId = shareableAccessData.f3403a;
        }
        if ((i2 & 2) != 0) {
            roleId = shareableAccessData.f3404b;
        }
        if ((i2 & 4) != 0) {
            accessRights = shareableAccessData.f3405c;
        }
        shareableAccessData.getClass();
        Intrinsics.checkNotNullParameter(privateRoleId, "privateRoleId");
        Intrinsics.checkNotNullParameter(roleId, "roleId");
        Intrinsics.checkNotNullParameter(accessRights, "accessRights");
        return new ShareableAccessData(privateRoleId, roleId, accessRights);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareableAccessData)) {
            return false;
        }
        ShareableAccessData shareableAccessData = (ShareableAccessData) obj;
        return Intrinsics.areEqual(this.f3403a, shareableAccessData.f3403a) && Intrinsics.areEqual(this.f3404b, shareableAccessData.f3404b) && Intrinsics.areEqual(this.f3405c, shareableAccessData.f3405c);
    }

    public final int hashCode() {
        return this.f3405c.hashCode() + AbstractC0737c.a(this.f3404b, this.f3403a.hashCode() * 31, 31);
    }

    public final String toString() {
        return D$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ShareableAccessData(privateRoleId=", this.f3403a, ", roleId=", this.f3404b, ", accessRights="), this.f3405c, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
