package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReasonCodeConfiguration.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u0096\u0080\u0004R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\n¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeConfiguration;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeConfiguration$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeConfiguration$Builder;)V", "deliveryOptions", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "getDeliveryOptions", "()Ljava/util/List;", "undeliverableOptions", "getUndeliverableOptions", "unPickupableOptions", "getUnPickupableOptions", "returnOptions", "getReturnOptions", "fallbackOptions", "getFallbackOptions", "divertFailedOptions", "getDivertFailedOptions", "divertFailedReturnOptions", "getDivertFailedReturnOptions", "spooReturnOptions", "getSpooReturnOptions", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReasonCodeConfiguration {
    private final List<ReasonCodeOption> deliveryOptions;
    private final List<ReasonCodeOption> divertFailedOptions;
    private final List<ReasonCodeOption> divertFailedReturnOptions;
    private final List<ReasonCodeOption> fallbackOptions;
    private final List<ReasonCodeOption> returnOptions;
    private final List<ReasonCodeOption> spooReturnOptions;
    private final List<ReasonCodeOption> unPickupableOptions;
    private final List<ReasonCodeOption> undeliverableOptions;

    /* JADX INFO: compiled from: ReasonCodeConfiguration.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010 \u001a\u00020\u00002\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010!\u001a\u00020\u00002\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010\"\u001a\u00020\u00002\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010#\u001a\u00020\u00002\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010$\u001a\u00020\u00002\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010%\u001a\u00020\u00002\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010&\u001a\u00020\u00002\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0016\u0010'\u001a\u00020\u00002\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005J\u0006\u0010(\u001a\u00020)R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\n¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeConfiguration$Builder;", "", "<init>", "()V", "internaldeliveryOptions", "", "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeOption;", "getInternaldeliveryOptions$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternaldeliveryOptions$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalundeliverableOptions", "getInternalundeliverableOptions$RabbitInstructionServiceClient_Kotlin_release", "setInternalundeliverableOptions$RabbitInstructionServiceClient_Kotlin_release", "internalunPickupableOptions", "getInternalunPickupableOptions$RabbitInstructionServiceClient_Kotlin_release", "setInternalunPickupableOptions$RabbitInstructionServiceClient_Kotlin_release", "internalreturnOptions", "getInternalreturnOptions$RabbitInstructionServiceClient_Kotlin_release", "setInternalreturnOptions$RabbitInstructionServiceClient_Kotlin_release", "internalfallbackOptions", "getInternalfallbackOptions$RabbitInstructionServiceClient_Kotlin_release", "setInternalfallbackOptions$RabbitInstructionServiceClient_Kotlin_release", "internaldivertFailedOptions", "getInternaldivertFailedOptions$RabbitInstructionServiceClient_Kotlin_release", "setInternaldivertFailedOptions$RabbitInstructionServiceClient_Kotlin_release", "internaldivertFailedReturnOptions", "getInternaldivertFailedReturnOptions$RabbitInstructionServiceClient_Kotlin_release", "setInternaldivertFailedReturnOptions$RabbitInstructionServiceClient_Kotlin_release", "internalspooReturnOptions", "getInternalspooReturnOptions$RabbitInstructionServiceClient_Kotlin_release", "setInternalspooReturnOptions$RabbitInstructionServiceClient_Kotlin_release", "deliveryOptions", "undeliverableOptions", "unPickupableOptions", "returnOptions", "fallbackOptions", "divertFailedOptions", "divertFailedReturnOptions", "spooReturnOptions", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ReasonCodeConfiguration;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<ReasonCodeOption> internaldeliveryOptions;
        private List<ReasonCodeOption> internaldivertFailedOptions;
        private List<ReasonCodeOption> internaldivertFailedReturnOptions;
        private List<ReasonCodeOption> internalfallbackOptions;
        private List<ReasonCodeOption> internalreturnOptions;
        private List<ReasonCodeOption> internalspooReturnOptions;
        private List<ReasonCodeOption> internalunPickupableOptions;
        private List<ReasonCodeOption> internalundeliverableOptions;

        public final ReasonCodeConfiguration build() {
            return new ReasonCodeConfiguration(this, null);
        }

        public final Builder deliveryOptions(List<ReasonCodeOption> deliveryOptions) {
            this.internaldeliveryOptions = deliveryOptions;
            return this;
        }

        public final Builder divertFailedOptions(List<ReasonCodeOption> divertFailedOptions) {
            this.internaldivertFailedOptions = divertFailedOptions;
            return this;
        }

        public final Builder divertFailedReturnOptions(List<ReasonCodeOption> divertFailedReturnOptions) {
            this.internaldivertFailedReturnOptions = divertFailedReturnOptions;
            return this;
        }

        public final Builder fallbackOptions(List<ReasonCodeOption> fallbackOptions) {
            this.internalfallbackOptions = fallbackOptions;
            return this;
        }

        public final List<ReasonCodeOption> getInternaldeliveryOptions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaldeliveryOptions;
        }

        public final List<ReasonCodeOption> getInternaldivertFailedOptions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaldivertFailedOptions;
        }

        public final List<ReasonCodeOption> getInternaldivertFailedReturnOptions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaldivertFailedReturnOptions;
        }

        public final List<ReasonCodeOption> getInternalfallbackOptions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalfallbackOptions;
        }

        public final List<ReasonCodeOption> getInternalreturnOptions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalreturnOptions;
        }

        public final List<ReasonCodeOption> getInternalspooReturnOptions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalspooReturnOptions;
        }

        public final List<ReasonCodeOption> getInternalunPickupableOptions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalunPickupableOptions;
        }

        public final List<ReasonCodeOption> getInternalundeliverableOptions$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalundeliverableOptions;
        }

        public final Builder returnOptions(List<ReasonCodeOption> returnOptions) {
            this.internalreturnOptions = returnOptions;
            return this;
        }

        public final void setInternaldeliveryOptions$RabbitInstructionServiceClient_Kotlin_release(List<ReasonCodeOption> list) {
            this.internaldeliveryOptions = list;
        }

        public final void setInternaldivertFailedOptions$RabbitInstructionServiceClient_Kotlin_release(List<ReasonCodeOption> list) {
            this.internaldivertFailedOptions = list;
        }

        public final void setInternaldivertFailedReturnOptions$RabbitInstructionServiceClient_Kotlin_release(List<ReasonCodeOption> list) {
            this.internaldivertFailedReturnOptions = list;
        }

        public final void setInternalfallbackOptions$RabbitInstructionServiceClient_Kotlin_release(List<ReasonCodeOption> list) {
            this.internalfallbackOptions = list;
        }

        public final void setInternalreturnOptions$RabbitInstructionServiceClient_Kotlin_release(List<ReasonCodeOption> list) {
            this.internalreturnOptions = list;
        }

        public final void setInternalspooReturnOptions$RabbitInstructionServiceClient_Kotlin_release(List<ReasonCodeOption> list) {
            this.internalspooReturnOptions = list;
        }

        public final void setInternalunPickupableOptions$RabbitInstructionServiceClient_Kotlin_release(List<ReasonCodeOption> list) {
            this.internalunPickupableOptions = list;
        }

        public final void setInternalundeliverableOptions$RabbitInstructionServiceClient_Kotlin_release(List<ReasonCodeOption> list) {
            this.internalundeliverableOptions = list;
        }

        public final Builder spooReturnOptions(List<ReasonCodeOption> spooReturnOptions) {
            this.internalspooReturnOptions = spooReturnOptions;
            return this;
        }

        public final Builder unPickupableOptions(List<ReasonCodeOption> unPickupableOptions) {
            this.internalunPickupableOptions = unPickupableOptions;
            return this;
        }

        public final Builder undeliverableOptions(List<ReasonCodeOption> undeliverableOptions) {
            this.internalundeliverableOptions = undeliverableOptions;
            return this;
        }
    }

    private ReasonCodeConfiguration(Builder builder) {
        this.deliveryOptions = builder.getInternaldeliveryOptions$RabbitInstructionServiceClient_Kotlin_release();
        this.undeliverableOptions = builder.getInternalundeliverableOptions$RabbitInstructionServiceClient_Kotlin_release();
        this.unPickupableOptions = builder.getInternalunPickupableOptions$RabbitInstructionServiceClient_Kotlin_release();
        this.returnOptions = builder.getInternalreturnOptions$RabbitInstructionServiceClient_Kotlin_release();
        this.fallbackOptions = builder.getInternalfallbackOptions$RabbitInstructionServiceClient_Kotlin_release();
        this.divertFailedOptions = builder.getInternaldivertFailedOptions$RabbitInstructionServiceClient_Kotlin_release();
        this.divertFailedReturnOptions = builder.getInternaldivertFailedReturnOptions$RabbitInstructionServiceClient_Kotlin_release();
        this.spooReturnOptions = builder.getInternalspooReturnOptions$RabbitInstructionServiceClient_Kotlin_release();
    }

    public /* synthetic */ ReasonCodeConfiguration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ReasonCodeConfiguration.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ReasonCodeConfiguration");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ReasonCodeConfiguration) other).hashCode()));
    }

    public final List<ReasonCodeOption> getDeliveryOptions() {
        return this.deliveryOptions;
    }

    public final List<ReasonCodeOption> getDivertFailedOptions() {
        return this.divertFailedOptions;
    }

    public final List<ReasonCodeOption> getDivertFailedReturnOptions() {
        return this.divertFailedReturnOptions;
    }

    public final List<ReasonCodeOption> getFallbackOptions() {
        return this.fallbackOptions;
    }

    public final List<ReasonCodeOption> getReturnOptions() {
        return this.returnOptions;
    }

    public final List<ReasonCodeOption> getSpooReturnOptions() {
        return this.spooReturnOptions;
    }

    public final List<ReasonCodeOption> getUnPickupableOptions() {
        return this.unPickupableOptions;
    }

    public final List<ReasonCodeOption> getUndeliverableOptions() {
        return this.undeliverableOptions;
    }

    public int hashCode() {
        List<ReasonCodeOption> list = this.deliveryOptions;
        String string = list != null ? list.toString() : null;
        int iHashCode = (string != null ? string.hashCode() : 0) * 31;
        List<ReasonCodeOption> list2 = this.undeliverableOptions;
        String string2 = list2 != null ? list2.toString() : null;
        int iHashCode2 = (iHashCode + (string2 != null ? string2.hashCode() : 0)) * 31;
        List<ReasonCodeOption> list3 = this.unPickupableOptions;
        String string3 = list3 != null ? list3.toString() : null;
        int iHashCode3 = (iHashCode2 + (string3 != null ? string3.hashCode() : 0)) * 31;
        List<ReasonCodeOption> list4 = this.returnOptions;
        String string4 = list4 != null ? list4.toString() : null;
        int iHashCode4 = (iHashCode3 + (string4 != null ? string4.hashCode() : 0)) * 31;
        List<ReasonCodeOption> list5 = this.fallbackOptions;
        String string5 = list5 != null ? list5.toString() : null;
        int iHashCode5 = (iHashCode4 + (string5 != null ? string5.hashCode() : 0)) * 31;
        List<ReasonCodeOption> list6 = this.divertFailedOptions;
        String string6 = list6 != null ? list6.toString() : null;
        int iHashCode6 = (iHashCode5 + (string6 != null ? string6.hashCode() : 0)) * 31;
        List<ReasonCodeOption> list7 = this.divertFailedReturnOptions;
        String string7 = list7 != null ? list7.toString() : null;
        int iHashCode7 = (iHashCode6 + (string7 != null ? string7.hashCode() : 0)) * 31;
        List<ReasonCodeOption> list8 = this.spooReturnOptions;
        String string8 = list8 != null ? list8.toString() : null;
        return iHashCode7 + (string8 != null ? string8.hashCode() : 0);
    }
}
