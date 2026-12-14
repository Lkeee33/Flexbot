package com.amazon.rabbit.android.guidance.itineraryoverview.bric;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.c$$ExternalSyntheticOutline0;
import a.g$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.ImageReference;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowItineraryOverviewContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0007HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0007HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0015HÆ\u0003J\t\u0010C\u001a\u00020\u0015HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010E\u001a\u00020\u001aHÆ\u0003JÉ\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001J\u0014\u0010G\u001a\u00020\u001a2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010I\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010J\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u00103¨\u0006K"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ItineraryOverview;", "", "title", "", "buttonText", "dayString", "packageCount", "", "packageCountLabel", "routeFirsts", "", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/RouteFirstStopDetails;", "routeFirstsTitle", "routeFirstsTitlePrefix", "stopListHeaderLabel", "groupedStopsHeaderLabel", "stopCount", "stopCountLabel", "locationCount", "locationCountLabel", "headerImage", "Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "routeFirstsStopMarkerIcon", "stopLocationInfoContent", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/StopLocationInfoContent;", "isTransparencyFeatureEnabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/StopLocationInfoContent;Z)V", "getTitle", "()Ljava/lang/String;", "getButtonText", "getDayString", "getPackageCount", "()I", "getPackageCountLabel", "getRouteFirsts", "()Ljava/util/List;", "getRouteFirstsTitle", "getRouteFirstsTitlePrefix", "getStopListHeaderLabel", "getGroupedStopsHeaderLabel", "getStopCount", "getStopCountLabel", "getLocationCount", "getLocationCountLabel", "getHeaderImage", "()Lcom/amazon/rabbit/instruction/client/kotlin/ImageReference;", "getRouteFirstsStopMarkerIcon", "getStopLocationInfoContent", "()Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/StopLocationInfoContent;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItineraryOverview {
    private final String buttonText;
    private final String dayString;
    private final String groupedStopsHeaderLabel;
    private final ImageReference headerImage;
    private final boolean isTransparencyFeatureEnabled;
    private final int locationCount;
    private final String locationCountLabel;
    private final int packageCount;
    private final String packageCountLabel;
    private final List<RouteFirstStopDetails> routeFirsts;
    private final ImageReference routeFirstsStopMarkerIcon;
    private final String routeFirstsTitle;
    private final String routeFirstsTitlePrefix;
    private final int stopCount;
    private final String stopCountLabel;
    private final String stopListHeaderLabel;
    private final StopLocationInfoContent stopLocationInfoContent;
    private final String title;

    public ItineraryOverview(String title, String buttonText, String dayString, int i2, String packageCountLabel, List<RouteFirstStopDetails> routeFirsts, String routeFirstsTitle, String routeFirstsTitlePrefix, String stopListHeaderLabel, String str, int i3, String stopCountLabel, int i4, String str2, ImageReference headerImage, ImageReference routeFirstsStopMarkerIcon, StopLocationInfoContent stopLocationInfoContent, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(dayString, "dayString");
        Intrinsics.checkNotNullParameter(packageCountLabel, "packageCountLabel");
        Intrinsics.checkNotNullParameter(routeFirsts, "routeFirsts");
        Intrinsics.checkNotNullParameter(routeFirstsTitle, "routeFirstsTitle");
        Intrinsics.checkNotNullParameter(routeFirstsTitlePrefix, "routeFirstsTitlePrefix");
        Intrinsics.checkNotNullParameter(stopListHeaderLabel, "stopListHeaderLabel");
        Intrinsics.checkNotNullParameter(stopCountLabel, "stopCountLabel");
        Intrinsics.checkNotNullParameter(headerImage, "headerImage");
        Intrinsics.checkNotNullParameter(routeFirstsStopMarkerIcon, "routeFirstsStopMarkerIcon");
        this.title = title;
        this.buttonText = buttonText;
        this.dayString = dayString;
        this.packageCount = i2;
        this.packageCountLabel = packageCountLabel;
        this.routeFirsts = routeFirsts;
        this.routeFirstsTitle = routeFirstsTitle;
        this.routeFirstsTitlePrefix = routeFirstsTitlePrefix;
        this.stopListHeaderLabel = stopListHeaderLabel;
        this.groupedStopsHeaderLabel = str;
        this.stopCount = i3;
        this.stopCountLabel = stopCountLabel;
        this.locationCount = i4;
        this.locationCountLabel = str2;
        this.headerImage = headerImage;
        this.routeFirstsStopMarkerIcon = routeFirstsStopMarkerIcon;
        this.stopLocationInfoContent = stopLocationInfoContent;
        this.isTransparencyFeatureEnabled = z2;
    }

    public /* synthetic */ ItineraryOverview(String str, String str2, String str3, int i2, String str4, List list, String str5, String str6, String str7, String str8, int i3, String str9, int i4, String str10, ImageReference imageReference, ImageReference imageReference2, StopLocationInfoContent stopLocationInfoContent, boolean z2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i2, str4, list, str5, str6, str7, str8, i3, str9, i4, str10, imageReference, imageReference2, (i5 & 65536) != 0 ? null : stopLocationInfoContent, (i5 & 131072) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItineraryOverview copy$default(ItineraryOverview itineraryOverview, String str, String str2, String str3, int i2, String str4, List list, String str5, String str6, String str7, String str8, int i3, String str9, int i4, String str10, ImageReference imageReference, ImageReference imageReference2, StopLocationInfoContent stopLocationInfoContent, boolean z2, int i5, Object obj) {
        boolean z3;
        StopLocationInfoContent stopLocationInfoContent2;
        String str11 = (i5 & 1) != 0 ? itineraryOverview.title : str;
        String str12 = (i5 & 2) != 0 ? itineraryOverview.buttonText : str2;
        String str13 = (i5 & 4) != 0 ? itineraryOverview.dayString : str3;
        int i6 = (i5 & 8) != 0 ? itineraryOverview.packageCount : i2;
        String str14 = (i5 & 16) != 0 ? itineraryOverview.packageCountLabel : str4;
        List list2 = (i5 & 32) != 0 ? itineraryOverview.routeFirsts : list;
        String str15 = (i5 & 64) != 0 ? itineraryOverview.routeFirstsTitle : str5;
        String str16 = (i5 & 128) != 0 ? itineraryOverview.routeFirstsTitlePrefix : str6;
        String str17 = (i5 & 256) != 0 ? itineraryOverview.stopListHeaderLabel : str7;
        String str18 = (i5 & 512) != 0 ? itineraryOverview.groupedStopsHeaderLabel : str8;
        int i7 = (i5 & 1024) != 0 ? itineraryOverview.stopCount : i3;
        String str19 = (i5 & 2048) != 0 ? itineraryOverview.stopCountLabel : str9;
        int i8 = (i5 & 4096) != 0 ? itineraryOverview.locationCount : i4;
        String str20 = (i5 & 8192) != 0 ? itineraryOverview.locationCountLabel : str10;
        String str21 = str11;
        ImageReference imageReference3 = (i5 & 16384) != 0 ? itineraryOverview.headerImage : imageReference;
        ImageReference imageReference4 = (i5 & 32768) != 0 ? itineraryOverview.routeFirstsStopMarkerIcon : imageReference2;
        StopLocationInfoContent stopLocationInfoContent3 = (i5 & 65536) != 0 ? itineraryOverview.stopLocationInfoContent : stopLocationInfoContent;
        if ((i5 & 131072) != 0) {
            stopLocationInfoContent2 = stopLocationInfoContent3;
            z3 = itineraryOverview.isTransparencyFeatureEnabled;
        } else {
            z3 = z2;
            stopLocationInfoContent2 = stopLocationInfoContent3;
        }
        return itineraryOverview.copy(str21, str12, str13, i6, str14, list2, str15, str16, str17, str18, i7, str19, i8, str20, imageReference3, imageReference4, stopLocationInfoContent2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGroupedStopsHeaderLabel() {
        return this.groupedStopsHeaderLabel;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getStopCount() {
        return this.stopCount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getStopCountLabel() {
        return this.stopCountLabel;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getLocationCount() {
        return this.locationCount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLocationCountLabel() {
        return this.locationCountLabel;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final ImageReference getHeaderImage() {
        return this.headerImage;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final ImageReference getRouteFirstsStopMarkerIcon() {
        return this.routeFirstsStopMarkerIcon;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final StopLocationInfoContent getStopLocationInfoContent() {
        return this.stopLocationInfoContent;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsTransparencyFeatureEnabled() {
        return this.isTransparencyFeatureEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDayString() {
        return this.dayString;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPackageCount() {
        return this.packageCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPackageCountLabel() {
        return this.packageCountLabel;
    }

    public final List<RouteFirstStopDetails> component6() {
        return this.routeFirsts;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRouteFirstsTitle() {
        return this.routeFirstsTitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRouteFirstsTitlePrefix() {
        return this.routeFirstsTitlePrefix;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStopListHeaderLabel() {
        return this.stopListHeaderLabel;
    }

    public final ItineraryOverview copy(String title, String buttonText, String dayString, int packageCount, String packageCountLabel, List<RouteFirstStopDetails> routeFirsts, String routeFirstsTitle, String routeFirstsTitlePrefix, String stopListHeaderLabel, String groupedStopsHeaderLabel, int stopCount, String stopCountLabel, int locationCount, String locationCountLabel, ImageReference headerImage, ImageReference routeFirstsStopMarkerIcon, StopLocationInfoContent stopLocationInfoContent, boolean isTransparencyFeatureEnabled) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(dayString, "dayString");
        Intrinsics.checkNotNullParameter(packageCountLabel, "packageCountLabel");
        Intrinsics.checkNotNullParameter(routeFirsts, "routeFirsts");
        Intrinsics.checkNotNullParameter(routeFirstsTitle, "routeFirstsTitle");
        Intrinsics.checkNotNullParameter(routeFirstsTitlePrefix, "routeFirstsTitlePrefix");
        Intrinsics.checkNotNullParameter(stopListHeaderLabel, "stopListHeaderLabel");
        Intrinsics.checkNotNullParameter(stopCountLabel, "stopCountLabel");
        Intrinsics.checkNotNullParameter(headerImage, "headerImage");
        Intrinsics.checkNotNullParameter(routeFirstsStopMarkerIcon, "routeFirstsStopMarkerIcon");
        return new ItineraryOverview(title, buttonText, dayString, packageCount, packageCountLabel, routeFirsts, routeFirstsTitle, routeFirstsTitlePrefix, stopListHeaderLabel, groupedStopsHeaderLabel, stopCount, stopCountLabel, locationCount, locationCountLabel, headerImage, routeFirstsStopMarkerIcon, stopLocationInfoContent, isTransparencyFeatureEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItineraryOverview)) {
            return false;
        }
        ItineraryOverview itineraryOverview = (ItineraryOverview) other;
        return Intrinsics.areEqual(this.title, itineraryOverview.title) && Intrinsics.areEqual(this.buttonText, itineraryOverview.buttonText) && Intrinsics.areEqual(this.dayString, itineraryOverview.dayString) && this.packageCount == itineraryOverview.packageCount && Intrinsics.areEqual(this.packageCountLabel, itineraryOverview.packageCountLabel) && Intrinsics.areEqual(this.routeFirsts, itineraryOverview.routeFirsts) && Intrinsics.areEqual(this.routeFirstsTitle, itineraryOverview.routeFirstsTitle) && Intrinsics.areEqual(this.routeFirstsTitlePrefix, itineraryOverview.routeFirstsTitlePrefix) && Intrinsics.areEqual(this.stopListHeaderLabel, itineraryOverview.stopListHeaderLabel) && Intrinsics.areEqual(this.groupedStopsHeaderLabel, itineraryOverview.groupedStopsHeaderLabel) && this.stopCount == itineraryOverview.stopCount && Intrinsics.areEqual(this.stopCountLabel, itineraryOverview.stopCountLabel) && this.locationCount == itineraryOverview.locationCount && Intrinsics.areEqual(this.locationCountLabel, itineraryOverview.locationCountLabel) && Intrinsics.areEqual(this.headerImage, itineraryOverview.headerImage) && Intrinsics.areEqual(this.routeFirstsStopMarkerIcon, itineraryOverview.routeFirstsStopMarkerIcon) && Intrinsics.areEqual(this.stopLocationInfoContent, itineraryOverview.stopLocationInfoContent) && this.isTransparencyFeatureEnabled == itineraryOverview.isTransparencyFeatureEnabled;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getDayString() {
        return this.dayString;
    }

    public final String getGroupedStopsHeaderLabel() {
        return this.groupedStopsHeaderLabel;
    }

    public final ImageReference getHeaderImage() {
        return this.headerImage;
    }

    public final int getLocationCount() {
        return this.locationCount;
    }

    public final String getLocationCountLabel() {
        return this.locationCountLabel;
    }

    public final int getPackageCount() {
        return this.packageCount;
    }

    public final String getPackageCountLabel() {
        return this.packageCountLabel;
    }

    public final List<RouteFirstStopDetails> getRouteFirsts() {
        return this.routeFirsts;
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

    public final int getStopCount() {
        return this.stopCount;
    }

    public final String getStopCountLabel() {
        return this.stopCountLabel;
    }

    public final String getStopListHeaderLabel() {
        return this.stopListHeaderLabel;
    }

    public final StopLocationInfoContent getStopLocationInfoContent() {
        return this.stopLocationInfoContent;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.packageCount, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.buttonText), 31, this.dayString), 31), 31, this.packageCountLabel), 31, this.routeFirsts), 31, this.routeFirstsTitle), 31, this.routeFirstsTitlePrefix), 31, this.stopListHeaderLabel);
        String str = this.groupedStopsHeaderLabel;
        int iM2 = F$$ExternalSyntheticOutline0.m(this.locationCount, c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.stopCount, (iM + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.stopCountLabel), 31);
        String str2 = this.locationCountLabel;
        int iHashCode = (this.routeFirstsStopMarkerIcon.hashCode() + ((this.headerImage.hashCode() + ((iM2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        StopLocationInfoContent stopLocationInfoContent = this.stopLocationInfoContent;
        return Boolean.hashCode(this.isTransparencyFeatureEnabled) + ((iHashCode + (stopLocationInfoContent != null ? stopLocationInfoContent.hashCode() : 0)) * 31);
    }

    public final boolean isTransparencyFeatureEnabled() {
        return this.isTransparencyFeatureEnabled;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.buttonText;
        String str3 = this.dayString;
        int i2 = this.packageCount;
        String str4 = this.packageCountLabel;
        List<RouteFirstStopDetails> list = this.routeFirsts;
        String str5 = this.routeFirstsTitle;
        String str6 = this.routeFirstsTitlePrefix;
        String str7 = this.stopListHeaderLabel;
        String str8 = this.groupedStopsHeaderLabel;
        int i3 = this.stopCount;
        String str9 = this.stopCountLabel;
        int i4 = this.locationCount;
        String str10 = this.locationCountLabel;
        ImageReference imageReference = this.headerImage;
        ImageReference imageReference2 = this.routeFirstsStopMarkerIcon;
        StopLocationInfoContent stopLocationInfoContent = this.stopLocationInfoContent;
        boolean z2 = this.isTransparencyFeatureEnabled;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ItineraryOverview(title=", str, ", buttonText=", str2, ", dayString=");
        F$$ExternalSyntheticOutline3.m(i2, str3, ", packageCount=", ", packageCountLabel=", sbM);
        D$$ExternalSyntheticOutline1.m(str4, ", routeFirsts=", ", routeFirstsTitle=", sbM, list);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", routeFirstsTitlePrefix=", str6, ", stopListHeaderLabel=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", groupedStopsHeaderLabel=", str8, ", stopCount=");
        g$$ExternalSyntheticOutline1.m(i3, ", stopCountLabel=", str9, ", locationCount=", sbM);
        g$$ExternalSyntheticOutline1.m(i4, ", locationCountLabel=", str10, ", headerImage=", sbM);
        sbM.append(imageReference);
        sbM.append(", routeFirstsStopMarkerIcon=");
        sbM.append(imageReference2);
        sbM.append(", stopLocationInfoContent=");
        sbM.append(stopLocationInfoContent);
        sbM.append(", isTransparencyFeatureEnabled=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
