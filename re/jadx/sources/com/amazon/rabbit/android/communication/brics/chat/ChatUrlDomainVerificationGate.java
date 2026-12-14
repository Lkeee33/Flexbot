package com.amazon.rabbit.android.communication.brics.chat;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.withpersona.sdk2.commonmark.parser.Parser$Builder$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatUrlDomainVerificationGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/chat/ChatUrlDomainVerificationGate;", "Lcom/amazon/rabbit/android/communication/brics/chat/ChatUrlDomainGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isEnabled", "", "Companion", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChatUrlDomainVerificationGate implements ChatUrlDomainGate {
    private static final String TAG = "ChatUrlDomainVerificationGate";
    private final WeblabManager weblabManager;

    public ChatUrlDomainVerificationGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.android.communication.brics.chat.ChatUrlDomainGate
    public boolean isEnabled() {
        boolean zIsTreatment = this.weblabManager.isTreatment(ChatWeblab.INAPP_CHAT_VERIFY_URL_DOMAIN, new String[0]);
        Parser$Builder$$ExternalSyntheticLambda0.m("Chat URL domain verification enabled=", TAG, zIsTreatment);
        return zIsTreatment;
    }
}
