package com.iloq.sdk.plus.api.data;

import a.AbstractC0737c;
import a.B;
import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.ion.IonBufferConfiguration$Builder$$ExternalSyntheticLambda4;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public final class Role {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RoleType f3379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Premises f3381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f3384g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f3385h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RolePermissions f3386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f3387j;

    public static final class AccessPoint {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RoleAccessRight f3388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3390c;

        public AccessPoint(RoleAccessRight accessRight, String id, String name) {
            Intrinsics.checkNotNullParameter(accessRight, "accessRight");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.f3388a = accessRight;
            this.f3389b = id;
            this.f3390c = name;
        }

        public static AccessPoint copy$default(AccessPoint accessPoint, RoleAccessRight accessRight, String id, String name, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                accessRight = accessPoint.f3388a;
            }
            if ((i2 & 2) != 0) {
                id = accessPoint.f3389b;
            }
            if ((i2 & 4) != 0) {
                name = accessPoint.f3390c;
            }
            accessPoint.getClass();
            Intrinsics.checkNotNullParameter(accessRight, "accessRight");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            return new AccessPoint(accessRight, id, name);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AccessPoint)) {
                return false;
            }
            AccessPoint accessPoint = (AccessPoint) obj;
            return Intrinsics.areEqual(this.f3388a, accessPoint.f3388a) && Intrinsics.areEqual(this.f3389b, accessPoint.f3389b) && Intrinsics.areEqual(this.f3390c, accessPoint.f3390c);
        }

        public final int hashCode() {
            return this.f3390c.hashCode() + AbstractC0737c.a(this.f3389b, this.f3388a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AccessPoint(accessRight=");
            sb.append(this.f3388a);
            sb.append(", id=");
            sb.append(this.f3389b);
            sb.append(", name=");
            return G$$ExternalSyntheticOutline0.m(sb, this.f3390c, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    public static final class RoleAccessRight {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final RoleAccessRightType f3392b;

        public RoleAccessRight(String id, RoleAccessRightType roleAccessRightType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(roleAccessRightType, "roleAccessRightType");
            this.f3391a = id;
            this.f3392b = roleAccessRightType;
        }

        public static RoleAccessRight copy$default(RoleAccessRight roleAccessRight, String id, RoleAccessRightType roleAccessRightType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                id = roleAccessRight.f3391a;
            }
            if ((i2 & 2) != 0) {
                roleAccessRightType = roleAccessRight.f3392b;
            }
            roleAccessRight.getClass();
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(roleAccessRightType, "roleAccessRightType");
            return new RoleAccessRight(id, roleAccessRightType);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RoleAccessRight)) {
                return false;
            }
            RoleAccessRight roleAccessRight = (RoleAccessRight) obj;
            return Intrinsics.areEqual(this.f3391a, roleAccessRight.f3391a) && this.f3392b == roleAccessRight.f3392b;
        }

        public final int hashCode() {
            return this.f3392b.hashCode() + (this.f3391a.hashCode() * 31);
        }

        public final String toString() {
            return "RoleAccessRight(id=" + this.f3391a + ", roleAccessRightType=" + this.f3392b + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.iloq.sdk.plus.api.data.Role$RoleAccessRightType[], still in use, count: 1, list:
      (r0v1 com.iloq.sdk.plus.api.data.Role$RoleAccessRightType[]) from 0x0024: INVOKE (r0v1 com.iloq.sdk.plus.api.data.Role$RoleAccessRightType[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>[]):kotlin.enums.EnumEntries<E extends java.lang.Enum<E>> (m), WRAPPED]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/iloq/sdk/plus/api/data/Role$RoleAccessRightType;", "", "Unique", "Common", "Unknown", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RoleAccessRightType {
        Unique,
        Common,
        Unknown;


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f3394b;

        static {
            f3394b = EnumEntriesKt.enumEntries(roleAccessRightTypeArr);
        }

        public RoleAccessRightType() {
            super(str, i);
        }

        public static EnumEntries<RoleAccessRightType> getEntries() {
            return f3394b;
        }

        public static RoleAccessRightType valueOf(String str) {
            return (RoleAccessRightType) Enum.valueOf(RoleAccessRightType.class, str);
        }

        public static RoleAccessRightType[] values() {
            return (RoleAccessRightType[]) f3393a.clone();
        }
    }

    public static final class RolePermissions {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f3395a;

        public RolePermissions(boolean z2) {
            this.f3395a = z2;
        }

        public static RolePermissions copy$default(RolePermissions rolePermissions, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = rolePermissions.f3395a;
            }
            rolePermissions.getClass();
            return new RolePermissions(z2);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RolePermissions) && this.f3395a == ((RolePermissions) obj).f3395a;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f3395a);
        }

        public final String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("RolePermissions(canShareAccess=", CrashDetailKeys.CLOSED_PARENTHESIS, this.f3395a);
        }
    }

    public Role(String id, RoleType type, String name, Premises premises, String customerSystemId, String customerSystemName, List<String> linkedRoleIds, List<Object> keyInfo, RolePermissions permissions, List<AccessPoint> accessPoints) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(customerSystemName, "customerSystemName");
        Intrinsics.checkNotNullParameter(linkedRoleIds, "linkedRoleIds");
        Intrinsics.checkNotNullParameter(keyInfo, "keyInfo");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(accessPoints, "accessPoints");
        this.f3378a = id;
        this.f3379b = type;
        this.f3380c = name;
        this.f3381d = premises;
        this.f3382e = customerSystemId;
        this.f3383f = customerSystemName;
        this.f3384g = linkedRoleIds;
        this.f3385h = keyInfo;
        this.f3386i = permissions;
        this.f3387j = accessPoints;
    }

    public static Role copy$default(Role role, String id, RoleType type, String name, Premises premises, String customerSystemId, String customerSystemName, List linkedRoleIds, List keyInfo, RolePermissions permissions, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            id = role.f3378a;
        }
        if ((i2 & 2) != 0) {
            type = role.f3379b;
        }
        if ((i2 & 4) != 0) {
            name = role.f3380c;
        }
        if ((i2 & 8) != 0) {
            premises = role.f3381d;
        }
        if ((i2 & 16) != 0) {
            customerSystemId = role.f3382e;
        }
        if ((i2 & 32) != 0) {
            customerSystemName = role.f3383f;
        }
        if ((i2 & 64) != 0) {
            linkedRoleIds = role.f3384g;
        }
        if ((i2 & 128) != 0) {
            keyInfo = role.f3385h;
        }
        if ((i2 & 256) != 0) {
            permissions = role.f3386i;
        }
        if ((i2 & 512) != 0) {
            list = role.f3387j;
        }
        List accessPoints = list;
        role.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(customerSystemId, "customerSystemId");
        Intrinsics.checkNotNullParameter(customerSystemName, "customerSystemName");
        Intrinsics.checkNotNullParameter(linkedRoleIds, "linkedRoleIds");
        Intrinsics.checkNotNullParameter(keyInfo, "keyInfo");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(accessPoints, "accessPoints");
        List list2 = keyInfo;
        String str = customerSystemName;
        RolePermissions rolePermissions = permissions;
        List list3 = linkedRoleIds;
        String str2 = customerSystemId;
        String str3 = name;
        return new Role(id, type, str3, premises, str2, str, list3, list2, rolePermissions, accessPoints);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Role)) {
            return false;
        }
        Role role = (Role) obj;
        return Intrinsics.areEqual(this.f3378a, role.f3378a) && this.f3379b == role.f3379b && Intrinsics.areEqual(this.f3380c, role.f3380c) && Intrinsics.areEqual(this.f3381d, role.f3381d) && Intrinsics.areEqual(this.f3382e, role.f3382e) && Intrinsics.areEqual(this.f3383f, role.f3383f) && Intrinsics.areEqual(this.f3384g, role.f3384g) && Intrinsics.areEqual(this.f3385h, role.f3385h) && Intrinsics.areEqual(this.f3386i, role.f3386i) && Intrinsics.areEqual(this.f3387j, role.f3387j);
    }

    public final int hashCode() {
        int iA = AbstractC0737c.a(this.f3380c, (this.f3379b.hashCode() + (this.f3378a.hashCode() * 31)) * 31, 31);
        Premises premises = this.f3381d;
        return this.f3387j.hashCode() + J$$ExternalSyntheticOutline0.m(B.a(this.f3385h, B.a(this.f3384g, AbstractC0737c.a(this.f3383f, AbstractC0737c.a(this.f3382e, (iA + (premises == null ? 0 : premises.hashCode())) * 31, 31), 31), 31), 31), 31, this.f3386i.f3395a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Role(id=");
        sb.append(this.f3378a);
        sb.append(", type=");
        sb.append(this.f3379b);
        sb.append(", name=");
        sb.append(this.f3380c);
        sb.append(", premises=");
        sb.append(this.f3381d);
        sb.append(", customerSystemId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, this.f3382e, ", customerSystemName=", this.f3383f, ", linkedRoleIds=");
        IonBufferConfiguration$Builder$$ExternalSyntheticLambda4.m(sb, this.f3384g, ", keyInfo=", this.f3385h, ", permissions=");
        sb.append(this.f3386i);
        sb.append(", accessPoints=");
        sb.append(this.f3387j);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
