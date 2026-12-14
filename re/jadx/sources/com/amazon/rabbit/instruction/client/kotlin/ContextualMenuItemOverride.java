package com.amazon.rabbit.instruction.client.kotlin;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextualMenuItemOverride.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004R#\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR#\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ContextualMenuItemOverride;", "", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ContextualMenuItemOverride$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ContextualMenuItemOverride$Builder;)V", "addMenuItems", "", "", "", "getAddMenuItems", "()Ljava/util/Map;", "disableMenuItems", "getDisableMenuItems", "equals", "", "other", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContextualMenuItemOverride {
    private final Map<String, List<String>> addMenuItems;
    private final Map<String, List<String>> disableMenuItems;

    /* JADX INFO: compiled from: ContextualMenuItemOverride.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u000f\u001a\u00020\u00002\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005J\"\u0010\u0010\u001a\u00020\u00002\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005J\u0006\u0010\u0011\u001a\u00020\u0012R.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR.\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0007\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ContextualMenuItemOverride$Builder;", "", "<init>", "()V", "internaladdMenuItems", "", "", "", "getInternaladdMenuItems$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/Map;", "setInternaladdMenuItems$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/Map;)V", "internaldisableMenuItems", "getInternaldisableMenuItems$RabbitInstructionServiceClient_Kotlin_release", "setInternaldisableMenuItems$RabbitInstructionServiceClient_Kotlin_release", "addMenuItems", "disableMenuItems", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ContextualMenuItemOverride;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private Map<String, ? extends List<String>> internaladdMenuItems;
        private Map<String, ? extends List<String>> internaldisableMenuItems;

        public final Builder addMenuItems(Map<String, ? extends List<String>> addMenuItems) {
            this.internaladdMenuItems = addMenuItems;
            return this;
        }

        public final ContextualMenuItemOverride build() {
            return new ContextualMenuItemOverride(this, null);
        }

        public final Builder disableMenuItems(Map<String, ? extends List<String>> disableMenuItems) {
            this.internaldisableMenuItems = disableMenuItems;
            return this;
        }

        public final Map<String, List<String>> getInternaladdMenuItems$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaladdMenuItems;
        }

        public final Map<String, List<String>> getInternaldisableMenuItems$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internaldisableMenuItems;
        }

        public final void setInternaladdMenuItems$RabbitInstructionServiceClient_Kotlin_release(Map<String, ? extends List<String>> map) {
            this.internaladdMenuItems = map;
        }

        public final void setInternaldisableMenuItems$RabbitInstructionServiceClient_Kotlin_release(Map<String, ? extends List<String>> map) {
            this.internaldisableMenuItems = map;
        }
    }

    private ContextualMenuItemOverride(Builder builder) {
        Map<String, List<String>> internaladdMenuItems$RabbitInstructionServiceClient_Kotlin_release = builder.getInternaladdMenuItems$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internaladdMenuItems$RabbitInstructionServiceClient_Kotlin_release);
        this.addMenuItems = internaladdMenuItems$RabbitInstructionServiceClient_Kotlin_release;
        Map<String, List<String>> internaldisableMenuItems$RabbitInstructionServiceClient_Kotlin_release = builder.getInternaldisableMenuItems$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internaldisableMenuItems$RabbitInstructionServiceClient_Kotlin_release);
        this.disableMenuItems = internaldisableMenuItems$RabbitInstructionServiceClient_Kotlin_release;
    }

    public /* synthetic */ ContextualMenuItemOverride(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ContextualMenuItemOverride.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ContextualMenuItemOverride");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ContextualMenuItemOverride) other).hashCode()));
    }

    public final Map<String, List<String>> getAddMenuItems() {
        return this.addMenuItems;
    }

    public final Map<String, List<String>> getDisableMenuItems() {
        return this.disableMenuItems;
    }

    public int hashCode() {
        return this.disableMenuItems.hashCode() + (this.addMenuItems.hashCode() * 31);
    }
}
