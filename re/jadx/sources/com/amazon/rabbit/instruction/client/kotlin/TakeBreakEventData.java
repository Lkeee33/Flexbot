package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeBreakEventData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData;", "Lcom/amazon/rabbit/instruction/client/kotlin/TypeSpecificEventData;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$Builder;)V", "breakStatus", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakStatus;", "getBreakStatus", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakStatus;", "breakType", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakType;", "getBreakType", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakType;", "equals", "", "other", "", "hashCode", "", "BreakStatus", "BreakType", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TakeBreakEventData extends TypeSpecificEventData {
    private final BreakStatus breakStatus;
    private final BreakType breakType;

    /* JADX INFO: compiled from: TakeBreakEventData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "ON_BREAK", "OFF_BREAK", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum BreakStatus {
        ON_BREAK("ON_BREAK"),
        OFF_BREAK("OFF_BREAK");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        BreakStatus(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<BreakStatus> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: TakeBreakEventData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "MEAL", "REST", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum BreakType {
        MEAL("MEAL"),
        REST("REST");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final Object value;

        BreakType(Object obj) {
            this.value = obj;
        }

        public static EnumEntries<BreakType> getEntries() {
            return $ENTRIES;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: TakeBreakEventData.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$Builder;", "", "<init>", "()V", "internalbreakStatus", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakStatus;", "getInternalbreakStatus$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakStatus;", "setInternalbreakStatus$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakStatus;)V", "internalbreakType", "Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakType;", "getInternalbreakType$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakType;", "setInternalbreakType$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData$BreakType;)V", "breakStatus", "breakType", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/TakeBreakEventData;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private BreakStatus internalbreakStatus;
        private BreakType internalbreakType;

        public final Builder breakStatus(BreakStatus breakStatus) {
            this.internalbreakStatus = breakStatus;
            return this;
        }

        public final Builder breakType(BreakType breakType) {
            this.internalbreakType = breakType;
            return this;
        }

        public final TakeBreakEventData build() {
            return new TakeBreakEventData(this, null);
        }

        /* JADX INFO: renamed from: getInternalbreakStatus$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final BreakStatus getInternalbreakStatus() {
            return this.internalbreakStatus;
        }

        /* JADX INFO: renamed from: getInternalbreakType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final BreakType getInternalbreakType() {
            return this.internalbreakType;
        }

        public final void setInternalbreakStatus$RabbitInstructionServiceClient_Kotlin_release(BreakStatus breakStatus) {
            this.internalbreakStatus = breakStatus;
        }

        public final void setInternalbreakType$RabbitInstructionServiceClient_Kotlin_release(BreakType breakType) {
            this.internalbreakType = breakType;
        }
    }

    private TakeBreakEventData(Builder builder) {
        BreakStatus internalbreakStatus = builder.getInternalbreakStatus();
        Intrinsics.checkNotNull(internalbreakStatus);
        this.breakStatus = internalbreakStatus;
        this.breakType = builder.getInternalbreakType();
    }

    public /* synthetic */ TakeBreakEventData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, TakeBreakEventData.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.TakeBreakEventData");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((TakeBreakEventData) other).hashCode()));
    }

    public final BreakStatus getBreakStatus() {
        return this.breakStatus;
    }

    public final BreakType getBreakType() {
        return this.breakType;
    }

    public int hashCode() {
        int iHashCode = this.breakStatus.hashCode() * 31;
        BreakType breakType = this.breakType;
        return iHashCode + (breakType != null ? breakType.hashCode() : 0);
    }
}
