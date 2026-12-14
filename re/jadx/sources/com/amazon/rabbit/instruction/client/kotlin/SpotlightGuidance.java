package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.accessinformation.ftux.SecureAccessGuidanceInputBuilderImpl;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpotlightGuidance.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/SpotlightGuidance;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/SpotlightGuidance$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/SpotlightGuidance$Builder;)V", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "", "getGuidanceId", "()Ljava/lang/String;", "suggestionId", "getSuggestionId", "feature", "getFeature", MetricsConstants.DESCRIPTION, "getDescription", "buttonText", "getButtonText", "experimentId", "getExperimentId", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpotlightGuidance extends Content {
    private final String buttonText;
    private final String description;
    private final String experimentId;
    private final String feature;
    private final String guidanceId;
    private final String suggestionId;

    /* JADX INFO: compiled from: SpotlightGuidance.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u001f\u001a\u00020 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\t¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/SpotlightGuidance$Builder;", "", "<init>", "()V", "internalguidanceId", "", "getInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalsuggestionId", "getInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release", "setInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release", "internalfeature", "getInternalfeature$RabbitInstructionServiceClient_Kotlin_release", "setInternalfeature$RabbitInstructionServiceClient_Kotlin_release", "internaldescription", "getInternaldescription$RabbitInstructionServiceClient_Kotlin_release", "setInternaldescription$RabbitInstructionServiceClient_Kotlin_release", "internalbuttonText", "getInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release", "setInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release", "internalexperimentId", "getInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release", "setInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "suggestionId", "feature", MetricsConstants.DESCRIPTION, "buttonText", "experimentId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/SpotlightGuidance;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalbuttonText;
        private String internaldescription;
        private String internalexperimentId;
        private String internalfeature;
        private String internalguidanceId;
        private String internalsuggestionId;

        public final SpotlightGuidance build() {
            return new SpotlightGuidance(this, null);
        }

        public final Builder buttonText(String buttonText) {
            this.internalbuttonText = buttonText;
            return this;
        }

        public final Builder description(String description) {
            this.internaldescription = description;
            return this;
        }

        public final Builder experimentId(String experimentId) {
            this.internalexperimentId = experimentId;
            return this;
        }

        public final Builder feature(String feature) {
            this.internalfeature = feature;
            return this;
        }

        /* JADX INFO: renamed from: getInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalbuttonText() {
            return this.internalbuttonText;
        }

        /* JADX INFO: renamed from: getInternaldescription$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaldescription() {
            return this.internaldescription;
        }

        /* JADX INFO: renamed from: getInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalexperimentId() {
            return this.internalexperimentId;
        }

        /* JADX INFO: renamed from: getInternalfeature$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalfeature() {
            return this.internalfeature;
        }

        /* JADX INFO: renamed from: getInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalguidanceId() {
            return this.internalguidanceId;
        }

        /* JADX INFO: renamed from: getInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalsuggestionId() {
            return this.internalsuggestionId;
        }

        public final Builder guidanceId(String guidanceId) {
            this.internalguidanceId = guidanceId;
            return this;
        }

        public final void setInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalbuttonText = str;
        }

        public final void setInternaldescription$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaldescription = str;
        }

        public final void setInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalexperimentId = str;
        }

        public final void setInternalfeature$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalfeature = str;
        }

        public final void setInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalguidanceId = str;
        }

        public final void setInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalsuggestionId = str;
        }

        public final Builder suggestionId(String suggestionId) {
            this.internalsuggestionId = suggestionId;
            return this;
        }
    }

    private SpotlightGuidance(Builder builder) {
        String internalguidanceId = builder.getInternalguidanceId();
        Intrinsics.checkNotNull(internalguidanceId);
        this.guidanceId = internalguidanceId;
        String internalsuggestionId = builder.getInternalsuggestionId();
        Intrinsics.checkNotNull(internalsuggestionId);
        this.suggestionId = internalsuggestionId;
        String internalfeature = builder.getInternalfeature();
        Intrinsics.checkNotNull(internalfeature);
        this.feature = internalfeature;
        String internaldescription = builder.getInternaldescription();
        Intrinsics.checkNotNull(internaldescription);
        this.description = internaldescription;
        String internalbuttonText = builder.getInternalbuttonText();
        Intrinsics.checkNotNull(internalbuttonText);
        this.buttonText = internalbuttonText;
        this.experimentId = builder.getInternalexperimentId();
    }

    public /* synthetic */ SpotlightGuidance(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, SpotlightGuidance.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.SpotlightGuidance");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((SpotlightGuidance) other).hashCode()));
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getExperimentId() {
        return this.experimentId;
    }

    public final String getFeature() {
        return this.feature;
    }

    public final String getGuidanceId() {
        return this.guidanceId;
    }

    public final String getSuggestionId() {
        return this.suggestionId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.guidanceId.hashCode() * 31, 31, this.suggestionId), 31, this.feature), 31, this.description), 31, this.buttonText);
        String str = this.experimentId;
        return iM + (str != null ? str.hashCode() : 0);
    }
}
