package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndMabeTrainingEventContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/EndMabeTrainingEventContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/EndMabeTrainingEventContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/EndMabeTrainingEventContent$Builder;)V", "trainingId", "", "getTrainingId", "()Ljava/lang/String;", "endTime", "getEndTime", "locale", "getLocale", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EndMabeTrainingEventContent extends EventContent {
    private final String endTime;
    private final String locale;
    private final String trainingId;

    /* JADX INFO: compiled from: EndMabeTrainingEventContent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0013\u001a\u00020\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/EndMabeTrainingEventContent$Builder;", "", "<init>", "()V", "internaltrainingId", "", "getInternaltrainingId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternaltrainingId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalendTime", "getInternalendTime$RabbitInstructionServiceClient_Kotlin_release", "setInternalendTime$RabbitInstructionServiceClient_Kotlin_release", "internallocale", "getInternallocale$RabbitInstructionServiceClient_Kotlin_release", "setInternallocale$RabbitInstructionServiceClient_Kotlin_release", "trainingId", "endTime", "locale", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/EndMabeTrainingEventContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalendTime;
        private String internallocale;
        private String internaltrainingId;

        public final EndMabeTrainingEventContent build() {
            return new EndMabeTrainingEventContent(this, null);
        }

        public final Builder endTime(String endTime) {
            this.internalendTime = endTime;
            return this;
        }

        /* JADX INFO: renamed from: getInternalendTime$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalendTime() {
            return this.internalendTime;
        }

        /* JADX INFO: renamed from: getInternallocale$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallocale() {
            return this.internallocale;
        }

        /* JADX INFO: renamed from: getInternaltrainingId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltrainingId() {
            return this.internaltrainingId;
        }

        public final Builder locale(String locale) {
            this.internallocale = locale;
            return this;
        }

        public final void setInternalendTime$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalendTime = str;
        }

        public final void setInternallocale$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallocale = str;
        }

        public final void setInternaltrainingId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltrainingId = str;
        }

        public final Builder trainingId(String trainingId) {
            this.internaltrainingId = trainingId;
            return this;
        }
    }

    private EndMabeTrainingEventContent(Builder builder) {
        String internaltrainingId = builder.getInternaltrainingId();
        Intrinsics.checkNotNull(internaltrainingId);
        this.trainingId = internaltrainingId;
        String internalendTime = builder.getInternalendTime();
        Intrinsics.checkNotNull(internalendTime);
        this.endTime = internalendTime;
        String internallocale = builder.getInternallocale();
        Intrinsics.checkNotNull(internallocale);
        this.locale = internallocale;
    }

    public /* synthetic */ EndMabeTrainingEventContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, EndMabeTrainingEventContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.EndMabeTrainingEventContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((EndMabeTrainingEventContent) other).hashCode()));
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getTrainingId() {
        return this.trainingId;
    }

    public int hashCode() {
        return this.locale.hashCode() + c$$ExternalSyntheticOutline0.m(this.trainingId.hashCode() * 31, 31, this.endTime);
    }
}
