package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummaryphase2;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryPhase2Contract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyNotificationPayload;", "", "topic", "", "messageContent", "Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyMessageContent;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyMessageContent;)V", "getTopic", "()Ljava/lang/String;", "getMessageContent", "()Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyMessageContent;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeTransparencyNotificationPayload {
    private final ExchangeTransparencyMessageContent messageContent;
    private final String topic;

    public ExchangeTransparencyNotificationPayload(String topic, ExchangeTransparencyMessageContent messageContent) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(messageContent, "messageContent");
        this.topic = topic;
        this.messageContent = messageContent;
    }

    public /* synthetic */ ExchangeTransparencyNotificationPayload(String str, ExchangeTransparencyMessageContent exchangeTransparencyMessageContent, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "ExchangeConsolidatedSummaryNotification" : str, exchangeTransparencyMessageContent);
    }

    public static /* synthetic */ ExchangeTransparencyNotificationPayload copy$default(ExchangeTransparencyNotificationPayload exchangeTransparencyNotificationPayload, String str, ExchangeTransparencyMessageContent exchangeTransparencyMessageContent, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = exchangeTransparencyNotificationPayload.topic;
        }
        if ((i2 & 2) != 0) {
            exchangeTransparencyMessageContent = exchangeTransparencyNotificationPayload.messageContent;
        }
        return exchangeTransparencyNotificationPayload.copy(str, exchangeTransparencyMessageContent);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTopic() {
        return this.topic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExchangeTransparencyMessageContent getMessageContent() {
        return this.messageContent;
    }

    public final ExchangeTransparencyNotificationPayload copy(String topic, ExchangeTransparencyMessageContent messageContent) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(messageContent, "messageContent");
        return new ExchangeTransparencyNotificationPayload(topic, messageContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeTransparencyNotificationPayload)) {
            return false;
        }
        ExchangeTransparencyNotificationPayload exchangeTransparencyNotificationPayload = (ExchangeTransparencyNotificationPayload) other;
        return Intrinsics.areEqual(this.topic, exchangeTransparencyNotificationPayload.topic) && Intrinsics.areEqual(this.messageContent, exchangeTransparencyNotificationPayload.messageContent);
    }

    public final ExchangeTransparencyMessageContent getMessageContent() {
        return this.messageContent;
    }

    public final String getTopic() {
        return this.topic;
    }

    public int hashCode() {
        return this.messageContent.hashCode() + (this.topic.hashCode() * 31);
    }

    public String toString() {
        return "ExchangeTransparencyNotificationPayload(topic=" + this.topic + ", messageContent=" + this.messageContent + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
