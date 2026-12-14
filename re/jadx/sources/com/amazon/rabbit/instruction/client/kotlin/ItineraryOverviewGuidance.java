package com.amazon.rabbit.instruction.client.kotlin;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.ftux.SecureAccessGuidanceInputBuilderImpl;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryOverviewGuidance.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001=B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0096\u0082\u0004J\n\u0010;\u001a\u00020<H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0011\u0010\u001a\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0011\u0010\u001c\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\tR\u0011\u0010\u001e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\tR\u0013\u0010'\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\tR\u0013\u0010)\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\tR\u0013\u0010+\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\tR\u0013\u0010-\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\tR\u0013\u0010/\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\tR\u0013\u00101\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\tR\u0013\u00103\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\tR\u0013\u00105\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\t¨\u0006>"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidance;", "Lcom/amazon/rabbit/instruction/client/kotlin/Content;", "builder", "Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidance$Builder;", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidance$Builder;)V", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "", "getGuidanceId", "()Ljava/lang/String;", "suggestionId", "getSuggestionId", "headerImage", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getHeaderImage", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "overviewTitle", "getOverviewTitle", "overviewDayString", "getOverviewDayString", "stopCountLabel", "getStopCountLabel", "packageCountLabel", "getPackageCountLabel", "routeFirstsTitlePrefix", "getRouteFirstsTitlePrefix", "routeFirstsTitle", "getRouteFirstsTitle", "stopListHeaderLabel", "getStopListHeaderLabel", "routeFirstsStopMarkerIcon", "getRouteFirstsStopMarkerIcon", "routeFirstsToShow", "", "Lcom/amazon/rabbit/instruction/client/kotlin/RouteFirst;", "getRouteFirstsToShow", "()Ljava/util/List;", "buttonText", "getButtonText", "tip", "getTip", "locationCountLabel", "getLocationCountLabel", "stopLocationInfoPopupTitle", "getStopLocationInfoPopupTitle", "stopLocationInfoPopupBody", "getStopLocationInfoPopupBody", "singleGroupedStopString", "getSingleGroupedStopString", "numGroupedStopsString", "getNumGroupedStopsString", "groupedStopLocationCountString", "getGroupedStopLocationCountString", "experimentId", "getExperimentId", "equals", "", "other", "", "hashCode", "", "Builder", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryOverviewGuidance extends Content {
    private final String buttonText;
    private final String experimentId;
    private final String groupedStopLocationCountString;
    private final String guidanceId;
    private final ImageReference headerImage;
    private final String locationCountLabel;
    private final String numGroupedStopsString;
    private final String overviewDayString;
    private final String overviewTitle;
    private final String packageCountLabel;
    private final ImageReference routeFirstsStopMarkerIcon;
    private final String routeFirstsTitle;
    private final String routeFirstsTitlePrefix;
    private final List<RouteFirst> routeFirstsToShow;
    private final String singleGroupedStopString;
    private final String stopCountLabel;
    private final String stopListHeaderLabel;
    private final String stopLocationInfoPopupBody;
    private final String stopLocationInfoPopupTitle;
    private final String suggestionId;
    private final String tip;

    /* JADX INFO: compiled from: ItineraryOverviewGuidance.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010M\u001a\u00020\u00002\b\u0010M\u001a\u0004\u0018\u00010\u0005J\u0010\u0010N\u001a\u00020\u00002\b\u0010N\u001a\u0004\u0018\u00010\u0005J\u0010\u0010O\u001a\u00020\u00002\b\u0010O\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010P\u001a\u00020\u00002\b\u0010P\u001a\u0004\u0018\u00010\u0005J\u0010\u0010Q\u001a\u00020\u00002\b\u0010Q\u001a\u0004\u0018\u00010\u0005J\u0010\u0010R\u001a\u00020\u00002\b\u0010R\u001a\u0004\u0018\u00010\u0005J\u0010\u0010S\u001a\u00020\u00002\b\u0010S\u001a\u0004\u0018\u00010\u0005J\u0010\u0010T\u001a\u00020\u00002\b\u0010T\u001a\u0004\u0018\u00010\u0005J\u0010\u0010U\u001a\u00020\u00002\b\u0010U\u001a\u0004\u0018\u00010\u0005J\u0010\u0010V\u001a\u00020\u00002\b\u0010V\u001a\u0004\u0018\u00010\u0005J\u0010\u0010W\u001a\u00020\u00002\b\u0010W\u001a\u0004\u0018\u00010\u000eJ\u0016\u0010X\u001a\u00020\u00002\u000e\u0010X\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,J\u0010\u0010Y\u001a\u00020\u00002\b\u0010Y\u001a\u0004\u0018\u00010\u0005J\u0010\u0010Z\u001a\u00020\u00002\b\u0010Z\u001a\u0004\u0018\u00010\u0005J\u0010\u0010[\u001a\u00020\u00002\b\u0010[\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\\\u001a\u00020\u00002\b\u0010\\\u001a\u0004\u0018\u00010\u0005J\u0010\u0010]\u001a\u00020\u00002\b\u0010]\u001a\u0004\u0018\u00010\u0005J\u0010\u0010^\u001a\u00020\u00002\b\u0010^\u001a\u0004\u0018\u00010\u0005J\u0010\u0010_\u001a\u00020\u00002\b\u0010_\u001a\u0004\u0018\u00010\u0005J\u0010\u0010`\u001a\u00020\u00002\b\u0010`\u001a\u0004\u0018\u00010\u0005J\u0010\u0010a\u001a\u00020\u00002\b\u0010a\u001a\u0004\u0018\u00010\u0005J\u0006\u0010b\u001a\u00020cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R\"\u0010+\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0007\"\u0004\b4\u0010\tR\u001c\u00105\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0007\"\u0004\b7\u0010\tR\u001c\u00108\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0007\"\u0004\b:\u0010\tR\u001c\u0010;\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0007\"\u0004\b=\u0010\tR\u001c\u0010>\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0007\"\u0004\b@\u0010\tR\u001c\u0010A\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0007\"\u0004\bC\u0010\tR\u001c\u0010D\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0007\"\u0004\bF\u0010\tR\u001c\u0010G\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u0007\"\u0004\bI\u0010\tR\u001c\u0010J\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010\u0007\"\u0004\bL\u0010\t¨\u0006d"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidance$Builder;", "", "<init>", "()V", "internalguidanceId", "", "getInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/lang/String;", "setInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/lang/String;)V", "internalsuggestionId", "getInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release", "setInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release", "internalheaderImage", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "setInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release", "(Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;)V", "internaloverviewTitle", "getInternaloverviewTitle$RabbitInstructionServiceClient_Kotlin_release", "setInternaloverviewTitle$RabbitInstructionServiceClient_Kotlin_release", "internaloverviewDayString", "getInternaloverviewDayString$RabbitInstructionServiceClient_Kotlin_release", "setInternaloverviewDayString$RabbitInstructionServiceClient_Kotlin_release", "internalstopCountLabel", "getInternalstopCountLabel$RabbitInstructionServiceClient_Kotlin_release", "setInternalstopCountLabel$RabbitInstructionServiceClient_Kotlin_release", "internalpackageCountLabel", "getInternalpackageCountLabel$RabbitInstructionServiceClient_Kotlin_release", "setInternalpackageCountLabel$RabbitInstructionServiceClient_Kotlin_release", "internalrouteFirstsTitlePrefix", "getInternalrouteFirstsTitlePrefix$RabbitInstructionServiceClient_Kotlin_release", "setInternalrouteFirstsTitlePrefix$RabbitInstructionServiceClient_Kotlin_release", "internalrouteFirstsTitle", "getInternalrouteFirstsTitle$RabbitInstructionServiceClient_Kotlin_release", "setInternalrouteFirstsTitle$RabbitInstructionServiceClient_Kotlin_release", "internalstopListHeaderLabel", "getInternalstopListHeaderLabel$RabbitInstructionServiceClient_Kotlin_release", "setInternalstopListHeaderLabel$RabbitInstructionServiceClient_Kotlin_release", "internalrouteFirstsStopMarkerIcon", "getInternalrouteFirstsStopMarkerIcon$RabbitInstructionServiceClient_Kotlin_release", "setInternalrouteFirstsStopMarkerIcon$RabbitInstructionServiceClient_Kotlin_release", "internalrouteFirstsToShow", "", "Lcom/amazon/rabbit/instruction/client/kotlin/RouteFirst;", "getInternalrouteFirstsToShow$RabbitInstructionServiceClient_Kotlin_release", "()Ljava/util/List;", "setInternalrouteFirstsToShow$RabbitInstructionServiceClient_Kotlin_release", "(Ljava/util/List;)V", "internalbuttonText", "getInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release", "setInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release", "internaltip", "getInternaltip$RabbitInstructionServiceClient_Kotlin_release", "setInternaltip$RabbitInstructionServiceClient_Kotlin_release", "internallocationCountLabel", "getInternallocationCountLabel$RabbitInstructionServiceClient_Kotlin_release", "setInternallocationCountLabel$RabbitInstructionServiceClient_Kotlin_release", "internalstopLocationInfoPopupTitle", "getInternalstopLocationInfoPopupTitle$RabbitInstructionServiceClient_Kotlin_release", "setInternalstopLocationInfoPopupTitle$RabbitInstructionServiceClient_Kotlin_release", "internalstopLocationInfoPopupBody", "getInternalstopLocationInfoPopupBody$RabbitInstructionServiceClient_Kotlin_release", "setInternalstopLocationInfoPopupBody$RabbitInstructionServiceClient_Kotlin_release", "internalsingleGroupedStopString", "getInternalsingleGroupedStopString$RabbitInstructionServiceClient_Kotlin_release", "setInternalsingleGroupedStopString$RabbitInstructionServiceClient_Kotlin_release", "internalnumGroupedStopsString", "getInternalnumGroupedStopsString$RabbitInstructionServiceClient_Kotlin_release", "setInternalnumGroupedStopsString$RabbitInstructionServiceClient_Kotlin_release", "internalgroupedStopLocationCountString", "getInternalgroupedStopLocationCountString$RabbitInstructionServiceClient_Kotlin_release", "setInternalgroupedStopLocationCountString$RabbitInstructionServiceClient_Kotlin_release", "internalexperimentId", "getInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release", "setInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "suggestionId", "headerImage", "overviewTitle", "overviewDayString", "stopCountLabel", "packageCountLabel", "routeFirstsTitlePrefix", "routeFirstsTitle", "stopListHeaderLabel", "routeFirstsStopMarkerIcon", "routeFirstsToShow", "buttonText", "tip", "locationCountLabel", "stopLocationInfoPopupTitle", "stopLocationInfoPopupBody", "singleGroupedStopString", "numGroupedStopsString", "groupedStopLocationCountString", "experimentId", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidance;", "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private String internalbuttonText;
        private String internalexperimentId;
        private String internalgroupedStopLocationCountString;
        private String internalguidanceId;
        private ImageReference internalheaderImage;
        private String internallocationCountLabel;
        private String internalnumGroupedStopsString;
        private String internaloverviewDayString;
        private String internaloverviewTitle;
        private String internalpackageCountLabel;
        private ImageReference internalrouteFirstsStopMarkerIcon;
        private String internalrouteFirstsTitle;
        private String internalrouteFirstsTitlePrefix;
        private List<RouteFirst> internalrouteFirstsToShow;
        private String internalsingleGroupedStopString;
        private String internalstopCountLabel;
        private String internalstopListHeaderLabel;
        private String internalstopLocationInfoPopupBody;
        private String internalstopLocationInfoPopupTitle;
        private String internalsuggestionId;
        private String internaltip;

        public final ItineraryOverviewGuidance build() {
            return new ItineraryOverviewGuidance(this, null);
        }

        public final Builder buttonText(String buttonText) {
            this.internalbuttonText = buttonText;
            return this;
        }

        public final Builder experimentId(String experimentId) {
            this.internalexperimentId = experimentId;
            return this;
        }

        /* JADX INFO: renamed from: getInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalbuttonText() {
            return this.internalbuttonText;
        }

        /* JADX INFO: renamed from: getInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalexperimentId() {
            return this.internalexperimentId;
        }

        /* JADX INFO: renamed from: getInternalgroupedStopLocationCountString$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalgroupedStopLocationCountString() {
            return this.internalgroupedStopLocationCountString;
        }

        /* JADX INFO: renamed from: getInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalguidanceId() {
            return this.internalguidanceId;
        }

        /* JADX INFO: renamed from: getInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ImageReference getInternalheaderImage() {
            return this.internalheaderImage;
        }

        /* JADX INFO: renamed from: getInternallocationCountLabel$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternallocationCountLabel() {
            return this.internallocationCountLabel;
        }

        /* JADX INFO: renamed from: getInternalnumGroupedStopsString$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalnumGroupedStopsString() {
            return this.internalnumGroupedStopsString;
        }

        /* JADX INFO: renamed from: getInternaloverviewDayString$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaloverviewDayString() {
            return this.internaloverviewDayString;
        }

        /* JADX INFO: renamed from: getInternaloverviewTitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaloverviewTitle() {
            return this.internaloverviewTitle;
        }

        /* JADX INFO: renamed from: getInternalpackageCountLabel$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalpackageCountLabel() {
            return this.internalpackageCountLabel;
        }

        /* JADX INFO: renamed from: getInternalrouteFirstsStopMarkerIcon$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final ImageReference getInternalrouteFirstsStopMarkerIcon() {
            return this.internalrouteFirstsStopMarkerIcon;
        }

        /* JADX INFO: renamed from: getInternalrouteFirstsTitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalrouteFirstsTitle() {
            return this.internalrouteFirstsTitle;
        }

        /* JADX INFO: renamed from: getInternalrouteFirstsTitlePrefix$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalrouteFirstsTitlePrefix() {
            return this.internalrouteFirstsTitlePrefix;
        }

        public final List<RouteFirst> getInternalrouteFirstsToShow$RabbitInstructionServiceClient_Kotlin_release() {
            return this.internalrouteFirstsToShow;
        }

        /* JADX INFO: renamed from: getInternalsingleGroupedStopString$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalsingleGroupedStopString() {
            return this.internalsingleGroupedStopString;
        }

        /* JADX INFO: renamed from: getInternalstopCountLabel$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstopCountLabel() {
            return this.internalstopCountLabel;
        }

        /* JADX INFO: renamed from: getInternalstopListHeaderLabel$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstopListHeaderLabel() {
            return this.internalstopListHeaderLabel;
        }

        /* JADX INFO: renamed from: getInternalstopLocationInfoPopupBody$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstopLocationInfoPopupBody() {
            return this.internalstopLocationInfoPopupBody;
        }

        /* JADX INFO: renamed from: getInternalstopLocationInfoPopupTitle$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalstopLocationInfoPopupTitle() {
            return this.internalstopLocationInfoPopupTitle;
        }

        /* JADX INFO: renamed from: getInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternalsuggestionId() {
            return this.internalsuggestionId;
        }

        /* JADX INFO: renamed from: getInternaltip$RabbitInstructionServiceClient_Kotlin_release, reason: from getter */
        public final String getInternaltip() {
            return this.internaltip;
        }

        public final Builder groupedStopLocationCountString(String groupedStopLocationCountString) {
            this.internalgroupedStopLocationCountString = groupedStopLocationCountString;
            return this;
        }

        public final Builder guidanceId(String guidanceId) {
            this.internalguidanceId = guidanceId;
            return this;
        }

        public final Builder headerImage(ImageReference headerImage) {
            this.internalheaderImage = headerImage;
            return this;
        }

        public final Builder locationCountLabel(String locationCountLabel) {
            this.internallocationCountLabel = locationCountLabel;
            return this;
        }

        public final Builder numGroupedStopsString(String numGroupedStopsString) {
            this.internalnumGroupedStopsString = numGroupedStopsString;
            return this;
        }

        public final Builder overviewDayString(String overviewDayString) {
            this.internaloverviewDayString = overviewDayString;
            return this;
        }

        public final Builder overviewTitle(String overviewTitle) {
            this.internaloverviewTitle = overviewTitle;
            return this;
        }

        public final Builder packageCountLabel(String packageCountLabel) {
            this.internalpackageCountLabel = packageCountLabel;
            return this;
        }

        public final Builder routeFirstsStopMarkerIcon(ImageReference routeFirstsStopMarkerIcon) {
            this.internalrouteFirstsStopMarkerIcon = routeFirstsStopMarkerIcon;
            return this;
        }

        public final Builder routeFirstsTitle(String routeFirstsTitle) {
            this.internalrouteFirstsTitle = routeFirstsTitle;
            return this;
        }

        public final Builder routeFirstsTitlePrefix(String routeFirstsTitlePrefix) {
            this.internalrouteFirstsTitlePrefix = routeFirstsTitlePrefix;
            return this;
        }

        public final Builder routeFirstsToShow(List<RouteFirst> routeFirstsToShow) {
            this.internalrouteFirstsToShow = routeFirstsToShow;
            return this;
        }

        public final void setInternalbuttonText$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalbuttonText = str;
        }

        public final void setInternalexperimentId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalexperimentId = str;
        }

        public final void setInternalgroupedStopLocationCountString$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalgroupedStopLocationCountString = str;
        }

        public final void setInternalguidanceId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalguidanceId = str;
        }

        public final void setInternalheaderImage$RabbitInstructionServiceClient_Kotlin_release(ImageReference imageReference) {
            this.internalheaderImage = imageReference;
        }

        public final void setInternallocationCountLabel$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internallocationCountLabel = str;
        }

        public final void setInternalnumGroupedStopsString$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalnumGroupedStopsString = str;
        }

        public final void setInternaloverviewDayString$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaloverviewDayString = str;
        }

        public final void setInternaloverviewTitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaloverviewTitle = str;
        }

        public final void setInternalpackageCountLabel$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalpackageCountLabel = str;
        }

        public final void setInternalrouteFirstsStopMarkerIcon$RabbitInstructionServiceClient_Kotlin_release(ImageReference imageReference) {
            this.internalrouteFirstsStopMarkerIcon = imageReference;
        }

        public final void setInternalrouteFirstsTitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalrouteFirstsTitle = str;
        }

        public final void setInternalrouteFirstsTitlePrefix$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalrouteFirstsTitlePrefix = str;
        }

        public final void setInternalrouteFirstsToShow$RabbitInstructionServiceClient_Kotlin_release(List<RouteFirst> list) {
            this.internalrouteFirstsToShow = list;
        }

        public final void setInternalsingleGroupedStopString$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalsingleGroupedStopString = str;
        }

        public final void setInternalstopCountLabel$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstopCountLabel = str;
        }

        public final void setInternalstopListHeaderLabel$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstopListHeaderLabel = str;
        }

        public final void setInternalstopLocationInfoPopupBody$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstopLocationInfoPopupBody = str;
        }

        public final void setInternalstopLocationInfoPopupTitle$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalstopLocationInfoPopupTitle = str;
        }

        public final void setInternalsuggestionId$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internalsuggestionId = str;
        }

        public final void setInternaltip$RabbitInstructionServiceClient_Kotlin_release(String str) {
            this.internaltip = str;
        }

        public final Builder singleGroupedStopString(String singleGroupedStopString) {
            this.internalsingleGroupedStopString = singleGroupedStopString;
            return this;
        }

        public final Builder stopCountLabel(String stopCountLabel) {
            this.internalstopCountLabel = stopCountLabel;
            return this;
        }

        public final Builder stopListHeaderLabel(String stopListHeaderLabel) {
            this.internalstopListHeaderLabel = stopListHeaderLabel;
            return this;
        }

        public final Builder stopLocationInfoPopupBody(String stopLocationInfoPopupBody) {
            this.internalstopLocationInfoPopupBody = stopLocationInfoPopupBody;
            return this;
        }

        public final Builder stopLocationInfoPopupTitle(String stopLocationInfoPopupTitle) {
            this.internalstopLocationInfoPopupTitle = stopLocationInfoPopupTitle;
            return this;
        }

        public final Builder suggestionId(String suggestionId) {
            this.internalsuggestionId = suggestionId;
            return this;
        }

        public final Builder tip(String tip) {
            this.internaltip = tip;
            return this;
        }
    }

    private ItineraryOverviewGuidance(Builder builder) {
        String internalguidanceId = builder.getInternalguidanceId();
        Intrinsics.checkNotNull(internalguidanceId);
        this.guidanceId = internalguidanceId;
        String internalsuggestionId = builder.getInternalsuggestionId();
        Intrinsics.checkNotNull(internalsuggestionId);
        this.suggestionId = internalsuggestionId;
        ImageReference internalheaderImage = builder.getInternalheaderImage();
        Intrinsics.checkNotNull(internalheaderImage);
        this.headerImage = internalheaderImage;
        String internaloverviewTitle = builder.getInternaloverviewTitle();
        Intrinsics.checkNotNull(internaloverviewTitle);
        this.overviewTitle = internaloverviewTitle;
        String internaloverviewDayString = builder.getInternaloverviewDayString();
        Intrinsics.checkNotNull(internaloverviewDayString);
        this.overviewDayString = internaloverviewDayString;
        String internalstopCountLabel = builder.getInternalstopCountLabel();
        Intrinsics.checkNotNull(internalstopCountLabel);
        this.stopCountLabel = internalstopCountLabel;
        String internalpackageCountLabel = builder.getInternalpackageCountLabel();
        Intrinsics.checkNotNull(internalpackageCountLabel);
        this.packageCountLabel = internalpackageCountLabel;
        String internalrouteFirstsTitlePrefix = builder.getInternalrouteFirstsTitlePrefix();
        Intrinsics.checkNotNull(internalrouteFirstsTitlePrefix);
        this.routeFirstsTitlePrefix = internalrouteFirstsTitlePrefix;
        String internalrouteFirstsTitle = builder.getInternalrouteFirstsTitle();
        Intrinsics.checkNotNull(internalrouteFirstsTitle);
        this.routeFirstsTitle = internalrouteFirstsTitle;
        String internalstopListHeaderLabel = builder.getInternalstopListHeaderLabel();
        Intrinsics.checkNotNull(internalstopListHeaderLabel);
        this.stopListHeaderLabel = internalstopListHeaderLabel;
        ImageReference internalrouteFirstsStopMarkerIcon = builder.getInternalrouteFirstsStopMarkerIcon();
        Intrinsics.checkNotNull(internalrouteFirstsStopMarkerIcon);
        this.routeFirstsStopMarkerIcon = internalrouteFirstsStopMarkerIcon;
        List<RouteFirst> internalrouteFirstsToShow$RabbitInstructionServiceClient_Kotlin_release = builder.getInternalrouteFirstsToShow$RabbitInstructionServiceClient_Kotlin_release();
        Intrinsics.checkNotNull(internalrouteFirstsToShow$RabbitInstructionServiceClient_Kotlin_release);
        this.routeFirstsToShow = internalrouteFirstsToShow$RabbitInstructionServiceClient_Kotlin_release;
        String internalbuttonText = builder.getInternalbuttonText();
        Intrinsics.checkNotNull(internalbuttonText);
        this.buttonText = internalbuttonText;
        this.tip = builder.getInternaltip();
        this.locationCountLabel = builder.getInternallocationCountLabel();
        this.stopLocationInfoPopupTitle = builder.getInternalstopLocationInfoPopupTitle();
        this.stopLocationInfoPopupBody = builder.getInternalstopLocationInfoPopupBody();
        this.singleGroupedStopString = builder.getInternalsingleGroupedStopString();
        this.numGroupedStopsString = builder.getInternalnumGroupedStopsString();
        this.groupedStopLocationCountString = builder.getInternalgroupedStopLocationCountString();
        this.experimentId = builder.getInternalexperimentId();
    }

    public /* synthetic */ ItineraryOverviewGuidance(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(other != null ? other.getClass() : null, ItineraryOverviewGuidance.class)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.amazon.rabbit.instruction.client.kotlin.ItineraryOverviewGuidance");
        return Integer.valueOf(hashCode()).equals(Integer.valueOf(((ItineraryOverviewGuidance) other).hashCode()));
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getExperimentId() {
        return this.experimentId;
    }

    public final String getGroupedStopLocationCountString() {
        return this.groupedStopLocationCountString;
    }

    public final String getGuidanceId() {
        return this.guidanceId;
    }

    public final ImageReference getHeaderImage() {
        return this.headerImage;
    }

    public final String getLocationCountLabel() {
        return this.locationCountLabel;
    }

    public final String getNumGroupedStopsString() {
        return this.numGroupedStopsString;
    }

    public final String getOverviewDayString() {
        return this.overviewDayString;
    }

    public final String getOverviewTitle() {
        return this.overviewTitle;
    }

    public final String getPackageCountLabel() {
        return this.packageCountLabel;
    }

    public final ImageReference getRouteFirstsStopMarkerIcon() {
        return this.routeFirstsStopMarkerIcon;
    }

    public final String getRouteFirstsTitle() {
        return this.routeFirstsTitle;
    }

    public final String getRouteFirstsTitlePrefix() {
        return this.routeFirstsTitlePrefix;
    }

    public final List<RouteFirst> getRouteFirstsToShow() {
        return this.routeFirstsToShow;
    }

    public final String getSingleGroupedStopString() {
        return this.singleGroupedStopString;
    }

    public final String getStopCountLabel() {
        return this.stopCountLabel;
    }

    public final String getStopListHeaderLabel() {
        return this.stopListHeaderLabel;
    }

    public final String getStopLocationInfoPopupBody() {
        return this.stopLocationInfoPopupBody;
    }

    public final String getStopLocationInfoPopupTitle() {
        return this.stopLocationInfoPopupTitle;
    }

    public final String getSuggestionId() {
        return this.suggestionId;
    }

    public final String getTip() {
        return this.tip;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.routeFirstsToShow.toString().hashCode() + ((this.routeFirstsStopMarkerIcon.toString().hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.headerImage.toString().hashCode() + c$$ExternalSyntheticOutline0.m(this.guidanceId.hashCode() * 31, 31, this.suggestionId)) * 31, 31, this.overviewTitle), 31, this.overviewDayString), 31, this.stopCountLabel), 31, this.packageCountLabel), 31, this.routeFirstsTitlePrefix), 31, this.routeFirstsTitle), 31, this.stopListHeaderLabel)) * 31)) * 31, 31, this.buttonText);
        String str = this.tip;
        int iHashCode = (iM + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.locationCountLabel;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.stopLocationInfoPopupTitle;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.stopLocationInfoPopupBody;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.singleGroupedStopString;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.numGroupedStopsString;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.groupedStopLocationCountString;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.experimentId;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }
}
