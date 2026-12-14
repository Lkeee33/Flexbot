package com.amplifyframework.predictions.aws.models;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import kotlin.Metadata;

/* JADX INFO: compiled from: RgbColor.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amplifyframework/predictions/aws/models/RgbColor;", "", "red", "", "green", "blue", "<init>", "(III)V", "getRed", "()I", "getGreen", "getBlue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final /* data */ class RgbColor {
    private final int blue;
    private final int green;
    private final int red;

    public RgbColor(int i2, int i3, int i4) {
        this.red = i2;
        this.green = i3;
        this.blue = i4;
    }

    public static /* synthetic */ RgbColor copy$default(RgbColor rgbColor, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = rgbColor.red;
        }
        if ((i5 & 2) != 0) {
            i3 = rgbColor.green;
        }
        if ((i5 & 4) != 0) {
            i4 = rgbColor.blue;
        }
        return rgbColor.copy(i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRed() {
        return this.red;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGreen() {
        return this.green;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBlue() {
        return this.blue;
    }

    public final RgbColor copy(int red, int green, int blue) {
        return new RgbColor(red, green, blue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RgbColor)) {
            return false;
        }
        RgbColor rgbColor = (RgbColor) other;
        return this.red == rgbColor.red && this.green == rgbColor.green && this.blue == rgbColor.blue;
    }

    public final int getBlue() {
        return this.blue;
    }

    public final int getGreen() {
        return this.green;
    }

    public final int getRed() {
        return this.red;
    }

    public int hashCode() {
        return Integer.hashCode(this.blue) + F$$ExternalSyntheticOutline0.m(this.green, Integer.hashCode(this.red) * 31, 31);
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.blue, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("RgbColor(red=", this.red, ", green=", this.green, ", blue="));
    }
}
