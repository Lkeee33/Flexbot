package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.1.0 */
/* JADX INFO: loaded from: classes8.dex */
public class ListenerHolders {
    public final Set zaa = Collections.newSetFromMap(new WeakHashMap());

    @NonNull
    public static <L> ListenerHolder<L> createListenerHolder(@NonNull L l2, @NonNull Looper looper, @NonNull String str) {
        Preconditions.checkNotNull(l2, "Listener must not be null");
        Preconditions.checkNotNull(looper, "Looper must not be null");
        Preconditions.checkNotNull(str, "Listener type must not be null");
        return new ListenerHolder<>(l2, looper, str);
    }

    @NonNull
    public static <L> ListenerHolder<L> createListenerHolder(@NonNull L l2, @NonNull Executor executor, @NonNull String str) {
        Preconditions.checkNotNull(l2, "Listener must not be null");
        Preconditions.checkNotNull(executor, "Executor must not be null");
        Preconditions.checkNotNull(str, "Listener type must not be null");
        return new ListenerHolder<>(l2, executor, str);
    }

    @NonNull
    public static <L> ListenerHolder.ListenerKey<L> createListenerKey(@NonNull L l2, @NonNull String str) {
        Preconditions.checkNotNull(l2, "Listener must not be null");
        Preconditions.checkNotNull(str, "Listener type must not be null");
        Preconditions.checkNotEmpty(str, "Listener type must not be empty");
        return new ListenerHolder.ListenerKey<>(l2, str);
    }
}
