package aws.sdk.kotlin.runtime.http;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AwsUserAgentMetadata.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class FrameworkMetadata {
    public static final Companion Companion = new Companion(0);
    public final String name;
    public final String version;

    /* JADX INFO: compiled from: AwsUserAgentMetadata.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/sdk/kotlin/runtime/http/FrameworkMetadata$Companion;", "", "<init>", "()V", "aws-http"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public FrameworkMetadata(String name, String version) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        this.name = name;
        this.version = version;
    }

    public static FrameworkMetadata copy$default(FrameworkMetadata frameworkMetadata, String name, String version, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = frameworkMetadata.name;
        }
        if ((i2 & 2) != 0) {
            version = frameworkMetadata.version;
        }
        frameworkMetadata.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        return new FrameworkMetadata(name, version);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameworkMetadata)) {
            return false;
        }
        FrameworkMetadata frameworkMetadata = (FrameworkMetadata) obj;
        return Intrinsics.areEqual(this.name, frameworkMetadata.name) && Intrinsics.areEqual(this.version, frameworkMetadata.version);
    }

    public final int hashCode() {
        return this.version.hashCode() + (this.name.hashCode() * 31);
    }

    public final String toString() {
        return AwsUserAgentMetadataKt.uaPair("lib", this.name, this.version);
    }
}
