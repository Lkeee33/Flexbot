package com.amazon.rabbit.android.data.sync.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/broadcast/AbstractRabbitBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "Lcom/amazon/rabbit/android/data/sync/broadcast/RabbitBroadcastReceiver;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "getIntentFilter", "Landroid/content/IntentFilter;", "register", "", "unregister", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AbstractRabbitBroadcastReceiver extends BroadcastReceiver implements RabbitBroadcastReceiver {
    public static final int $stable = 8;
    private final Context context;

    public AbstractRabbitBroadcastReceiver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public abstract IntentFilter getIntentFilter();

    @Override // com.amazon.rabbit.android.data.sync.broadcast.RabbitBroadcastReceiver
    public void register() {
        ContextCompat.registerReceiver(this.context, this, getIntentFilter(), 4);
    }

    @Override // com.amazon.rabbit.android.data.sync.broadcast.RabbitBroadcastReceiver
    public void unregister() {
        this.context.unregisterReceiver(this);
    }
}
