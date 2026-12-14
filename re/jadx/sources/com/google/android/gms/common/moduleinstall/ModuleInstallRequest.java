package com.google.android.gms.common.moduleinstall;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class ModuleInstallRequest {
    public final List zaa;
    public final boolean zad;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
    public static class Builder {
        public final ArrayList zaa = new ArrayList();
        public final boolean zab = true;
    }

    public /* synthetic */ ModuleInstallRequest(List list, boolean z2) {
        Preconditions.checkNotNull(list, "APIs must not be null.");
        Preconditions.checkArgument(!list.isEmpty(), "APIs must not be empty.");
        this.zaa = list;
        this.zad = z2;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }
}
