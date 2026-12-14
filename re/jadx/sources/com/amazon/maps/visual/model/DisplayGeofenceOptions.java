package com.amazon.maps.visual.model;

import a.F$$ExternalSyntheticOutline0;
import androidx.annotation.ColorInt;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DisplayGeofenceOptions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006)"}, d2 = {"Lcom/amazon/maps/visual/model/DisplayGeofenceOptions;", "", "insideStrokeColor", "", "insideFillColor", "insideStrokeWidth", "", "outsideStrokeColor", "outsideFillColor", "outsideStrokeWidth", "<init>", "(IIFIIF)V", "getInsideStrokeColor", "()I", "setInsideStrokeColor", "(I)V", "getInsideFillColor", "setInsideFillColor", "getInsideStrokeWidth", "()F", "setInsideStrokeWidth", "(F)V", "getOutsideStrokeColor", "setOutsideStrokeColor", "getOutsideFillColor", "setOutsideFillColor", "getOutsideStrokeWidth", "setOutsideStrokeWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayGeofenceOptions {
    private int insideFillColor;
    private int insideStrokeColor;
    private float insideStrokeWidth;
    private int outsideFillColor;
    private int outsideStrokeColor;
    private float outsideStrokeWidth;

    public DisplayGeofenceOptions() {
        this(0, 0, 0.0f, 0, 0, 0.0f, 63, null);
    }

    public DisplayGeofenceOptions(@ColorInt int i2, @ColorInt int i3, float f2, @ColorInt int i4, @ColorInt int i5, float f3) {
        this.insideStrokeColor = i2;
        this.insideFillColor = i3;
        this.insideStrokeWidth = f2;
        this.outsideStrokeColor = i4;
        this.outsideFillColor = i5;
        this.outsideStrokeWidth = f3;
    }

    public /* synthetic */ DisplayGeofenceOptions(int i2, int i3, float f2, int i4, int i5, float f3, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0 : i2, (i6 & 2) != 0 ? 0 : i3, (i6 & 4) != 0 ? 10.0f : f2, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 0 : i5, (i6 & 32) != 0 ? 10.0f : f3);
    }

    public static /* synthetic */ DisplayGeofenceOptions copy$default(DisplayGeofenceOptions displayGeofenceOptions, int i2, int i3, float f2, int i4, int i5, float f3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i2 = displayGeofenceOptions.insideStrokeColor;
        }
        if ((i6 & 2) != 0) {
            i3 = displayGeofenceOptions.insideFillColor;
        }
        if ((i6 & 4) != 0) {
            f2 = displayGeofenceOptions.insideStrokeWidth;
        }
        if ((i6 & 8) != 0) {
            i4 = displayGeofenceOptions.outsideStrokeColor;
        }
        if ((i6 & 16) != 0) {
            i5 = displayGeofenceOptions.outsideFillColor;
        }
        if ((i6 & 32) != 0) {
            f3 = displayGeofenceOptions.outsideStrokeWidth;
        }
        int i7 = i5;
        float f4 = f3;
        return displayGeofenceOptions.copy(i2, i3, f2, i4, i7, f4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getInsideStrokeColor() {
        return this.insideStrokeColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getInsideFillColor() {
        return this.insideFillColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getInsideStrokeWidth() {
        return this.insideStrokeWidth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getOutsideStrokeColor() {
        return this.outsideStrokeColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getOutsideFillColor() {
        return this.outsideFillColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getOutsideStrokeWidth() {
        return this.outsideStrokeWidth;
    }

    public final DisplayGeofenceOptions copy(@ColorInt int insideStrokeColor, @ColorInt int insideFillColor, float insideStrokeWidth, @ColorInt int outsideStrokeColor, @ColorInt int outsideFillColor, float outsideStrokeWidth) {
        return new DisplayGeofenceOptions(insideStrokeColor, insideFillColor, insideStrokeWidth, outsideStrokeColor, outsideFillColor, outsideStrokeWidth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayGeofenceOptions)) {
            return false;
        }
        DisplayGeofenceOptions displayGeofenceOptions = (DisplayGeofenceOptions) other;
        return this.insideStrokeColor == displayGeofenceOptions.insideStrokeColor && this.insideFillColor == displayGeofenceOptions.insideFillColor && Float.compare(this.insideStrokeWidth, displayGeofenceOptions.insideStrokeWidth) == 0 && this.outsideStrokeColor == displayGeofenceOptions.outsideStrokeColor && this.outsideFillColor == displayGeofenceOptions.outsideFillColor && Float.compare(this.outsideStrokeWidth, displayGeofenceOptions.outsideStrokeWidth) == 0;
    }

    public final int getInsideFillColor() {
        return this.insideFillColor;
    }

    public final int getInsideStrokeColor() {
        return this.insideStrokeColor;
    }

    public final float getInsideStrokeWidth() {
        return this.insideStrokeWidth;
    }

    public final int getOutsideFillColor() {
        return this.outsideFillColor;
    }

    public final int getOutsideStrokeColor() {
        return this.outsideStrokeColor;
    }

    public final float getOutsideStrokeWidth() {
        return this.outsideStrokeWidth;
    }

    public int hashCode() {
        return Float.hashCode(this.outsideStrokeWidth) + F$$ExternalSyntheticOutline0.m(this.outsideFillColor, F$$ExternalSyntheticOutline0.m(this.outsideStrokeColor, MetricSchema$$ExternalSyntheticOutline1.m(this.insideStrokeWidth, F$$ExternalSyntheticOutline0.m(this.insideFillColor, Integer.hashCode(this.insideStrokeColor) * 31, 31), 31), 31), 31);
    }

    public final void setInsideFillColor(int i2) {
        this.insideFillColor = i2;
    }

    public final void setInsideStrokeColor(int i2) {
        this.insideStrokeColor = i2;
    }

    public final void setInsideStrokeWidth(float f2) {
        this.insideStrokeWidth = f2;
    }

    public final void setOutsideFillColor(int i2) {
        this.outsideFillColor = i2;
    }

    public final void setOutsideStrokeColor(int i2) {
        this.outsideStrokeColor = i2;
    }

    public final void setOutsideStrokeWidth(float f2) {
        this.outsideStrokeWidth = f2;
    }

    public String toString() {
        int i2 = this.insideStrokeColor;
        int i3 = this.insideFillColor;
        float f2 = this.insideStrokeWidth;
        int i4 = this.outsideStrokeColor;
        int i5 = this.outsideFillColor;
        float f3 = this.outsideStrokeWidth;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("DisplayGeofenceOptions(insideStrokeColor=", i2, ", insideFillColor=", i3, ", insideStrokeWidth=");
        sbM.append(f2);
        sbM.append(", outsideStrokeColor=");
        sbM.append(i4);
        sbM.append(", outsideFillColor=");
        sbM.append(i5);
        sbM.append(", outsideStrokeWidth=");
        sbM.append(f3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
