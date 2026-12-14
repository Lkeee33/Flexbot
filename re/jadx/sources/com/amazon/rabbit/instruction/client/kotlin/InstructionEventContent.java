package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstructionEventContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent$Builder;)V", "instructionId", "", "getInstructionId", "()Ljava/lang/String;", "status", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent$Status;", "getStatus", "()Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent$Status;", "typeData", "Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "getTypeData", "()Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "equals", "", "other", "", "hashCode", "", "Status", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InstructionEventContent extends EventContent {
    private final String instructionId;
    private final Status status;
    private final TypeSpecificEventData typeData;

    /* JADX INFO: compiled from: InstructionEventContent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0019\u001a\u00020\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent$Builder;", "", "<init>", "()V", "internalinstructionId", "", "getInternalinstructionId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalinstructionId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalstatus", "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent$Status;", "getInternalstatus$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent$Status;", "setInternalstatus$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent$Status;)V", "internaltypeData", "Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "getInternaltypeData$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "setInternaltypeData$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;)V", "instructionId", "status", "typeData", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalinstructionId;
        private Status internalstatus;
        private TypeSpecificEventData internaltypeData;

        public final InstructionEventContent build() {
            return new InstructionEventContent(this, null);
        }

        /* JADX INFO: renamed from: getInternalinstructionId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalinstructionId() {
            return this.internalinstructionId;
        }

        /* JADX INFO: renamed from: getInternalstatus$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Status getInternalstatus() {
            return this.internalstatus;
        }

        /* JADX INFO: renamed from: getInternaltypeData$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final TypeSpecificEventData getInternaltypeData() {
            return this.internaltypeData;
        }

        public final Builder instructionId(String instructionId) {
            this.internalinstructionId = instructionId;
            return this;
        }

        public final void setInternalinstructionId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalinstructionId = str;
        }

        public final void setInternalstatus$RabbitInstructionServiceClient_Kotlin_release(Status status) {
            this.internalstatus = status;
        }

        public final void setInternaltypeData$RabbitInstructionServiceClient_Kotlin_release(TypeSpecificEventData typeSpecificEventData) {
            this.internaltypeData = typeSpecificEventData;
        }

        public final Builder status(Status status) {
            this.internalstatus = status;
            return this;
        }

        public final Builder typeData(TypeSpecificEventData typeData) {
            this.internaltypeData = typeData;
            return this;
        }
    }

    /* JADX INFO: compiled from: InstructionEventContent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/InstructionEventContent$Status;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "NOT_SUPPORTED", "NOT_STARTED", "ACKNOWLEDGED", "REJECTED", "IN_PROGRESS", "PENDING", "PENDING_COMPLETION", "COMPLETED", "FAILED", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Status {
        NOT_SUPPORTED("NOT_SUPPORTED"),
        NOT_STARTED("NOT_STARTED"),
        ACKNOWLEDGED("ACKNOWLEDGED"),
        REJECTED("REJECTED"),
        IN_PROGRESS("IN_PROGRESS"),
        PENDING("PENDING"),
        PENDING_COMPLETION("PENDING_COMPLETION"),
        COMPLETED("COMPLETED"),
        FAILED("FAILED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        Status(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    private InstructionEventContent(Builder builder) {
        String internalinstructionId = builder.getInternalinstructionId();
        Intrinsics.checkNotNull(internalinstructionId);
        this.instructionId = internalinstructionId;
        Status internalstatus = builder.getInternalstatus();
        Intrinsics.checkNotNull(internalstatus);
        this.status = internalstatus;
        this.typeData = builder.getInternaltypeData();
    }

    public /* synthetic */ InstructionEventContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, InstructionEventContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.InstructionEventContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((InstructionEventContent) other).hashCode()));
    }

    public final String getInstructionId() {
        return this.instructionId;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final TypeSpecificEventData getTypeData() {
        return this.typeData;
    }

    public int hashCode() {
        int iHashCode = (this.status.hashCode() + (this.instructionId.hashCode() * 31)) * 31;
        TypeSpecificEventData typeSpecificEventData = this.typeData;
        String string = typeSpecificEventData != null ? typeSpecificEventData.toString() : null;
        return iHashCode + (string != null ? string.hashCode() : 0);
    }
}
