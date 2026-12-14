package com.facebook.fresco.ui.common;

import a.G$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DimensionsInfo.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/facebook/fresco/ui/common/DimensionsInfo;", "", "viewportWidth", "", "viewportHeight", "encodedImageWidth", "encodedImageHeight", "decodedImageWidth", "decodedImageHeight", "scaleType", "", "<init>", "(IIIIIILjava/lang/String;)V", "getViewportWidth", "()I", "getViewportHeight", "getEncodedImageWidth", "getEncodedImageHeight", "getDecodedImageWidth", "getDecodedImageHeight", "getScaleType", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "toString", "ui-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DimensionsInfo {
    private final int decodedImageHeight;
    private final int decodedImageWidth;
    private final int encodedImageHeight;
    private final int encodedImageWidth;
    private final String scaleType;
    private final int viewportHeight;
    private final int viewportWidth;

    public DimensionsInfo(int i2, int i3, int i4, int i5, int i6, int i7, String scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        this.viewportWidth = i2;
        this.viewportHeight = i3;
        this.encodedImageWidth = i4;
        this.encodedImageHeight = i5;
        this.decodedImageWidth = i6;
        this.decodedImageHeight = i7;
        this.scaleType = scaleType;
    }

    public static /* synthetic */ DimensionsInfo copy$default(DimensionsInfo dimensionsInfo, int i2, int i3, int i4, int i5, int i6, int i7, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = dimensionsInfo.viewportWidth;
        }
        if ((i8 & 2) != 0) {
            i3 = dimensionsInfo.viewportHeight;
        }
        if ((i8 & 4) != 0) {
            i4 = dimensionsInfo.encodedImageWidth;
        }
        if ((i8 & 8) != 0) {
            i5 = dimensionsInfo.encodedImageHeight;
        }
        if ((i8 & 16) != 0) {
            i6 = dimensionsInfo.decodedImageWidth;
        }
        if ((i8 & 32) != 0) {
            i7 = dimensionsInfo.decodedImageHeight;
        }
        if ((i8 & 64) != 0) {
            str = dimensionsInfo.scaleType;
        }
        int i9 = i7;
        String str2 = str;
        int i10 = i6;
        int i11 = i4;
        return dimensionsInfo.copy(i2, i3, i11, i5, i10, i9, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getViewportWidth() {
        return this.viewportWidth;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getViewportHeight() {
        return this.viewportHeight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEncodedImageWidth() {
        return this.encodedImageWidth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEncodedImageHeight() {
        return this.encodedImageHeight;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDecodedImageWidth() {
        return this.decodedImageWidth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDecodedImageHeight() {
        return this.decodedImageHeight;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getScaleType() {
        return this.scaleType;
    }

    public final DimensionsInfo copy(int viewportWidth, int viewportHeight, int encodedImageWidth, int encodedImageHeight, int decodedImageWidth, int decodedImageHeight, String scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        return new DimensionsInfo(viewportWidth, viewportHeight, encodedImageWidth, encodedImageHeight, decodedImageWidth, decodedImageHeight, scaleType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(DimensionsInfo.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.facebook.fresco.ui.common.DimensionsInfo");
        DimensionsInfo dimensionsInfo = (DimensionsInfo) other;
        return this.viewportWidth == dimensionsInfo.viewportWidth && this.viewportHeight == dimensionsInfo.viewportHeight && this.encodedImageWidth == dimensionsInfo.encodedImageWidth && this.encodedImageHeight == dimensionsInfo.encodedImageHeight && this.decodedImageWidth == dimensionsInfo.decodedImageWidth && this.decodedImageHeight == dimensionsInfo.decodedImageHeight && Intrinsics.areEqual(this.scaleType, dimensionsInfo.scaleType);
    }

    public final int getDecodedImageHeight() {
        return this.decodedImageHeight;
    }

    public final int getDecodedImageWidth() {
        return this.decodedImageWidth;
    }

    public final int getEncodedImageHeight() {
        return this.encodedImageHeight;
    }

    public final int getEncodedImageWidth() {
        return this.encodedImageWidth;
    }

    public final String getScaleType() {
        return this.scaleType;
    }

    public final int getViewportHeight() {
        return this.viewportHeight;
    }

    public final int getViewportWidth() {
        return this.viewportWidth;
    }

    public int hashCode() {
        return this.scaleType.hashCode() + (((((((((((this.viewportWidth * 31) + this.viewportHeight) * 31) + this.encodedImageWidth) * 31) + this.encodedImageHeight) * 31) + this.decodedImageWidth) * 31) + this.decodedImageHeight) * 31);
    }

    public String toString() {
        int i2 = this.viewportWidth;
        int i3 = this.viewportHeight;
        int i4 = this.encodedImageWidth;
        int i5 = this.encodedImageHeight;
        int i6 = this.decodedImageWidth;
        int i7 = this.decodedImageHeight;
        String str = this.scaleType;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("DimensionsInfo(viewportWidth=", i2, ", viewportHeight=", i3, ", encodedImageWidth=");
        MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", encodedImageHeight=", ", decodedImageWidth=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i6, i7, ", decodedImageHeight=", ", scaleType=", sbM);
        return G$$ExternalSyntheticOutline0.m(sbM, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
