package aws.smithy.kotlin.runtime.io;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkManagedGroup.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SdkManagedGroupKt {
    public static final void addIfManaged(SdkManagedGroup sdkManagedGroup, Object resource) {
        Intrinsics.checkNotNullParameter(sdkManagedGroup, "<this>");
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (resource instanceof SdkManaged) {
            SdkManaged resource2 = (SdkManaged) resource;
            sdkManagedGroup.getClass();
            Intrinsics.checkNotNullParameter(resource2, "resource");
            resource2.share();
            sdkManagedGroup.resources.add(resource2);
        }
    }
}
