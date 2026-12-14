package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.ftux.SecureAccessGuidanceInputBuilderImpl;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarouselGuidance.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0082\u0004J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance$Builder;)V", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "", "getGuidanceId", "()Ljava/lang/String;", "suggestionId", "getSuggestionId", "carouselGuidanceType", "getCarouselGuidanceType", "carouselGuidancePages", "", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage;", "getCarouselGuidancePages", "()Ljava/util/List;", "experimentId", "getExperimentId", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CarouselGuidance extends Content {
    private final List<CarouselGuidancePage> carouselGuidancePages;
    private final String carouselGuidanceType;
    private final String experimentId;
    private final String guidanceId;
    private final String suggestionId;

    /* JADX INFO: compiled from: CarouselGuidance.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u001d\u001a\u00020\u00002\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u001f\u001a\u00020 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\t¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance$Builder;", "", "<init>", "()V", "internalguidanceId", "", "getInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalsuggestionId", "getInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release", "setInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release", "internalcarouselGuidanceType", "getInternalcarouselGuidanceType$RabbitInstructionServiceClient_Kotlin_release", "setInternalcarouselGuidanceType$RabbitInstructionServiceClient_Kotlin_release", "internalcarouselGuidancePages", "", "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidancePage;", "getInternalcarouselGuidancePages$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalcarouselGuidancePages$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalexperimentId", "getInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release", "setInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "suggestionId", "carouselGuidanceType", "carouselGuidancePages", "experimentId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/CarouselGuidance;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private List<CarouselGuidancePage> internalcarouselGuidancePages;
        private String internalcarouselGuidanceType;
        private String internalexperimentId;
        private String internalguidanceId;
        private String internalsuggestionId;

        public final CarouselGuidance build() {
            return new CarouselGuidance(this, null);
        }

        public final Builder carouselGuidancePages(List<CarouselGuidancePage> carouselGuidancePages) {
            this.internalcarouselGuidancePages = carouselGuidancePages;
            return this;
        }

        public final Builder carouselGuidanceType(String carouselGuidanceType) {
            this.internalcarouselGuidanceType = carouselGuidanceType;
            return this;
        }

        public final Builder experimentId(String experimentId) {
            this.internalexperimentId = experimentId;
            return this;
        }

        public final List<CarouselGuidancePage> getInternalcarouselGuidancePages$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalcarouselGuidancePages;
        }

        /* JADX INFO: renamed from: getInternalcarouselGuidanceType$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalcarouselGuidanceType() {
            return this.internalcarouselGuidanceType;
        }

        /* JADX INFO: renamed from: getInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalexperimentId() {
            return this.internalexperimentId;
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

        public final void setInternalcarouselGuidancePages$RabbitInstructionServiceClient_Kotlin_release(List<CarouselGuidancePage> list) {
            this.internalcarouselGuidancePages = list;
        }

        public final void setInternalcarouselGuidanceType$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalcarouselGuidanceType = str;
        }

        public final void setInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalexperimentId = str;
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

    private CarouselGuidance(Builder builder) {
        String internalguidanceId = builder.getInternalguidanceId();
        Intrinsics.checkNotNull(internalguidanceId);
        this.guidanceId = internalguidanceId;
        String internalsuggestionId = builder.getInternalsuggestionId();
        Intrinsics.checkNotNull(internalsuggestionId);
        this.suggestionId = internalsuggestionId;
        String internalcarouselGuidanceType = builder.getInternalcarouselGuidanceType();
        Intrinsics.checkNotNull(internalcarouselGuidanceType);
        this.carouselGuidanceType = internalcarouselGuidanceType;
        List<CarouselGuidancePage> internalcarouselGuidancePages$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalcarouselGuidancePages$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalcarouselGuidancePages$RabbitInstructionServiceClient_Kotlin_release);
        this.carouselGuidancePages = internalcarouselGuidancePages$RabbitInstructionServiceClient_Kotlin_release;
        this.experimentId = builder.getInternalexperimentId();
    }

    public /* synthetic */ CarouselGuidance(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, CarouselGuidance.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.CarouselGuidance");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((CarouselGuidance) other).hashCode()));
    }

    public final List<CarouselGuidancePage> getCarouselGuidancePages() {
        return this.carouselGuidancePages;
    }

    public final String getCarouselGuidanceType() {
        return this.carouselGuidanceType;
    }

    public final String getExperimentId() {
        return this.experimentId;
    }

    public final String getGuidanceId() {
        return this.guidanceId;
    }

    public final String getSuggestionId() {
        return this.suggestionId;
    }

    public int hashCode() {
        int iHashCode = (this.carouselGuidancePages.toString().hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.guidanceId.hashCode() * 31, 31, this.suggestionId), 31, this.carouselGuidanceType)) * 31;
        String str = this.experimentId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
