package com.amazon.rabbit.android.communication.brics;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdatesGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/UpdatesGate;", "Lcom/amazon/rabbit/android/communication/brics/ConversationCoordinatorUpdatesGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isEnabled", "", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UpdatesGate implements ConversationCoordinatorUpdatesGate {
    private final WeblabManager weblabManager;

    public UpdatesGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.android.communication.brics.ConversationCoordinatorUpdatesGate
    public boolean isEnabled() {
        return !this.weblabManager.isTreatment(Weblab.DISABLE_CONVERSATION_COORDINATOR_UPDATES, new String[0]);
    }
}
