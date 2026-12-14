package aws.sdk.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.util.OsFamily;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AwsUserAgentMetadata.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class OsMetadata {
    public final OsFamily family;
    public final String version;

    /* JADX INFO: compiled from: AwsUserAgentMetadata.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OsFamily.values().length];
            try {
                iArr[OsFamily.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OsMetadata(OsFamily family, String str) {
        Intrinsics.checkNotNullParameter(family, "family");
        this.family = family;
        this.version = str;
    }

    public static OsMetadata copy$default(OsMetadata osMetadata, OsFamily family, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            family = osMetadata.family;
        }
        if ((i2 & 2) != 0) {
            str = osMetadata.version;
        }
        osMetadata.getClass();
        Intrinsics.checkNotNullParameter(family, "family");
        return new OsMetadata(family, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OsMetadata)) {
            return false;
        }
        OsMetadata osMetadata = (OsMetadata) obj;
        return this.family == osMetadata.family && Intrinsics.areEqual(this.version, osMetadata.version);
    }

    public final int hashCode() {
        int iHashCode = this.family.hashCode() * 31;
        String str = this.version;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        OsFamily osFamily = this.family;
        return AwsUserAgentMetadataKt.uaPair("os", iArr[osFamily.ordinal()] == 1 ? "other" : osFamily.toString(), this.version);
    }
}
