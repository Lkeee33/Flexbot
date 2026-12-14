package com.amazon.rabbit.android.texttranslation.business;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.texttranslation.constants.MessageBusRequestTopic;
import com.amazon.rabbit.android.texttranslation.constants.MessageBusResponseTopic;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextTranslationClient.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/TextTranslationClientMBConfiguration;", "", "publishTopic", "Lcom/amazon/rabbit/android/texttranslation/constants/MessageBusRequestTopic;", "subscribeTopic", "Lcom/amazon/rabbit/android/texttranslation/constants/MessageBusResponseTopic;", "<init>", "(Lcom/amazon/rabbit/android/texttranslation/constants/MessageBusRequestTopic;Lcom/amazon/rabbit/android/texttranslation/constants/MessageBusResponseTopic;)V", "getPublishTopic", "()Lcom/amazon/rabbit/android/texttranslation/constants/MessageBusRequestTopic;", "getSubscribeTopic", "()Lcom/amazon/rabbit/android/texttranslation/constants/MessageBusResponseTopic;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TextTranslationClientMBConfiguration {
    private final MessageBusRequestTopic publishTopic;
    private final MessageBusResponseTopic subscribeTopic;

    public TextTranslationClientMBConfiguration(MessageBusRequestTopic publishTopic, MessageBusResponseTopic subscribeTopic) {
        Intrinsics.checkNotNullParameter(publishTopic, "publishTopic");
        Intrinsics.checkNotNullParameter(subscribeTopic, "subscribeTopic");
        this.publishTopic = publishTopic;
        this.subscribeTopic = subscribeTopic;
    }

    public static /* synthetic */ TextTranslationClientMBConfiguration copy$default(TextTranslationClientMBConfiguration textTranslationClientMBConfiguration, MessageBusRequestTopic messageBusRequestTopic, MessageBusResponseTopic messageBusResponseTopic, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            messageBusRequestTopic = textTranslationClientMBConfiguration.publishTopic;
        }
        if ((i2 & 2) != 0) {
            messageBusResponseTopic = textTranslationClientMBConfiguration.subscribeTopic;
        }
        return textTranslationClientMBConfiguration.copy(messageBusRequestTopic, messageBusResponseTopic);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MessageBusRequestTopic getPublishTopic() {
        return this.publishTopic;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MessageBusResponseTopic getSubscribeTopic() {
        return this.subscribeTopic;
    }

    public final TextTranslationClientMBConfiguration copy(MessageBusRequestTopic publishTopic, MessageBusResponseTopic subscribeTopic) {
        Intrinsics.checkNotNullParameter(publishTopic, "publishTopic");
        Intrinsics.checkNotNullParameter(subscribeTopic, "subscribeTopic");
        return new TextTranslationClientMBConfiguration(publishTopic, subscribeTopic);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextTranslationClientMBConfiguration)) {
            return false;
        }
        TextTranslationClientMBConfiguration textTranslationClientMBConfiguration = (TextTranslationClientMBConfiguration) other;
        return this.publishTopic == textTranslationClientMBConfiguration.publishTopic && this.subscribeTopic == textTranslationClientMBConfiguration.subscribeTopic;
    }

    public final MessageBusRequestTopic getPublishTopic() {
        return this.publishTopic;
    }

    public final MessageBusResponseTopic getSubscribeTopic() {
        return this.subscribeTopic;
    }

    public int hashCode() {
        return this.subscribeTopic.hashCode() + (this.publishTopic.hashCode() * 31);
    }

    public String toString() {
        return "TextTranslationClientMBConfiguration(publishTopic=" + this.publishTopic + ", subscribeTopic=" + this.subscribeTopic + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
