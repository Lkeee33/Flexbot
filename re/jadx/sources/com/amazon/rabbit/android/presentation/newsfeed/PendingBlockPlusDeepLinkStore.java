package com.amazon.rabbit.android.presentation.newsfeed;

import android.content.Intent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendingBlockPlusDeepLinkStore.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\nJ\r\u0010\u000b\u001a\u00020\bH\u0000¢\u0006\u0002\b\fR\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/presentation/newsfeed/PendingBlockPlusDeepLinkStore;", "", "<init>", "()V", BaseGmsClient.KEY_PENDING_INTENT, "Ljava/util/concurrent/atomic/AtomicReference;", "Landroid/content/Intent;", "record", "", "intent", "record$app_StandaloneDefaultPermProdRelease", "consume", "consume$app_StandaloneDefaultPermProdRelease", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PendingBlockPlusDeepLinkStore {
    public static final int $stable = 8;
    private final AtomicReference<Intent> pendingIntent = new AtomicReference<>(null);

    @Inject
    public PendingBlockPlusDeepLinkStore() {
    }

    public final boolean consume$app_StandaloneDefaultPermProdRelease() {
        Intent andSet = this.pendingIntent.getAndSet(null);
        if (andSet == null) {
            return false;
        }
        andSet.removeExtra(HomescreenActivity.EXTRA_BLOCK_PLUS_NOTIFICATION_TAP);
        return true;
    }

    public final boolean record$app_StandaloneDefaultPermProdRelease(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!intent.getBooleanExtra(HomescreenActivity.EXTRA_BLOCK_PLUS_NOTIFICATION_TAP, false)) {
            return false;
        }
        this.pendingIntent.set(intent);
        return true;
    }
}
