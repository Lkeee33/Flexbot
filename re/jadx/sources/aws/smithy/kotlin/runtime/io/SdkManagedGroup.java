package aws.smithy.kotlin.runtime.io;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkManagedGroup.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Laws/smithy/kotlin/runtime/io/SdkManagedGroup;", "", "runtime-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SdkManagedGroup {
    public final ArrayList resources;

    public SdkManagedGroup() {
        this(null);
    }

    public SdkManagedGroup(Object obj) {
        ArrayList resources = new ArrayList();
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.resources = resources;
    }

    public final void unshareAll() {
        Iterator it = this.resources.iterator();
        while (it.hasNext()) {
            ((SdkManaged) it.next()).unshare();
        }
    }
}
