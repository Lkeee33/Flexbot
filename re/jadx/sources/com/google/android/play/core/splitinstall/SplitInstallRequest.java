package com.google.android.play.core.splitinstall;

import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class SplitInstallRequest {
    public final ArrayList zza;
    public final ArrayList zzb;

    /* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
    public static class Builder {
        public final ArrayList zza = new ArrayList();
        public final ArrayList zzb = new ArrayList();

        private Builder() {
        }

        public /* synthetic */ Builder(int i2) {
        }
    }

    public /* synthetic */ SplitInstallRequest(Builder builder) {
        this.zza = new ArrayList(builder.zza);
        this.zzb = new ArrayList(builder.zzb);
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(0);
    }

    public final String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", this.zza, this.zzb);
    }
}
