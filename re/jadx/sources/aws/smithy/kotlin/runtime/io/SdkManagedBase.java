package aws.smithy.kotlin.runtime.io;

import kotlin.Metadata;

/* JADX INFO: compiled from: SdkManaged.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/io/SdkManagedBase;", "Laws/smithy/kotlin/runtime/io/SdkManaged;", "<init>", "()V", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class SdkManagedBase implements SdkManaged {
    public final SdkManagedBase$state$1 state = new SdkManagedBase$state$1();

    @Override // aws.smithy.kotlin.runtime.io.SdkManaged
    public final void share() {
        synchronized (this.state) {
            SdkManagedBase$state$1 sdkManagedBase$state$1 = this.state;
            if (sdkManagedBase$state$1.isUnshared) {
                throw new IllegalStateException("caller attempted to share() a fully unshared object");
            }
            sdkManagedBase$state$1.shareCount++;
        }
    }

    @Override // aws.smithy.kotlin.runtime.io.SdkManaged
    public boolean unshare() {
        synchronized (this.state) {
            SdkManagedBase$state$1 sdkManagedBase$state$1 = this.state;
            if (sdkManagedBase$state$1.isUnshared) {
                return false;
            }
            int i2 = sdkManagedBase$state$1.shareCount - 1;
            sdkManagedBase$state$1.shareCount = i2;
            if (i2 > 0) {
                return false;
            }
            sdkManagedBase$state$1.isUnshared = true;
            return true;
        }
    }
}
