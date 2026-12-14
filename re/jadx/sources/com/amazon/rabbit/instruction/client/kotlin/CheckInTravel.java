package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckInTravel.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel$Builder;)V", "isCheckInAvailable", "", "()Z", "items", "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInItem;", "getItems", "()Ljava/util/Map;", "equals", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckInTravel extends Content {
    private final boolean isCheckInAvailable;
    private final Map<String, CheckInItem> items;

    /* JADX INFO: compiled from: CheckInTravel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fJ\u0006\u0010\u0016\u001a\u00020\u0017R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel$Builder;", "", "<init>", "()V", "internalisCheckInAvailable", "", "getInternalisCheckInAvailable$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternalisCheckInAvailable$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalitems", "", "", "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInItem;", "getInternalitems$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Map;", "setInternalitems$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Map;)V", "isCheckInAvailable", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel$Builder;", "items", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CheckInTravel;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Boolean internalisCheckInAvailable;
        private Map<String, CheckInItem> internalitems;

        public final CheckInTravel build() {
            return new CheckInTravel(this, null);
        }

        /* JADX INFO: renamed from: getInternalisCheckInAvailable$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisCheckInAvailable() {
            return this.internalisCheckInAvailable;
        }

        public final Map<String, CheckInItem> getInternalitems$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalitems;
        }

        public final Builder isCheckInAvailable(Boolean isCheckInAvailable) {
            this.internalisCheckInAvailable = isCheckInAvailable;
            return this;
        }

        public final Builder items(Map<String, CheckInItem> items) {
            this.internalitems = items;
            return this;
        }

        public final void setInternalisCheckInAvailable$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisCheckInAvailable = bool;
        }

        public final void setInternalitems$RabbitInstructionServiceClient_Kotlin_release(Map<String, CheckInItem> map) {
            this.internalitems = map;
        }
    }

    private CheckInTravel(Builder builder) {
        Boolean internalisCheckInAvailable = builder.getInternalisCheckInAvailable();
        Intrinsics.checkNotNull(internalisCheckInAvailable);
        this.isCheckInAvailable = internalisCheckInAvailable.booleanValue();
        Map<String, CheckInItem> internalitems$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalitems$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalitems$RabbitInstructionServiceClient_Kotlin_release);
        this.items = internalitems$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ CheckInTravel(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CheckInTravel.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CheckInTravel");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CheckInTravel) other).hashCode()));
    }

    public final Map<String, CheckInItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        return this.items.toString().hashCode() + (Boolean.hashCode(this.isCheckInAvailable) * 31);
    }

    /* JADX INFO: renamed from: isCheckInAvailable, reason: from getter */
    public final boolean getIsCheckInAvailable() {
        return this.isCheckInAvailable;
    }
}
