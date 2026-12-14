package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.HandlerExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public final class ListenerHolder<L> {
    public final Executor zaa;

    @Nullable
    public volatile Object zab;

    @Nullable
    public volatile ListenerKey zac;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
    public static final class ListenerKey<L> {
        public final Object zaa;
        public final String zab;

        public ListenerKey(L l2, String str) {
            this.zaa = l2;
            this.zab = str;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ListenerKey)) {
                return false;
            }
            ListenerKey listenerKey = (ListenerKey) obj;
            return this.zaa == listenerKey.zaa && this.zab.equals(listenerKey.zab);
        }

        public final int hashCode() {
            return this.zab.hashCode() + (System.identityHashCode(this.zaa) * 31);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
    public interface Notifier<L> {
        void notifyListener(@NonNull L l2);
    }

    public ListenerHolder(@NonNull Object obj, @NonNull Looper looper, @NonNull String str) {
        this.zaa = new HandlerExecutor(looper);
        this.zab = Preconditions.checkNotNull(obj, "Listener must not be null");
        this.zac = new ListenerKey(obj, Preconditions.checkNotEmpty(str));
    }

    public ListenerHolder(@NonNull Object obj, @NonNull Executor executor, @NonNull String str) {
        this.zaa = (Executor) Preconditions.checkNotNull(executor, "Executor must not be null");
        this.zab = Preconditions.checkNotNull(obj, "Listener must not be null");
        this.zac = new ListenerKey(obj, Preconditions.checkNotEmpty(str));
    }
}
