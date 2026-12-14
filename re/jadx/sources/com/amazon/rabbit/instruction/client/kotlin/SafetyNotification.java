package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyNotification.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotification;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotification$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotification$Builder;)V", "titleText", "", "getTitleText", "()Ljava/lang/String;", "messageText", "getMessageText", "buttonText", "getButtonText", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafetyNotification {
    private final String buttonText;
    private final String messageText;
    private final String titleText;

    /* JADX INFO: compiled from: SafetyNotification.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0013\u001a\u00020\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotification$Builder;", "", "<init>", "()V", "internaltitleText", "", "getInternaltitleText$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltitleText$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalmessageText", "getInternalmessageText$RabbitInstructionServiceClient_Kotlin_release", "setInternalmessageText$RabbitInstructionServiceClient_Kotlin_release", "internalbuttonText", "getInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release", "setInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release", "titleText", "messageText", "buttonText", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotification;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalbuttonText;
        private String internalmessageText;
        private String internaltitleText;

        public final SafetyNotification build() {
            return new SafetyNotification(this, null);
        }

        public final Builder buttonText(String buttonText) {
            this.internalbuttonText = buttonText;
            return this;
        }

        /* JADX INFO: renamed from: getInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalbuttonText() {
            return this.internalbuttonText;
        }

        /* JADX INFO: renamed from: getInternalmessageText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalmessageText() {
            return this.internalmessageText;
        }

        /* JADX INFO: renamed from: getInternaltitleText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltitleText() {
            return this.internaltitleText;
        }

        public final Builder messageText(String messageText) {
            this.internalmessageText = messageText;
            return this;
        }

        public final void setInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalbuttonText = str;
        }

        public final void setInternalmessageText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalmessageText = str;
        }

        public final void setInternaltitleText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltitleText = str;
        }

        public final Builder titleText(String titleText) {
            this.internaltitleText = titleText;
            return this;
        }
    }

    private SafetyNotification(Builder builder) {
        this.titleText = builder.getInternaltitleText();
        this.messageText = builder.getInternalmessageText();
        this.buttonText = builder.getInternalbuttonText();
    }

    public /* synthetic */ SafetyNotification(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, SafetyNotification.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.SafetyNotification");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((SafetyNotification) other).hashCode()));
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getMessageText() {
        return this.messageText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public int hashCode() {
        String str = this.titleText;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.messageText;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.buttonText;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
