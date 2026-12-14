package aws.smithy.kotlin.runtime.io;

import java.io.Closeable;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkManagedCloseable.kt */
/* JADX INFO: loaded from: classes22.dex */
public class SdkManagedCloseable extends SdkManagedBase {
    public final Closeable closeable;

    public SdkManagedCloseable(Closeable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        this.closeable = closeable;
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkManagedBase, aws.smithy.kotlin.runtime.io.SdkManaged
    public final boolean unshare() throws IOException {
        boolean zUnshare = super.unshare();
        if (zUnshare) {
            this.closeable.close();
        }
        return zUnshare;
    }
}
