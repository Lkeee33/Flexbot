package com.amplifyframework.predictions.aws.models;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import com.amplifyframework.predictions.models.FaceLivenessSessionChallenge;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorChallenge.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÀ\u0001¢\u0006\u0002\b\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amplifyframework/predictions/aws/models/ColorChallenge;", "Lcom/amplifyframework/predictions/models/FaceLivenessSessionChallenge;", "challengeId", "", "challengeType", "Lcom/amplifyframework/predictions/aws/models/ColorChallengeType;", "challengeColors", "", "Lcom/amplifyframework/predictions/aws/models/ColorDisplayInformation;", "<init>", "(Ljava/lang/String;Lcom/amplifyframework/predictions/aws/models/ColorChallengeType;Ljava/util/List;)V", "getChallengeId", "()Ljava/lang/String;", "getChallengeType", "()Lcom/amplifyframework/predictions/aws/models/ColorChallengeType;", "getChallengeColors", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "copy$aws_predictions_release", "equals", "", "other", "", "hashCode", "", "toString", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final /* data */ class ColorChallenge implements FaceLivenessSessionChallenge {
    private final List<ColorDisplayInformation> challengeColors;
    private final String challengeId;
    private final ColorChallengeType challengeType;

    public ColorChallenge(String challengeId, ColorChallengeType challengeType, List<ColorDisplayInformation> challengeColors) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(challengeType, "challengeType");
        Intrinsics.checkNotNullParameter(challengeColors, "challengeColors");
        this.challengeId = challengeId;
        this.challengeType = challengeType;
        this.challengeColors = challengeColors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ColorChallenge copy$aws_predictions_release$default(ColorChallenge colorChallenge, String str, ColorChallengeType colorChallengeType, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = colorChallenge.challengeId;
        }
        if ((i2 & 2) != 0) {
            colorChallengeType = colorChallenge.challengeType;
        }
        if ((i2 & 4) != 0) {
            list = colorChallenge.challengeColors;
        }
        return colorChallenge.copy$aws_predictions_release(str, colorChallengeType, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChallengeId() {
        return this.challengeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ColorChallengeType getChallengeType() {
        return this.challengeType;
    }

    public final List<ColorDisplayInformation> component3() {
        return this.challengeColors;
    }

    public final ColorChallenge copy$aws_predictions_release(String challengeId, ColorChallengeType challengeType, List<ColorDisplayInformation> challengeColors) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(challengeType, "challengeType");
        Intrinsics.checkNotNullParameter(challengeColors, "challengeColors");
        return new ColorChallenge(challengeId, challengeType, challengeColors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColorChallenge)) {
            return false;
        }
        ColorChallenge colorChallenge = (ColorChallenge) other;
        return Intrinsics.areEqual(this.challengeId, colorChallenge.challengeId) && this.challengeType == colorChallenge.challengeType && Intrinsics.areEqual(this.challengeColors, colorChallenge.challengeColors);
    }

    public final List<ColorDisplayInformation> getChallengeColors() {
        return this.challengeColors;
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final ColorChallengeType getChallengeType() {
        return this.challengeType;
    }

    public int hashCode() {
        return this.challengeColors.hashCode() + ((this.challengeType.hashCode() + (this.challengeId.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.challengeId;
        ColorChallengeType colorChallengeType = this.challengeType;
        List<ColorDisplayInformation> list = this.challengeColors;
        StringBuilder sb = new StringBuilder("ColorChallenge(challengeId=");
        sb.append(str);
        sb.append(", challengeType=");
        sb.append(colorChallengeType);
        sb.append(", challengeColors=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
