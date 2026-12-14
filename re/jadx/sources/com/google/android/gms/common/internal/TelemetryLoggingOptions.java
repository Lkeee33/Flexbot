package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class TelemetryLoggingOptions implements Api.ApiOptions {

    @NonNull
    public static final TelemetryLoggingOptions zaa;

    @Nullable
    public final String zab;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
    public static class Builder {

        @Nullable
        public String zaa;

        private Builder() {
        }
    }

    static {
        Builder builder = builder();
        builder.getClass();
        zaa = new TelemetryLoggingOptions(builder.zaa);
    }

    public /* synthetic */ TelemetryLoggingOptions(String str) {
        this.zab = str;
    }

    @NonNull
    public static Builder builder() {
        return new Builder();
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof TelemetryLoggingOptions) {
            return Objects.equal(this.zab, ((TelemetryLoggingOptions) obj).zab);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zab);
    }
}
