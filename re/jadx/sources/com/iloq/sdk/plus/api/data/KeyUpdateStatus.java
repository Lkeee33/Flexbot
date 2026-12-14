package com.iloq.sdk.plus.api.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes16.dex */
public abstract class KeyUpdateStatus {

    public static final class Failed extends KeyUpdateStatus {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final KeyUpdateFailureReason f3361a;

        public Failed(KeyUpdateFailureReason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f3361a = reason;
        }

        public static Failed copy$default(Failed failed, KeyUpdateFailureReason reason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reason = failed.f3361a;
            }
            failed.getClass();
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failed(reason);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Failed) && this.f3361a == ((Failed) obj).f3361a;
        }

        public final int hashCode() {
            return this.f3361a.hashCode();
        }

        public final String toString() {
            return "Failed(reason=" + this.f3361a + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/iloq/sdk/plus/api/data/KeyUpdateStatus$Successful;", "Lcom/iloq/sdk/plus/api/data/KeyUpdateStatus;", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Successful extends KeyUpdateStatus {
        public static final Successful INSTANCE = new Successful();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Successful);
        }

        public final int hashCode() {
            return -2043762982;
        }

        public final String toString() {
            return "Successful";
        }
    }
}
