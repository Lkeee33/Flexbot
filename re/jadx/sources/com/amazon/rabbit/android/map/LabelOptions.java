package com.amazon.rabbit.android.map;

import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapModels.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/map/LabelOptions;", "", "xOffset", "", "yOffset", "labelFontSize", "label", "", "<init>", "(FFFLjava/lang/String;)V", "getXOffset", "()F", "getYOffset", "getLabelFontSize", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LabelOptions {
    private String label;
    private final float labelFontSize;
    private final float xOffset;
    private final float yOffset;

    public LabelOptions(float f2, float f3, float f4, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.xOffset = f2;
        this.yOffset = f3;
        this.labelFontSize = f4;
        this.label = label;
    }

    public static /* synthetic */ LabelOptions copy$default(LabelOptions labelOptions, float f2, float f3, float f4, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = labelOptions.xOffset;
        }
        if ((i2 & 2) != 0) {
            f3 = labelOptions.yOffset;
        }
        if ((i2 & 4) != 0) {
            f4 = labelOptions.labelFontSize;
        }
        if ((i2 & 8) != 0) {
            str = labelOptions.label;
        }
        return labelOptions.copy(f2, f3, f4, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getXOffset() {
        return this.xOffset;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getYOffset() {
        return this.yOffset;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getLabelFontSize() {
        return this.labelFontSize;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final LabelOptions copy(float xOffset, float yOffset, float labelFontSize, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new LabelOptions(xOffset, yOffset, labelFontSize, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LabelOptions)) {
            return false;
        }
        LabelOptions labelOptions = (LabelOptions) other;
        return Float.compare(this.xOffset, labelOptions.xOffset) == 0 && Float.compare(this.yOffset, labelOptions.yOffset) == 0 && Float.compare(this.labelFontSize, labelOptions.labelFontSize) == 0 && Intrinsics.areEqual(this.label, labelOptions.label);
    }

    public final String getLabel() {
        return this.label;
    }

    public final float getLabelFontSize() {
        return this.labelFontSize;
    }

    public final float getXOffset() {
        return this.xOffset;
    }

    public final float getYOffset() {
        return this.yOffset;
    }

    public int hashCode() {
        return this.label.hashCode() + MetricSchema$$ExternalSyntheticOutline1.m(this.labelFontSize, MetricSchema$$ExternalSyntheticOutline1.m(this.yOffset, Float.hashCode(this.xOffset) * 31, 31), 31);
    }

    public final void setLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.label = str;
    }

    public String toString() {
        float f2 = this.xOffset;
        float f3 = this.yOffset;
        float f4 = this.labelFontSize;
        String str = this.label;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("LabelOptions(xOffset=", f2, ", yOffset=", f3, ", labelFontSize=");
        sbM.append(f4);
        sbM.append(", label=");
        sbM.append(str);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
