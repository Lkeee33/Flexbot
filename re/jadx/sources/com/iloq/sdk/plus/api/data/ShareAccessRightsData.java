package com.iloq.sdk.plus.api.data;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class ShareAccessRightsData {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3398c;

    public static final class AccessRightsData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f3400b;

        public AccessRightsData(String roleId, List<String> accessRights) {
            Intrinsics.checkNotNullParameter(roleId, "roleId");
            Intrinsics.checkNotNullParameter(accessRights, "accessRights");
            this.f3399a = roleId;
            this.f3400b = accessRights;
        }

        public static AccessRightsData copy$default(AccessRightsData accessRightsData, String roleId, List accessRights, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                roleId = accessRightsData.f3399a;
            }
            if ((i2 & 2) != 0) {
                accessRights = accessRightsData.f3400b;
            }
            accessRightsData.getClass();
            Intrinsics.checkNotNullParameter(roleId, "roleId");
            Intrinsics.checkNotNullParameter(accessRights, "accessRights");
            return new AccessRightsData(roleId, accessRights);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AccessRightsData)) {
                return false;
            }
            AccessRightsData accessRightsData = (AccessRightsData) obj;
            return Intrinsics.areEqual(this.f3399a, accessRightsData.f3399a) && Intrinsics.areEqual(this.f3400b, accessRightsData.f3400b);
        }

        public final int hashCode() {
            return this.f3400b.hashCode() + (this.f3399a.hashCode() * 31);
        }

        public final String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("AccessRightsData(roleId=", this.f3399a, ", accessRights=", CrashDetailKeys.CLOSED_PARENTHESIS, this.f3400b);
        }
    }

    public static final class ReceiverData {
        public static /* synthetic */ ReceiverData copy$default(ReceiverData receiverData, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                throw null;
            }
            int i3 = i2 & 2;
            throw null;
        }
    }

    public static final class SenderData {
        public static /* synthetic */ SenderData copy$default(SenderData senderData, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                throw null;
            }
            int i3 = i2 & 2;
            throw null;
        }
    }

    public ShareAccessRightsData(List sharedAccesses) {
        Intrinsics.checkNotNullParameter(null, "receiver");
        Intrinsics.checkNotNullParameter(null, "sender");
        Intrinsics.checkNotNullParameter(sharedAccesses, "sharedAccesses");
        this.f3398c = sharedAccesses;
    }

    public static ShareAccessRightsData copy$default(ShareAccessRightsData shareAccessRightsData, ReceiverData receiver, SenderData sender, List sharedAccesses, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            shareAccessRightsData.getClass();
            receiver = null;
        }
        if ((i2 & 2) != 0) {
            shareAccessRightsData.getClass();
            sender = null;
        }
        if ((i2 & 4) != 0) {
            sharedAccesses = shareAccessRightsData.f3398c;
        }
        shareAccessRightsData.getClass();
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(sharedAccesses, "sharedAccesses");
        new ShareAccessRightsData(sharedAccesses);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShareAccessRightsData) {
            return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f3398c, ((ShareAccessRightsData) obj).f3398c);
        }
        return false;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return j$a$$ExternalSyntheticOutline1.m("ShareAccessRightsData(receiver=null, sender=null, sharedAccesses=", CrashDetailKeys.CLOSED_PARENTHESIS, this.f3398c);
    }
}
