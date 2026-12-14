package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafetyNotificationContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\fH\u0096\u0080\u0004R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotificationContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotificationContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotificationContent$Builder;)V", "messages", "", "Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotification;", "getMessages", "()Ljava/util/List;", "startOfDayMins", "", "getStartOfDayMins", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "messagesPerDay", "getMessagesPerDay", "equals", "", "other", "", "hashCode", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafetyNotificationContent extends Content {
    private final List<SafetyNotification> messages;
    private final Integer messagesPerDay;
    private final Integer startOfDayMins;

    /* JADX INFO: compiled from: SafetyNotificationContent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0015\u001a\u00020\u00002\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0015\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0019\u001a\u00020\u001aR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotificationContent$Builder;", "", "<init>", "()V", "internalmessages", "", "Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotification;", "getInternalmessages$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalmessages$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalstartOfDayMins", "", "getInternalstartOfDayMins$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Integer;", "setInternalstartOfDayMins$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "internalmessagesPerDay", "getInternalmessagesPerDay$RabbitInstructionServiceClient_Kotlin_release", "setInternalmessagesPerDay$RabbitInstructionServiceClient_Kotlin_release", "messages", "startOfDayMins", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotificationContent$Builder;", "messagesPerDay", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/SafetyNotificationContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<SafetyNotification> internalmessages;
        private Integer internalmessagesPerDay;
        private Integer internalstartOfDayMins;

        public final SafetyNotificationContent build() {
            return new SafetyNotificationContent(this, null);
        }

        public final List<SafetyNotification> getInternalmessages$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalmessages;
        }

        /* JADX INFO: renamed from: getInternalmessagesPerDay$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalmessagesPerDay() {
            return this.internalmessagesPerDay;
        }

        /* JADX INFO: renamed from: getInternalstartOfDayMins$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Integer getInternalstartOfDayMins() {
            return this.internalstartOfDayMins;
        }

        public final Builder messages(List<SafetyNotification> messages) {
            this.internalmessages = messages;
            return this;
        }

        public final Builder messagesPerDay(Integer messagesPerDay) {
            this.internalmessagesPerDay = messagesPerDay;
            return this;
        }

        public final void setInternalmessages$RabbitInstructionServiceClient_Kotlin_release(List<SafetyNotification> list) {
            this.internalmessages = list;
        }

        public final void setInternalmessagesPerDay$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalmessagesPerDay = num;
        }

        public final void setInternalstartOfDayMins$RabbitInstructionServiceClient_Kotlin_release(Integer num) {
            this.internalstartOfDayMins = num;
        }

        public final Builder startOfDayMins(Integer startOfDayMins) {
            this.internalstartOfDayMins = startOfDayMins;
            return this;
        }
    }

    private SafetyNotificationContent(Builder builder) {
        this.messages = builder.getInternalmessages$RabbitInstructionServiceClient_Kotlin_release();
        this.startOfDayMins = builder.getInternalstartOfDayMins();
        this.messagesPerDay = builder.getInternalmessagesPerDay();
    }

    public /* synthetic */ SafetyNotificationContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, SafetyNotificationContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.SafetyNotificationContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((SafetyNotificationContent) other).hashCode()));
    }

    public final List<SafetyNotification> getMessages() {
        return this.messages;
    }

    public final Integer getMessagesPerDay() {
        return this.messagesPerDay;
    }

    public final Integer getStartOfDayMins() {
        return this.startOfDayMins;
    }

    public int hashCode() {
        List<SafetyNotification> list = this.messages;
        String string = list != null ? list.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        Integer num = this.startOfDayMins;
        int iHashCode2 = (iHashCode + (num != null ? Integer.hashCode(num.intValue()) : 0)) * 31;
        Integer num2 = this.messagesPerDay;
        return iHashCode2 + (num2 != null ? Integer.hashCode(num2.intValue()) : 0);
    }
}
