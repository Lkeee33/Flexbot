package com.amazon.geo.routingv2.ui.utils;

import a.F$$ExternalSyntheticOutline0;
import android.graphics.Color;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.scanner.scannerview.ScanConstantsKt;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteLineColorTreatment.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\ba\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B½\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010#J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\t\u0010`\u001a\u00020\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J¿\u0002\u0010c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u0003HÆ\u0001J\u0014\u0010d\u001a\u00020e2\b\u0010f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010g\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010h\u001a\u00020iHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010%R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010%R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010%R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010%R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010%R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010%R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010%R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010%R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u0010%R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010%R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010%R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010%R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010%R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010%¨\u0006j"}, d2 = {"Lcom/amazon/geo/routingv2/ui/utils/RouteLineColorTreatment;", "", "selectedRouteColor", "", "selectedRouteBorderColor", "selectedRouteColorTrafficMild", "selectedRouteColorTrafficHeavy", "selectedRouteColorTrafficVeryHeavy", "traversedRouteColor", "multiStopRouteColor", "multiStopRouteBorderColor", "safetyRouteColorSchoolZone", "safetyRouteColorUnpavedRoad", "safetyRouteColorLowClearance", "safetyRouteStrokeColor", "safetyRouteStrokeUnpavedRoadColor", "unpavedRoadStrokeColor", "selectedRouteColorDark", "selectedRouteBorderColorDark", "selectedRouteColorTrafficMildDark", "selectedRouteColorTrafficHeavyDark", "selectedRouteColorTrafficVeryHeavyDark", "traversedRouteColorDark", "multiStopRouteColorDark", "multiStopRouteBorderColorDark", "safetyRouteColorSchoolZoneDark", "safetyRouteColorUnpavedRoadDark", "safetyRouteColorLowClearanceDark", "safetyRouteStrokeColorDark", "safetyRouteStrokeUnpavedRoadColorDark", "unpavedRoadStrokeColorDark", "safetyRouteColorLowClearanceAlt", "routeEndCircleFill", "routeEndCircleBorder", "<init>", "(IIIIIIIIIIIIIIIIIIIIIIIIIIIIIII)V", "getSelectedRouteColor", "()I", "getSelectedRouteBorderColor", "getSelectedRouteColorTrafficMild", "getSelectedRouteColorTrafficHeavy", "getSelectedRouteColorTrafficVeryHeavy", "getTraversedRouteColor", "getMultiStopRouteColor", "getMultiStopRouteBorderColor", "getSafetyRouteColorSchoolZone", "getSafetyRouteColorUnpavedRoad", "getSafetyRouteColorLowClearance", "getSafetyRouteStrokeColor", "getSafetyRouteStrokeUnpavedRoadColor", "getUnpavedRoadStrokeColor", "getSelectedRouteColorDark", "getSelectedRouteBorderColorDark", "getSelectedRouteColorTrafficMildDark", "getSelectedRouteColorTrafficHeavyDark", "getSelectedRouteColorTrafficVeryHeavyDark", "getTraversedRouteColorDark", "getMultiStopRouteColorDark", "getMultiStopRouteBorderColorDark", "getSafetyRouteColorSchoolZoneDark", "getSafetyRouteColorUnpavedRoadDark", "getSafetyRouteColorLowClearanceDark", "getSafetyRouteStrokeColorDark", "getSafetyRouteStrokeUnpavedRoadColorDark", "getUnpavedRoadStrokeColorDark", "getSafetyRouteColorLowClearanceAlt", "getRouteEndCircleFill", "getRouteEndCircleBorder", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "equals", "", "other", "hashCode", "toString", "", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteLineColorTreatment {
    private final int multiStopRouteBorderColor;
    private final int multiStopRouteBorderColorDark;
    private final int multiStopRouteColor;
    private final int multiStopRouteColorDark;
    private final int routeEndCircleBorder;
    private final int routeEndCircleFill;
    private final int safetyRouteColorLowClearance;
    private final int safetyRouteColorLowClearanceAlt;
    private final int safetyRouteColorLowClearanceDark;
    private final int safetyRouteColorSchoolZone;
    private final int safetyRouteColorSchoolZoneDark;
    private final int safetyRouteColorUnpavedRoad;
    private final int safetyRouteColorUnpavedRoadDark;
    private final int safetyRouteStrokeColor;
    private final int safetyRouteStrokeColorDark;
    private final int safetyRouteStrokeUnpavedRoadColor;
    private final int safetyRouteStrokeUnpavedRoadColorDark;
    private final int selectedRouteBorderColor;
    private final int selectedRouteBorderColorDark;
    private final int selectedRouteColor;
    private final int selectedRouteColorDark;
    private final int selectedRouteColorTrafficHeavy;
    private final int selectedRouteColorTrafficHeavyDark;
    private final int selectedRouteColorTrafficMild;
    private final int selectedRouteColorTrafficMildDark;
    private final int selectedRouteColorTrafficVeryHeavy;
    private final int selectedRouteColorTrafficVeryHeavyDark;
    private final int traversedRouteColor;
    private final int traversedRouteColorDark;
    private final int unpavedRoadStrokeColor;
    private final int unpavedRoadStrokeColorDark;

    public RouteLineColorTreatment() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Integer.MAX_VALUE, null);
    }

    public RouteLineColorTreatment(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32) {
        this.selectedRouteColor = i2;
        this.selectedRouteBorderColor = i3;
        this.selectedRouteColorTrafficMild = i4;
        this.selectedRouteColorTrafficHeavy = i5;
        this.selectedRouteColorTrafficVeryHeavy = i6;
        this.traversedRouteColor = i7;
        this.multiStopRouteColor = i8;
        this.multiStopRouteBorderColor = i9;
        this.safetyRouteColorSchoolZone = i10;
        this.safetyRouteColorUnpavedRoad = i11;
        this.safetyRouteColorLowClearance = i12;
        this.safetyRouteStrokeColor = i13;
        this.safetyRouteStrokeUnpavedRoadColor = i14;
        this.unpavedRoadStrokeColor = i15;
        this.selectedRouteColorDark = i16;
        this.selectedRouteBorderColorDark = i17;
        this.selectedRouteColorTrafficMildDark = i18;
        this.selectedRouteColorTrafficHeavyDark = i19;
        this.selectedRouteColorTrafficVeryHeavyDark = i20;
        this.traversedRouteColorDark = i21;
        this.multiStopRouteColorDark = i22;
        this.multiStopRouteBorderColorDark = i23;
        this.safetyRouteColorSchoolZoneDark = i24;
        this.safetyRouteColorUnpavedRoadDark = i25;
        this.safetyRouteColorLowClearanceDark = i26;
        this.safetyRouteStrokeColorDark = i27;
        this.safetyRouteStrokeUnpavedRoadColorDark = i28;
        this.unpavedRoadStrokeColorDark = i29;
        this.safetyRouteColorLowClearanceAlt = i30;
        this.routeEndCircleFill = i31;
        this.routeEndCircleBorder = i32;
    }

    public /* synthetic */ RouteLineColorTreatment(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, DefaultConstructorMarker defaultConstructorMarker) {
        this((i33 & 1) != 0 ? Color.parseColor("#47C2EC") : i2, (i33 & 2) != 0 ? Color.parseColor("#077398") : i3, (i33 & 4) != 0 ? Color.parseColor("#FF7A00") : i4, (i33 & 8) != 0 ? Color.parseColor("#B8002B") : i5, (i33 & 16) != 0 ? Color.parseColor("#B8002B") : i6, (i33 & 32) != 0 ? Color.parseColor("#54636C") : i7, (i33 & 64) != 0 ? Color.parseColor("#E5F6FB") : i8, (i33 & 128) != 0 ? Color.parseColor("#0A9FD2") : i9, (i33 & 256) != 0 ? Color.parseColor("#FAD000") : i10, (i33 & 512) != 0 ? Color.parseColor("#C19F72") : i11, (i33 & 1024) != 0 ? Color.parseColor("#EE4641") : i12, (i33 & 2048) != 0 ? Color.parseColor("#232F3E") : i13, (i33 & 4096) != 0 ? Color.parseColor("#534D36") : i14, (i33 & 8192) != 0 ? Color.parseColor("#927E63") : i15, (i33 & 16384) != 0 ? Color.parseColor("#00A8E1") : i16, (i33 & 32768) != 0 ? Color.parseColor("#077398") : i17, (i33 & 65536) != 0 ? Color.parseColor("#8D4502") : i18, (i33 & 131072) != 0 ? Color.parseColor("#70001A") : i19, (i33 & 262144) != 0 ? Color.parseColor("#70001A") : i20, (i33 & 524288) != 0 ? Color.parseColor("#5E6164") : i21, (i33 & 1048576) != 0 ? Color.parseColor("#B9E8F7") : i22, (i33 & 2097152) != 0 ? Color.parseColor("#47C2EC") : i23, (i33 & 4194304) != 0 ? Color.parseColor("#DAA500") : i24, (i33 & 8388608) != 0 ? Color.parseColor("#927E63") : i25, (i33 & 16777216) != 0 ? Color.parseColor("#C6302F") : i26, (i33 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? Color.parseColor("#0E171D") : i27, (i33 & 67108864) != 0 ? Color.parseColor("#242015") : i28, (i33 & 134217728) != 0 ? Color.parseColor("#F9DCB7") : i29, (i33 & 268435456) != 0 ? Color.parseColor("#F8F8FF") : i30, (i33 & 536870912) != 0 ? Color.parseColor(ScanConstantsKt.COLOR_WHITE_HEX) : i31, (i33 & 1073741824) != 0 ? Color.parseColor("#077398") : i32);
    }

    public static /* synthetic */ RouteLineColorTreatment copy$default(RouteLineColorTreatment routeLineColorTreatment, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, Object obj) {
        int i34;
        int i35;
        int i36 = (i33 & 1) != 0 ? routeLineColorTreatment.selectedRouteColor : i2;
        int i37 = (i33 & 2) != 0 ? routeLineColorTreatment.selectedRouteBorderColor : i3;
        int i38 = (i33 & 4) != 0 ? routeLineColorTreatment.selectedRouteColorTrafficMild : i4;
        int i39 = (i33 & 8) != 0 ? routeLineColorTreatment.selectedRouteColorTrafficHeavy : i5;
        int i40 = (i33 & 16) != 0 ? routeLineColorTreatment.selectedRouteColorTrafficVeryHeavy : i6;
        int i41 = (i33 & 32) != 0 ? routeLineColorTreatment.traversedRouteColor : i7;
        int i42 = (i33 & 64) != 0 ? routeLineColorTreatment.multiStopRouteColor : i8;
        int i43 = (i33 & 128) != 0 ? routeLineColorTreatment.multiStopRouteBorderColor : i9;
        int i44 = (i33 & 256) != 0 ? routeLineColorTreatment.safetyRouteColorSchoolZone : i10;
        int i45 = (i33 & 512) != 0 ? routeLineColorTreatment.safetyRouteColorUnpavedRoad : i11;
        int i46 = (i33 & 1024) != 0 ? routeLineColorTreatment.safetyRouteColorLowClearance : i12;
        int i47 = (i33 & 2048) != 0 ? routeLineColorTreatment.safetyRouteStrokeColor : i13;
        int i48 = (i33 & 4096) != 0 ? routeLineColorTreatment.safetyRouteStrokeUnpavedRoadColor : i14;
        int i49 = (i33 & 8192) != 0 ? routeLineColorTreatment.unpavedRoadStrokeColor : i15;
        int i50 = i36;
        int i51 = (i33 & 16384) != 0 ? routeLineColorTreatment.selectedRouteColorDark : i16;
        int i52 = (i33 & 32768) != 0 ? routeLineColorTreatment.selectedRouteBorderColorDark : i17;
        int i53 = (i33 & 65536) != 0 ? routeLineColorTreatment.selectedRouteColorTrafficMildDark : i18;
        int i54 = (i33 & 131072) != 0 ? routeLineColorTreatment.selectedRouteColorTrafficHeavyDark : i19;
        int i55 = (i33 & 262144) != 0 ? routeLineColorTreatment.selectedRouteColorTrafficVeryHeavyDark : i20;
        int i56 = (i33 & 524288) != 0 ? routeLineColorTreatment.traversedRouteColorDark : i21;
        int i57 = (i33 & 1048576) != 0 ? routeLineColorTreatment.multiStopRouteColorDark : i22;
        int i58 = (i33 & 2097152) != 0 ? routeLineColorTreatment.multiStopRouteBorderColorDark : i23;
        int i59 = (i33 & 4194304) != 0 ? routeLineColorTreatment.safetyRouteColorSchoolZoneDark : i24;
        int i60 = (i33 & 8388608) != 0 ? routeLineColorTreatment.safetyRouteColorUnpavedRoadDark : i25;
        int i61 = (i33 & 16777216) != 0 ? routeLineColorTreatment.safetyRouteColorLowClearanceDark : i26;
        int i62 = (i33 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? routeLineColorTreatment.safetyRouteStrokeColorDark : i27;
        int i63 = (i33 & 67108864) != 0 ? routeLineColorTreatment.safetyRouteStrokeUnpavedRoadColorDark : i28;
        int i64 = (i33 & 134217728) != 0 ? routeLineColorTreatment.unpavedRoadStrokeColorDark : i29;
        int i65 = (i33 & 268435456) != 0 ? routeLineColorTreatment.safetyRouteColorLowClearanceAlt : i30;
        int i66 = (i33 & 536870912) != 0 ? routeLineColorTreatment.routeEndCircleFill : i31;
        if ((i33 & 1073741824) != 0) {
            i35 = i66;
            i34 = routeLineColorTreatment.routeEndCircleBorder;
        } else {
            i34 = i32;
            i35 = i66;
        }
        return routeLineColorTreatment.copy(i50, i37, i38, i39, i40, i41, i42, i43, i44, i45, i46, i47, i48, i49, i51, i52, i53, i54, i55, i56, i57, i58, i59, i60, i61, i62, i63, i64, i65, i35, i34);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSelectedRouteColor() {
        return this.selectedRouteColor;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getSafetyRouteColorUnpavedRoad() {
        return this.safetyRouteColorUnpavedRoad;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getSafetyRouteColorLowClearance() {
        return this.safetyRouteColorLowClearance;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getSafetyRouteStrokeColor() {
        return this.safetyRouteStrokeColor;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getSafetyRouteStrokeUnpavedRoadColor() {
        return this.safetyRouteStrokeUnpavedRoadColor;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getUnpavedRoadStrokeColor() {
        return this.unpavedRoadStrokeColor;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getSelectedRouteColorDark() {
        return this.selectedRouteColorDark;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getSelectedRouteBorderColorDark() {
        return this.selectedRouteBorderColorDark;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getSelectedRouteColorTrafficMildDark() {
        return this.selectedRouteColorTrafficMildDark;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getSelectedRouteColorTrafficHeavyDark() {
        return this.selectedRouteColorTrafficHeavyDark;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getSelectedRouteColorTrafficVeryHeavyDark() {
        return this.selectedRouteColorTrafficVeryHeavyDark;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSelectedRouteBorderColor() {
        return this.selectedRouteBorderColor;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getTraversedRouteColorDark() {
        return this.traversedRouteColorDark;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getMultiStopRouteColorDark() {
        return this.multiStopRouteColorDark;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getMultiStopRouteBorderColorDark() {
        return this.multiStopRouteBorderColorDark;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getSafetyRouteColorSchoolZoneDark() {
        return this.safetyRouteColorSchoolZoneDark;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getSafetyRouteColorUnpavedRoadDark() {
        return this.safetyRouteColorUnpavedRoadDark;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getSafetyRouteColorLowClearanceDark() {
        return this.safetyRouteColorLowClearanceDark;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getSafetyRouteStrokeColorDark() {
        return this.safetyRouteStrokeColorDark;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getSafetyRouteStrokeUnpavedRoadColorDark() {
        return this.safetyRouteStrokeUnpavedRoadColorDark;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final int getUnpavedRoadStrokeColorDark() {
        return this.unpavedRoadStrokeColorDark;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getSafetyRouteColorLowClearanceAlt() {
        return this.safetyRouteColorLowClearanceAlt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSelectedRouteColorTrafficMild() {
        return this.selectedRouteColorTrafficMild;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final int getRouteEndCircleFill() {
        return this.routeEndCircleFill;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final int getRouteEndCircleBorder() {
        return this.routeEndCircleBorder;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSelectedRouteColorTrafficHeavy() {
        return this.selectedRouteColorTrafficHeavy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSelectedRouteColorTrafficVeryHeavy() {
        return this.selectedRouteColorTrafficVeryHeavy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTraversedRouteColor() {
        return this.traversedRouteColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMultiStopRouteColor() {
        return this.multiStopRouteColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getMultiStopRouteBorderColor() {
        return this.multiStopRouteBorderColor;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSafetyRouteColorSchoolZone() {
        return this.safetyRouteColorSchoolZone;
    }

    public final RouteLineColorTreatment copy(int selectedRouteColor, int selectedRouteBorderColor, int selectedRouteColorTrafficMild, int selectedRouteColorTrafficHeavy, int selectedRouteColorTrafficVeryHeavy, int traversedRouteColor, int multiStopRouteColor, int multiStopRouteBorderColor, int safetyRouteColorSchoolZone, int safetyRouteColorUnpavedRoad, int safetyRouteColorLowClearance, int safetyRouteStrokeColor, int safetyRouteStrokeUnpavedRoadColor, int unpavedRoadStrokeColor, int selectedRouteColorDark, int selectedRouteBorderColorDark, int selectedRouteColorTrafficMildDark, int selectedRouteColorTrafficHeavyDark, int selectedRouteColorTrafficVeryHeavyDark, int traversedRouteColorDark, int multiStopRouteColorDark, int multiStopRouteBorderColorDark, int safetyRouteColorSchoolZoneDark, int safetyRouteColorUnpavedRoadDark, int safetyRouteColorLowClearanceDark, int safetyRouteStrokeColorDark, int safetyRouteStrokeUnpavedRoadColorDark, int unpavedRoadStrokeColorDark, int safetyRouteColorLowClearanceAlt, int routeEndCircleFill, int routeEndCircleBorder) {
        return new RouteLineColorTreatment(selectedRouteColor, selectedRouteBorderColor, selectedRouteColorTrafficMild, selectedRouteColorTrafficHeavy, selectedRouteColorTrafficVeryHeavy, traversedRouteColor, multiStopRouteColor, multiStopRouteBorderColor, safetyRouteColorSchoolZone, safetyRouteColorUnpavedRoad, safetyRouteColorLowClearance, safetyRouteStrokeColor, safetyRouteStrokeUnpavedRoadColor, unpavedRoadStrokeColor, selectedRouteColorDark, selectedRouteBorderColorDark, selectedRouteColorTrafficMildDark, selectedRouteColorTrafficHeavyDark, selectedRouteColorTrafficVeryHeavyDark, traversedRouteColorDark, multiStopRouteColorDark, multiStopRouteBorderColorDark, safetyRouteColorSchoolZoneDark, safetyRouteColorUnpavedRoadDark, safetyRouteColorLowClearanceDark, safetyRouteStrokeColorDark, safetyRouteStrokeUnpavedRoadColorDark, unpavedRoadStrokeColorDark, safetyRouteColorLowClearanceAlt, routeEndCircleFill, routeEndCircleBorder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteLineColorTreatment)) {
            return false;
        }
        RouteLineColorTreatment routeLineColorTreatment = (RouteLineColorTreatment) other;
        return this.selectedRouteColor == routeLineColorTreatment.selectedRouteColor && this.selectedRouteBorderColor == routeLineColorTreatment.selectedRouteBorderColor && this.selectedRouteColorTrafficMild == routeLineColorTreatment.selectedRouteColorTrafficMild && this.selectedRouteColorTrafficHeavy == routeLineColorTreatment.selectedRouteColorTrafficHeavy && this.selectedRouteColorTrafficVeryHeavy == routeLineColorTreatment.selectedRouteColorTrafficVeryHeavy && this.traversedRouteColor == routeLineColorTreatment.traversedRouteColor && this.multiStopRouteColor == routeLineColorTreatment.multiStopRouteColor && this.multiStopRouteBorderColor == routeLineColorTreatment.multiStopRouteBorderColor && this.safetyRouteColorSchoolZone == routeLineColorTreatment.safetyRouteColorSchoolZone && this.safetyRouteColorUnpavedRoad == routeLineColorTreatment.safetyRouteColorUnpavedRoad && this.safetyRouteColorLowClearance == routeLineColorTreatment.safetyRouteColorLowClearance && this.safetyRouteStrokeColor == routeLineColorTreatment.safetyRouteStrokeColor && this.safetyRouteStrokeUnpavedRoadColor == routeLineColorTreatment.safetyRouteStrokeUnpavedRoadColor && this.unpavedRoadStrokeColor == routeLineColorTreatment.unpavedRoadStrokeColor && this.selectedRouteColorDark == routeLineColorTreatment.selectedRouteColorDark && this.selectedRouteBorderColorDark == routeLineColorTreatment.selectedRouteBorderColorDark && this.selectedRouteColorTrafficMildDark == routeLineColorTreatment.selectedRouteColorTrafficMildDark && this.selectedRouteColorTrafficHeavyDark == routeLineColorTreatment.selectedRouteColorTrafficHeavyDark && this.selectedRouteColorTrafficVeryHeavyDark == routeLineColorTreatment.selectedRouteColorTrafficVeryHeavyDark && this.traversedRouteColorDark == routeLineColorTreatment.traversedRouteColorDark && this.multiStopRouteColorDark == routeLineColorTreatment.multiStopRouteColorDark && this.multiStopRouteBorderColorDark == routeLineColorTreatment.multiStopRouteBorderColorDark && this.safetyRouteColorSchoolZoneDark == routeLineColorTreatment.safetyRouteColorSchoolZoneDark && this.safetyRouteColorUnpavedRoadDark == routeLineColorTreatment.safetyRouteColorUnpavedRoadDark && this.safetyRouteColorLowClearanceDark == routeLineColorTreatment.safetyRouteColorLowClearanceDark && this.safetyRouteStrokeColorDark == routeLineColorTreatment.safetyRouteStrokeColorDark && this.safetyRouteStrokeUnpavedRoadColorDark == routeLineColorTreatment.safetyRouteStrokeUnpavedRoadColorDark && this.unpavedRoadStrokeColorDark == routeLineColorTreatment.unpavedRoadStrokeColorDark && this.safetyRouteColorLowClearanceAlt == routeLineColorTreatment.safetyRouteColorLowClearanceAlt && this.routeEndCircleFill == routeLineColorTreatment.routeEndCircleFill && this.routeEndCircleBorder == routeLineColorTreatment.routeEndCircleBorder;
    }

    public final int getMultiStopRouteBorderColor() {
        return this.multiStopRouteBorderColor;
    }

    public final int getMultiStopRouteBorderColorDark() {
        return this.multiStopRouteBorderColorDark;
    }

    public final int getMultiStopRouteColor() {
        return this.multiStopRouteColor;
    }

    public final int getMultiStopRouteColorDark() {
        return this.multiStopRouteColorDark;
    }

    public final int getRouteEndCircleBorder() {
        return this.routeEndCircleBorder;
    }

    public final int getRouteEndCircleFill() {
        return this.routeEndCircleFill;
    }

    public final int getSafetyRouteColorLowClearance() {
        return this.safetyRouteColorLowClearance;
    }

    public final int getSafetyRouteColorLowClearanceAlt() {
        return this.safetyRouteColorLowClearanceAlt;
    }

    public final int getSafetyRouteColorLowClearanceDark() {
        return this.safetyRouteColorLowClearanceDark;
    }

    public final int getSafetyRouteColorSchoolZone() {
        return this.safetyRouteColorSchoolZone;
    }

    public final int getSafetyRouteColorSchoolZoneDark() {
        return this.safetyRouteColorSchoolZoneDark;
    }

    public final int getSafetyRouteColorUnpavedRoad() {
        return this.safetyRouteColorUnpavedRoad;
    }

    public final int getSafetyRouteColorUnpavedRoadDark() {
        return this.safetyRouteColorUnpavedRoadDark;
    }

    public final int getSafetyRouteStrokeColor() {
        return this.safetyRouteStrokeColor;
    }

    public final int getSafetyRouteStrokeColorDark() {
        return this.safetyRouteStrokeColorDark;
    }

    public final int getSafetyRouteStrokeUnpavedRoadColor() {
        return this.safetyRouteStrokeUnpavedRoadColor;
    }

    public final int getSafetyRouteStrokeUnpavedRoadColorDark() {
        return this.safetyRouteStrokeUnpavedRoadColorDark;
    }

    public final int getSelectedRouteBorderColor() {
        return this.selectedRouteBorderColor;
    }

    public final int getSelectedRouteBorderColorDark() {
        return this.selectedRouteBorderColorDark;
    }

    public final int getSelectedRouteColor() {
        return this.selectedRouteColor;
    }

    public final int getSelectedRouteColorDark() {
        return this.selectedRouteColorDark;
    }

    public final int getSelectedRouteColorTrafficHeavy() {
        return this.selectedRouteColorTrafficHeavy;
    }

    public final int getSelectedRouteColorTrafficHeavyDark() {
        return this.selectedRouteColorTrafficHeavyDark;
    }

    public final int getSelectedRouteColorTrafficMild() {
        return this.selectedRouteColorTrafficMild;
    }

    public final int getSelectedRouteColorTrafficMildDark() {
        return this.selectedRouteColorTrafficMildDark;
    }

    public final int getSelectedRouteColorTrafficVeryHeavy() {
        return this.selectedRouteColorTrafficVeryHeavy;
    }

    public final int getSelectedRouteColorTrafficVeryHeavyDark() {
        return this.selectedRouteColorTrafficVeryHeavyDark;
    }

    public final int getTraversedRouteColor() {
        return this.traversedRouteColor;
    }

    public final int getTraversedRouteColorDark() {
        return this.traversedRouteColorDark;
    }

    public final int getUnpavedRoadStrokeColor() {
        return this.unpavedRoadStrokeColor;
    }

    public final int getUnpavedRoadStrokeColorDark() {
        return this.unpavedRoadStrokeColorDark;
    }

    public int hashCode() {
        return Integer.hashCode(this.routeEndCircleBorder) + F$$ExternalSyntheticOutline0.m(this.routeEndCircleFill, F$$ExternalSyntheticOutline0.m(this.safetyRouteColorLowClearanceAlt, F$$ExternalSyntheticOutline0.m(this.unpavedRoadStrokeColorDark, F$$ExternalSyntheticOutline0.m(this.safetyRouteStrokeUnpavedRoadColorDark, F$$ExternalSyntheticOutline0.m(this.safetyRouteStrokeColorDark, F$$ExternalSyntheticOutline0.m(this.safetyRouteColorLowClearanceDark, F$$ExternalSyntheticOutline0.m(this.safetyRouteColorUnpavedRoadDark, F$$ExternalSyntheticOutline0.m(this.safetyRouteColorSchoolZoneDark, F$$ExternalSyntheticOutline0.m(this.multiStopRouteBorderColorDark, F$$ExternalSyntheticOutline0.m(this.multiStopRouteColorDark, F$$ExternalSyntheticOutline0.m(this.traversedRouteColorDark, F$$ExternalSyntheticOutline0.m(this.selectedRouteColorTrafficVeryHeavyDark, F$$ExternalSyntheticOutline0.m(this.selectedRouteColorTrafficHeavyDark, F$$ExternalSyntheticOutline0.m(this.selectedRouteColorTrafficMildDark, F$$ExternalSyntheticOutline0.m(this.selectedRouteBorderColorDark, F$$ExternalSyntheticOutline0.m(this.selectedRouteColorDark, F$$ExternalSyntheticOutline0.m(this.unpavedRoadStrokeColor, F$$ExternalSyntheticOutline0.m(this.safetyRouteStrokeUnpavedRoadColor, F$$ExternalSyntheticOutline0.m(this.safetyRouteStrokeColor, F$$ExternalSyntheticOutline0.m(this.safetyRouteColorLowClearance, F$$ExternalSyntheticOutline0.m(this.safetyRouteColorUnpavedRoad, F$$ExternalSyntheticOutline0.m(this.safetyRouteColorSchoolZone, F$$ExternalSyntheticOutline0.m(this.multiStopRouteBorderColor, F$$ExternalSyntheticOutline0.m(this.multiStopRouteColor, F$$ExternalSyntheticOutline0.m(this.traversedRouteColor, F$$ExternalSyntheticOutline0.m(this.selectedRouteColorTrafficVeryHeavy, F$$ExternalSyntheticOutline0.m(this.selectedRouteColorTrafficHeavy, F$$ExternalSyntheticOutline0.m(this.selectedRouteColorTrafficMild, F$$ExternalSyntheticOutline0.m(this.selectedRouteBorderColor, Integer.hashCode(this.selectedRouteColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        int i2 = this.selectedRouteColor;
        int i3 = this.selectedRouteBorderColor;
        int i4 = this.selectedRouteColorTrafficMild;
        int i5 = this.selectedRouteColorTrafficHeavy;
        int i6 = this.selectedRouteColorTrafficVeryHeavy;
        int i7 = this.traversedRouteColor;
        int i8 = this.multiStopRouteColor;
        int i9 = this.multiStopRouteBorderColor;
        int i10 = this.safetyRouteColorSchoolZone;
        int i11 = this.safetyRouteColorUnpavedRoad;
        int i12 = this.safetyRouteColorLowClearance;
        int i13 = this.safetyRouteStrokeColor;
        int i14 = this.safetyRouteStrokeUnpavedRoadColor;
        int i15 = this.unpavedRoadStrokeColor;
        int i16 = this.selectedRouteColorDark;
        int i17 = this.selectedRouteBorderColorDark;
        int i18 = this.selectedRouteColorTrafficMildDark;
        int i19 = this.selectedRouteColorTrafficHeavyDark;
        int i20 = this.selectedRouteColorTrafficVeryHeavyDark;
        int i21 = this.traversedRouteColorDark;
        int i22 = this.multiStopRouteColorDark;
        int i23 = this.multiStopRouteBorderColorDark;
        int i24 = this.safetyRouteColorSchoolZoneDark;
        int i25 = this.safetyRouteColorUnpavedRoadDark;
        int i26 = this.safetyRouteColorLowClearanceDark;
        int i27 = this.safetyRouteStrokeColorDark;
        int i28 = this.safetyRouteStrokeUnpavedRoadColorDark;
        int i29 = this.unpavedRoadStrokeColorDark;
        int i30 = this.safetyRouteColorLowClearanceAlt;
        int i31 = this.routeEndCircleFill;
        int i32 = this.routeEndCircleBorder;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("RouteLineColorTreatment(selectedRouteColor=", i2, ", selectedRouteBorderColor=", i3, ", selectedRouteColorTrafficMild=");
        MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", selectedRouteColorTrafficHeavy=", ", selectedRouteColorTrafficVeryHeavy=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i6, i7, ", traversedRouteColor=", ", multiStopRouteColor=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i8, i9, ", multiStopRouteBorderColor=", ", safetyRouteColorSchoolZone=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i10, i11, ", safetyRouteColorUnpavedRoad=", ", safetyRouteColorLowClearance=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i12, i13, ", safetyRouteStrokeColor=", ", safetyRouteStrokeUnpavedRoadColor=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i14, i15, ", unpavedRoadStrokeColor=", ", selectedRouteColorDark=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i16, i17, ", selectedRouteBorderColorDark=", ", selectedRouteColorTrafficMildDark=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i18, i19, ", selectedRouteColorTrafficHeavyDark=", ", selectedRouteColorTrafficVeryHeavyDark=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i20, i21, ", traversedRouteColorDark=", ", multiStopRouteColorDark=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i22, i23, ", multiStopRouteBorderColorDark=", ", safetyRouteColorSchoolZoneDark=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i24, i25, ", safetyRouteColorUnpavedRoadDark=", ", safetyRouteColorLowClearanceDark=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i26, i27, ", safetyRouteStrokeColorDark=", ", safetyRouteStrokeUnpavedRoadColorDark=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i28, i29, ", unpavedRoadStrokeColorDark=", ", safetyRouteColorLowClearanceAlt=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i30, i31, ", routeEndCircleFill=", ", routeEndCircleBorder=", sbM);
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i32, sbM);
    }
}
