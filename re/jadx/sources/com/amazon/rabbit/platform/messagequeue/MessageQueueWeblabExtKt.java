package com.amazon.rabbit.platform.messagequeue;

import com.amazon.rabbit.platform.MessageQueueWeblab;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageQueueWeblabExt.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"refactorForSendingMetrics", "", "Lcom/amazon/rabbit/platform/MessageQueueWeblab;", "MESSAGE_BUS_FIXES_WEBLAB", "", "messageBusFixesEnabled", "MessageQueue-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MessageQueueWeblabExtKt {
    public static final String MESSAGE_BUS_FIXES_WEBLAB = "MB_MESSAGEBUS_FIXES";

    public static final boolean messageBusFixesEnabled(MessageQueueWeblab messageQueueWeblab) {
        Intrinsics.checkNotNullParameter(messageQueueWeblab, "<this>");
        return messageQueueWeblab.isTreatment("MB_MESSAGEBUS_FIXES", null);
    }

    public static final boolean refactorForSendingMetrics(MessageQueueWeblab messageQueueWeblab) {
        Intrinsics.checkNotNullParameter(messageQueueWeblab, "<this>");
        return messageQueueWeblab.isTreatment("RABBIT_MESSAGE_QUEUE_STOP_REFACTOR", "T2");
    }
}
