package com.google.android.play.core.integrity;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.zzw;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public interface StandardIntegrityManager {

    /* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
    public static abstract class PrepareIntegrityTokenRequest {

        /* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
        public static abstract class Builder {
            public abstract f setCloudProjectNumber(long j2);
        }

        public static Builder builder() {
            return new f();
        }

        public abstract long a();
    }

    /* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
    public static abstract class StandardIntegrityToken {
        public abstract String token();
    }

    /* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
    public interface StandardIntegrityTokenProvider {
        zzw request(StandardIntegrityTokenRequest standardIntegrityTokenRequest);
    }

    /* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
    public static abstract class StandardIntegrityTokenRequest {

        /* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
        public static abstract class Builder {
            public abstract i setRequestHash(@Nullable String str);
        }

        public static Builder builder() {
            return new i();
        }

        @Nullable
        public abstract String a();
    }

    Task<StandardIntegrityTokenProvider> prepareIntegrityToken(PrepareIntegrityTokenRequest prepareIntegrityTokenRequest);
}
