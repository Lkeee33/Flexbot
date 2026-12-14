package aws.sdk.kotlin.runtime.http;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AwsUserAgentMetadata.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ExecutionEnvMetadata {
    public final String name;

    public ExecutionEnvMetadata(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public static ExecutionEnvMetadata copy$default(ExecutionEnvMetadata executionEnvMetadata, String name, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            name = executionEnvMetadata.name;
        }
        executionEnvMetadata.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        return new ExecutionEnvMetadata(name);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ExecutionEnvMetadata) && Intrinsics.areEqual(this.name, ((ExecutionEnvMetadata) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode();
    }

    public final String toString() {
        return AwsUserAgentMetadataKt.uaPair$default("exec-env", this.name, null, 4, null);
    }
}
