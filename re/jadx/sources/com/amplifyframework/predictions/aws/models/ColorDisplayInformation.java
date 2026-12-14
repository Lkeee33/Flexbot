package com.amplifyframework.predictions.aws.models;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorDisplayInformation.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J,\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÀ\u0001¢\u0006\u0002\b\u0014J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amplifyframework/predictions/aws/models/ColorDisplayInformation;", "", "color", "Lcom/amplifyframework/predictions/aws/models/RgbColor;", "duration", "", "shouldScroll", "", "<init>", "(Lcom/amplifyframework/predictions/aws/models/RgbColor;FZ)V", "getColor", "()Lcom/amplifyframework/predictions/aws/models/RgbColor;", "getDuration", "()F", "getShouldScroll", "()Z", "component1", "component2", "component3", "copy", "copy$aws_predictions_release", "equals", "other", "hashCode", "", "toString", "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final /* data */ class ColorDisplayInformation {
    private final RgbColor color;
    private final float duration;
    private final boolean shouldScroll;

    public ColorDisplayInformation(RgbColor color, float f2, boolean z2) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.color = color;
        this.duration = f2;
        this.shouldScroll = z2;
    }

    public static /* synthetic */ ColorDisplayInformation copy$aws_predictions_release$default(ColorDisplayInformation colorDisplayInformation, RgbColor rgbColor, float f2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            rgbColor = colorDisplayInformation.color;
        }
        if ((i2 & 2) != 0) {
            f2 = colorDisplayInformation.duration;
        }
        if ((i2 & 4) != 0) {
            z2 = colorDisplayInformation.shouldScroll;
        }
        return colorDisplayInformation.copy$aws_predictions_release(rgbColor, f2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RgbColor getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShouldScroll() {
        return this.shouldScroll;
    }

    public final ColorDisplayInformation copy$aws_predictions_release(RgbColor color, float duration, boolean shouldScroll) {
        Intrinsics.checkNotNullParameter(color, "color");
        return new ColorDisplayInformation(color, duration, shouldScroll);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorDisplayInformation)) {
            return false;
        }
        ColorDisplayInformation colorDisplayInformation = (ColorDisplayInformation) other;
        return Intrinsics.areEqual(this.color, colorDisplayInformation.color) && Float.compare(this.duration, colorDisplayInformation.duration) == 0 && this.shouldScroll == colorDisplayInformation.shouldScroll;
    }

    public final RgbColor getColor() {
        return this.color;
    }

    public final float getDuration() {
        return this.duration;
    }

    public final boolean getShouldScroll() {
        return this.shouldScroll;
    }

    public int hashCode() {
        return Boolean.hashCode(this.shouldScroll) + MetricSchema$$ExternalSyntheticOutline1.m(this.duration, this.color.hashCode() * 31, 31);
    }

    public String toString() {
        RgbColor rgbColor = this.color;
        float f2 = this.duration;
        boolean z2 = this.shouldScroll;
        StringBuilder sb = new StringBuilder("ColorDisplayInformation(color=");
        sb.append(rgbColor);
        sb.append(", duration=");
        sb.append(f2);
        sb.append(", shouldScroll=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
