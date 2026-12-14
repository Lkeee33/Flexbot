package aws.sdk.kotlin.runtime.endpoint.functions;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Functions.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Laws/sdk/kotlin/runtime/endpoint/functions/PartitionConfig;", "", "aws-endpoint"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PartitionConfig {
    public final String dnsSuffix;
    public final String dualStackDnsSuffix;
    public final String implicitGlobalRegion;
    public final String name;
    public final Boolean supportsDualStack;
    public final Boolean supportsFIPS;

    public PartitionConfig() {
        this(0);
    }

    public /* synthetic */ PartitionConfig(int i2) {
        this(null, null, null, null, null, null);
    }

    public PartitionConfig(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4) {
        this.name = str;
        this.dnsSuffix = str2;
        this.dualStackDnsSuffix = str3;
        this.supportsFIPS = bool;
        this.supportsDualStack = bool2;
        this.implicitGlobalRegion = str4;
    }

    public static PartitionConfig copy$default(PartitionConfig partitionConfig, String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = partitionConfig.name;
        }
        if ((i2 & 2) != 0) {
            str2 = partitionConfig.dnsSuffix;
        }
        if ((i2 & 4) != 0) {
            str3 = partitionConfig.dualStackDnsSuffix;
        }
        if ((i2 & 8) != 0) {
            bool = partitionConfig.supportsFIPS;
        }
        if ((i2 & 16) != 0) {
            bool2 = partitionConfig.supportsDualStack;
        }
        if ((i2 & 32) != 0) {
            str4 = partitionConfig.implicitGlobalRegion;
        }
        String str5 = str4;
        partitionConfig.getClass();
        Boolean bool3 = bool2;
        String str6 = str3;
        return new PartitionConfig(str, str2, str6, bool, bool3, str5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartitionConfig)) {
            return false;
        }
        PartitionConfig partitionConfig = (PartitionConfig) obj;
        return Intrinsics.areEqual(this.name, partitionConfig.name) && Intrinsics.areEqual(this.dnsSuffix, partitionConfig.dnsSuffix) && Intrinsics.areEqual(this.dualStackDnsSuffix, partitionConfig.dualStackDnsSuffix) && Intrinsics.areEqual(this.supportsFIPS, partitionConfig.supportsFIPS) && Intrinsics.areEqual(this.supportsDualStack, partitionConfig.supportsDualStack) && Intrinsics.areEqual(this.implicitGlobalRegion, partitionConfig.implicitGlobalRegion);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.dnsSuffix;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dualStackDnsSuffix;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.supportsFIPS;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.supportsDualStack;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.implicitGlobalRegion;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PartitionConfig(name=");
        sb.append(this.name);
        sb.append(", dnsSuffix=");
        sb.append(this.dnsSuffix);
        sb.append(", dualStackDnsSuffix=");
        sb.append(this.dualStackDnsSuffix);
        sb.append(", supportsFIPS=");
        sb.append(this.supportsFIPS);
        sb.append(", supportsDualStack=");
        sb.append(this.supportsDualStack);
        sb.append(", implicitGlobalRegion=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.implicitGlobalRegion, sb);
    }
}
