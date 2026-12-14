package com.amplifyframework.predictions.aws.models;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import com.amplifyframework.predictions.models.ChallengeResponseEvent;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorChallengeResponse.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\nHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amplifyframework/predictions/aws/models/ColorChallengeResponse;", "Lcom/amplifyframework/predictions/models/ChallengeResponseEvent;", "challengeId", "", "currentColor", "Lcom/amplifyframework/predictions/aws/models/RgbColor;", "previousColor", "currentColorStartTime", "Ljava/util/Date;", "colorSequenceIndex", "", "<init>", "(Ljava/lang/String;Lcom/amplifyframework/predictions/aws/models/RgbColor;Lcom/amplifyframework/predictions/aws/models/RgbColor;Ljava/util/Date;I)V", "getChallengeId", "()Ljava/lang/String;", "getCurrentColor", "()Lcom/amplifyframework/predictions/aws/models/RgbColor;", "getPreviousColor", "getCurrentColorStartTime", "()Ljava/util/Date;", "getColorSequenceIndex", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final /* data */ class ColorChallengeResponse implements ChallengeResponseEvent {
    private final String challengeId;
    private final int colorSequenceIndex;
    private final RgbColor currentColor;
    private final Date currentColorStartTime;
    private final RgbColor previousColor;

    public ColorChallengeResponse(String challengeId, RgbColor currentColor, RgbColor rgbColor, Date currentColorStartTime, int i2) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(currentColor, "currentColor");
        Intrinsics.checkNotNullParameter(currentColorStartTime, "currentColorStartTime");
        this.challengeId = challengeId;
        this.currentColor = currentColor;
        this.previousColor = rgbColor;
        this.currentColorStartTime = currentColorStartTime;
        this.colorSequenceIndex = i2;
    }

    public static /* synthetic */ ColorChallengeResponse copy$default(ColorChallengeResponse colorChallengeResponse, String str, RgbColor rgbColor, RgbColor rgbColor2, Date date, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = colorChallengeResponse.challengeId;
        }
        if ((i3 & 2) != 0) {
            rgbColor = colorChallengeResponse.currentColor;
        }
        if ((i3 & 4) != 0) {
            rgbColor2 = colorChallengeResponse.previousColor;
        }
        if ((i3 & 8) != 0) {
            date = colorChallengeResponse.currentColorStartTime;
        }
        if ((i3 & 16) != 0) {
            i2 = colorChallengeResponse.colorSequenceIndex;
        }
        int i4 = i2;
        RgbColor rgbColor3 = rgbColor2;
        return colorChallengeResponse.copy(str, rgbColor, rgbColor3, date, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChallengeId() {
        return this.challengeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RgbColor getCurrentColor() {
        return this.currentColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RgbColor getPreviousColor() {
        return this.previousColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getCurrentColorStartTime() {
        return this.currentColorStartTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getColorSequenceIndex() {
        return this.colorSequenceIndex;
    }

    public final ColorChallengeResponse copy(String challengeId, RgbColor currentColor, RgbColor previousColor, Date currentColorStartTime, int colorSequenceIndex) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(currentColor, "currentColor");
        Intrinsics.checkNotNullParameter(currentColorStartTime, "currentColorStartTime");
        return new ColorChallengeResponse(challengeId, currentColor, previousColor, currentColorStartTime, colorSequenceIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorChallengeResponse)) {
            return false;
        }
        ColorChallengeResponse colorChallengeResponse = (ColorChallengeResponse) other;
        return Intrinsics.areEqual(this.challengeId, colorChallengeResponse.challengeId) && Intrinsics.areEqual(this.currentColor, colorChallengeResponse.currentColor) && Intrinsics.areEqual(this.previousColor, colorChallengeResponse.previousColor) && Intrinsics.areEqual(this.currentColorStartTime, colorChallengeResponse.currentColorStartTime) && this.colorSequenceIndex == colorChallengeResponse.colorSequenceIndex;
    }

    @Override // com.amplifyframework.predictions.models.ChallengeResponseEvent
    public String getChallengeId() {
        return this.challengeId;
    }

    public final int getColorSequenceIndex() {
        return this.colorSequenceIndex;
    }

    public final RgbColor getCurrentColor() {
        return this.currentColor;
    }

    public final Date getCurrentColorStartTime() {
        return this.currentColorStartTime;
    }

    public final RgbColor getPreviousColor() {
        return this.previousColor;
    }

    public int hashCode() {
        int iHashCode = (this.currentColor.hashCode() + (this.challengeId.hashCode() * 31)) * 31;
        RgbColor rgbColor = this.previousColor;
        return Integer.hashCode(this.colorSequenceIndex) + ((this.currentColorStartTime.hashCode() + ((iHashCode + (rgbColor == null ? 0 : rgbColor.hashCode())) * 31)) * 31);
    }

    public String toString() {
        String str = this.challengeId;
        RgbColor rgbColor = this.currentColor;
        RgbColor rgbColor2 = this.previousColor;
        Date date = this.currentColorStartTime;
        int i2 = this.colorSequenceIndex;
        StringBuilder sb = new StringBuilder("ColorChallengeResponse(challengeId=");
        sb.append(str);
        sb.append(", currentColor=");
        sb.append(rgbColor);
        sb.append(", previousColor=");
        sb.append(rgbColor2);
        sb.append(", currentColorStartTime=");
        sb.append(date);
        sb.append(", colorSequenceIndex=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, i2, sb);
    }
}
