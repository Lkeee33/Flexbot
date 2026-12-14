package aws.sdk.kotlin.runtime.auth.credentials.profile;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileChain.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class RoleArn {
    public final String externalId;
    public final String roleArn;
    public final String sessionName;
    public final RoleArnSource source;

    public RoleArn(String roleArn, RoleArnSource roleArnSource, String str, String str2) {
        Intrinsics.checkNotNullParameter(roleArn, "roleArn");
        this.roleArn = roleArn;
        this.source = roleArnSource;
        this.sessionName = str;
        this.externalId = str2;
    }

    public static RoleArn copy$default(RoleArn roleArn, String roleArn2, RoleArnSource roleArnSource, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            roleArn2 = roleArn.roleArn;
        }
        if ((i2 & 2) != 0) {
            roleArnSource = roleArn.source;
        }
        if ((i2 & 4) != 0) {
            str = roleArn.sessionName;
        }
        if ((i2 & 8) != 0) {
            str2 = roleArn.externalId;
        }
        roleArn.getClass();
        Intrinsics.checkNotNullParameter(roleArn2, "roleArn");
        return new RoleArn(roleArn2, roleArnSource, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RoleArn)) {
            return false;
        }
        RoleArn roleArn = (RoleArn) obj;
        return Intrinsics.areEqual(this.roleArn, roleArn.roleArn) && this.source == roleArn.source && Intrinsics.areEqual(this.sessionName, roleArn.sessionName) && Intrinsics.areEqual(this.externalId, roleArn.externalId);
    }

    public final int hashCode() {
        int iHashCode = this.roleArn.hashCode() * 31;
        RoleArnSource roleArnSource = this.source;
        int iHashCode2 = (iHashCode + (roleArnSource == null ? 0 : roleArnSource.hashCode())) * 31;
        String str = this.sessionName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.externalId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoleArn(roleArn=");
        sb.append(this.roleArn);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", sessionName=");
        sb.append(this.sessionName);
        sb.append(", externalId=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.externalId, sb);
    }
}
