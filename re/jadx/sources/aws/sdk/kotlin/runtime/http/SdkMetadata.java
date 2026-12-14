package aws.sdk.kotlin.runtime.http;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AwsUserAgentMetadata.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SdkMetadata {
    public final String name;
    public final String version;

    public SdkMetadata(String name, String version) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        this.name = name;
        this.version = version;
    }

    public static SdkMetadata copy$default(SdkMetadata sdkMetadata, String name, String version, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = sdkMetadata.name;
        }
        if ((i2 & 2) != 0) {
            version = sdkMetadata.version;
        }
        sdkMetadata.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        return new SdkMetadata(name, version);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkMetadata)) {
            return false;
        }
        SdkMetadata sdkMetadata = (SdkMetadata) obj;
        return Intrinsics.areEqual(this.name, sdkMetadata.name) && Intrinsics.areEqual(this.version, sdkMetadata.version);
    }

    public final int hashCode() {
        return this.version.hashCode() + (this.name.hashCode() * 31);
    }

    public final String toString() {
        return AwsUserAgentMetadataKt.uaPair$default("aws-sdk-" + this.name, this.version, null, 4, null);
    }
}
