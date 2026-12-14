package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.ftux.SecureAccessGuidanceInputBuilderImpl;
import com.amazon.rabbit.android.presentation.wayfinding.overview.WayfindingOverviewFirstTimeHelper;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryOverviewGuidanceStatusEventContent.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002#$B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u001e\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0082\u0004J\n\u0010!\u001a\u00020\"H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\tR\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001d\u0010\u0019¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent;", "Lcom/amazon/rabbit/instruction/client/kotlin/EventContent;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Builder;)V", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "", "getGuidanceId", "()Ljava/lang/String;", "suggestionId", "getSuggestionId", "appLanguage", "getAppLanguage", "status", "Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Status;", "getStatus", "()Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Status;", "routeFirstTypes", "", "getRouteFirstTypes", "()Ljava/util/List;", "didShowTip", "", "getDidShowTip", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "experimentId", "getExperimentId", WayfindingOverviewFirstTimeHelper.STOP_ARRIVAL_GUIDANCE_KEY_IS_TRAINING_ENABLED, "equals", "other", "", "hashCode", "", "Status", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryOverviewGuidanceStatusEventContent extends EventContent {
    private final String appLanguage;
    private final Boolean didShowTip;
    private final String experimentId;
    private final String guidanceId;
    private final Boolean isTrainingEnabled;
    private final List<String> routeFirstTypes;
    private final Status status;
    private final String suggestionId;

    /* JADX INFO: compiled from: ItineraryOverviewGuidanceStatusEventContent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005J\u0010\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u0005J\u0010\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0005J\u0010\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0011J\u0016\u0010-\u001a\u00020\u00002\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017J\u0015\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010/J\u0010\u00100\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0015\u00101\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010/J\u0006\u00102\u001a\u000203R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010#\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\tR\u001e\u0010&\u001a\u0004\u0018\u00010\u001dX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!¨\u00064"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Builder;", "", "<init>", "()V", "internalguidanceId", "", "getInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalsuggestionId", "getInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release", "setInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release", "internalappLanguage", "getInternalappLanguage$RabbitInstructionServiceClient_Kotlin_release", "setInternalappLanguage$RabbitInstructionServiceClient_Kotlin_release", "internalstatus", "Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Status;", "getInternalstatus$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Status;", "setInternalstatus$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Status;)V", "internalrouteFirstTypes", "", "getInternalrouteFirstTypes$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalrouteFirstTypes$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internaldidShowTip", "", "getInternaldidShowTip$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/Boolean;", "setInternaldidShowTip$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "internalexperimentId", "getInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release", "setInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release", "internalisTrainingEnabled", "getInternalisTrainingEnabled$RabbitInstructionServiceClient_Kotlin_release", "setInternalisTrainingEnabled$RabbitInstructionServiceClient_Kotlin_release", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "suggestionId", "appLanguage", "status", "routeFirstTypes", "didShowTip", "(Ljava/lang/Boolean;)Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Builder;", "experimentId", WayfindingOverviewFirstTimeHelper.STOP_ARRIVAL_GUIDANCE_KEY_IS_TRAINING_ENABLED, JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalappLanguage;
        private Boolean internaldidShowTip;
        private String internalexperimentId;
        private String internalguidanceId;
        private Boolean internalisTrainingEnabled;
        private List<String> internalrouteFirstTypes;
        private Status internalstatus;
        private String internalsuggestionId;

        public final Builder appLanguage(String appLanguage) {
            this.internalappLanguage = appLanguage;
            return this;
        }

        public final ItineraryOverviewGuidanceStatusEventContent build() {
            return new ItineraryOverviewGuidanceStatusEventContent(this, null);
        }

        public final Builder didShowTip(Boolean didShowTip) {
            this.internaldidShowTip = didShowTip;
            return this;
        }

        public final Builder experimentId(String experimentId) {
            this.internalexperimentId = experimentId;
            return this;
        }

        /* JADX INFO: renamed from: getInternalappLanguage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalappLanguage() {
            return this.internalappLanguage;
        }

        /* JADX INFO: renamed from: getInternaldidShowTip$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternaldidShowTip() {
            return this.internaldidShowTip;
        }

        /* JADX INFO: renamed from: getInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalexperimentId() {
            return this.internalexperimentId;
        }

        /* JADX INFO: renamed from: getInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalguidanceId() {
            return this.internalguidanceId;
        }

        /* JADX INFO: renamed from: getInternalisTrainingEnabled$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Boolean getInternalisTrainingEnabled() {
            return this.internalisTrainingEnabled;
        }

        public final List<String> getInternalrouteFirstTypes$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalrouteFirstTypes;
        }

        /* JADX INFO: renamed from: getInternalstatus$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final Status getInternalstatus() {
            return this.internalstatus;
        }

        /* JADX INFO: renamed from: getInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalsuggestionId() {
            return this.internalsuggestionId;
        }

        public final Builder guidanceId(String guidanceId) {
            this.internalguidanceId = guidanceId;
            return this;
        }

        public final Builder isTrainingEnabled(Boolean isTrainingEnabled) {
            this.internalisTrainingEnabled = isTrainingEnabled;
            return this;
        }

        public final Builder routeFirstTypes(List<String> routeFirstTypes) {
            this.internalrouteFirstTypes = routeFirstTypes;
            return this;
        }

        public final void setInternalappLanguage$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalappLanguage = str;
        }

        public final void setInternaldidShowTip$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internaldidShowTip = bool;
        }

        public final void setInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalexperimentId = str;
        }

        public final void setInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalguidanceId = str;
        }

        public final void setInternalisTrainingEnabled$RabbitInstructionServiceClient_Kotlin_release(Boolean bool) {
            this.internalisTrainingEnabled = bool;
        }

        public final void setInternalrouteFirstTypes$RabbitInstructionServiceClient_Kotlin_release(List<String> list) {
            this.internalrouteFirstTypes = list;
        }

        public final void setInternalstatus$RabbitInstructionServiceClient_Kotlin_release(Status status) {
            this.internalstatus = status;
        }

        public final void setInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalsuggestionId = str;
        }

        public final Builder status(Status status) {
            this.internalstatus = status;
            return this;
        }

        public final Builder suggestionId(String suggestionId) {
            this.internalsuggestionId = suggestionId;
            return this;
        }
    }

    /* JADX INFO: compiled from: ItineraryOverviewGuidanceStatusEventContent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Status;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "NOT_SUPPORTED", "NOT_STARTED", "PENDING", "COMPLETED", "FAILED", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Status {
        NOT_SUPPORTED("NOT_SUPPORTED"),
        NOT_STARTED("NOT_STARTED"),
        PENDING("PENDING"),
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

    private ItineraryOverviewGuidanceStatusEventContent(Builder builder) {
        String internalguidanceId = builder.getInternalguidanceId();
        Intrinsics.checkNotNull(internalguidanceId);
        this.guidanceId = internalguidanceId;
        String internalsuggestionId = builder.getInternalsuggestionId();
        Intrinsics.checkNotNull(internalsuggestionId);
        this.suggestionId = internalsuggestionId;
        String internalappLanguage = builder.getInternalappLanguage();
        Intrinsics.checkNotNull(internalappLanguage);
        this.appLanguage = internalappLanguage;
        Status internalstatus = builder.getInternalstatus();
        Intrinsics.checkNotNull(internalstatus);
        this.status = internalstatus;
        this.routeFirstTypes = builder.getInternalrouteFirstTypes$RabbitInstructionServiceClient_Kotlin_release();
        this.didShowTip = builder.getInternaldidShowTip();
        this.experimentId = builder.getInternalexperimentId();
        this.isTrainingEnabled = builder.getInternalisTrainingEnabled();
    }

    public /* synthetic */ ItineraryOverviewGuidanceStatusEventContent(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ItineraryOverviewGuidanceStatusEventContent.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ItineraryOverviewGuidanceStatusEventContent");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ItineraryOverviewGuidanceStatusEventContent) other).hashCode()));
    }

    public final String getAppLanguage() {
        return this.appLanguage;
    }

    public final Boolean getDidShowTip() {
        return this.didShowTip;
    }

    public final String getExperimentId() {
        return this.experimentId;
    }

    public final String getGuidanceId() {
        return this.guidanceId;
    }

    public final List<String> getRouteFirstTypes() {
        return this.routeFirstTypes;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final String getSuggestionId() {
        return this.suggestionId;
    }

    public int hashCode() {
        int iHashCode = (this.status.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.guidanceId.hashCode() * 31, 31, this.suggestionId), 31, this.appLanguage)) * 31;
        List<String> list = this.routeFirstTypes;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        Boolean bool = this.didShowTip;
        int iHashCode3 = (iHashCode2 + (bool != null ? Boolean.hashCode(bool.booleanValue()) : 0)) * 31;
        String str = this.experimentId;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool2 = this.isTrainingEnabled;
        return iHashCode4 + (bool2 != null ? Boolean.hashCode(bool2.booleanValue()) : 0);
    }

    /* JADX INFO: renamed from: isTrainingEnabled, reason: from getter */
    public final Boolean getIsTrainingEnabled() {
        return this.isTrainingEnabled;
    }
}
