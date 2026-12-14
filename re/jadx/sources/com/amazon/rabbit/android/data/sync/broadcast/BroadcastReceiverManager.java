package com.amazon.rabbit.android.data.sync.broadcast;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.RLog;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BroadcastReceiverManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/broadcast/BroadcastReceiverManager;", "", "", "Lcom/amazon/rabbit/android/data/sync/broadcast/RabbitBroadcastReceiver;", "broadcastReceivers", "<init>", "(Ljava/util/Set;)V", "", "registerAllReceivers", "()V", "unregisterAllReceivers", "Ljava/util/Set;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BroadcastReceiverManager {
    public static final int $stable = 8;
    private final Set<RabbitBroadcastReceiver> broadcastReceivers;

    @Inject
    public BroadcastReceiverManager(Set<RabbitBroadcastReceiver> broadcastReceivers) {
        Intrinsics.checkNotNullParameter(broadcastReceivers, "broadcastReceivers");
        this.broadcastReceivers = broadcastReceivers;
    }

    public final void registerAllReceivers() {
        for (RabbitBroadcastReceiver rabbitBroadcastReceiver : this.broadcastReceivers) {
            try {
                rabbitBroadcastReceiver.register();
            } catch (Throwable th) {
                RLog.wtf("BroadcastReceiverManager", "Error occurred while registering " + rabbitBroadcastReceiver.getTag() + InstructionFileId.DOT, th);
            }
        }
    }

    public final void unregisterAllReceivers() {
        for (RabbitBroadcastReceiver rabbitBroadcastReceiver : this.broadcastReceivers) {
            try {
                rabbitBroadcastReceiver.unregister();
            } catch (Throwable th) {
                TextInclusionStrategy$Companion$$ExternalSyntheticLambda0.m("Error occurred while unregistering ", rabbitBroadcastReceiver.getTag(), InstructionFileId.DOT, th, "BroadcastReceiverManager");
            }
        }
    }
}
