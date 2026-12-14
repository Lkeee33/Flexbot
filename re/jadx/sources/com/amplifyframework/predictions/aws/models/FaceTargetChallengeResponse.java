package com.amplifyframework.predictions.aws.models;

import android.graphics.RectF;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amplifyframework.annotations.InternalAmplifyApi;
import com.amplifyframework.predictions.models.ChallengeResponseEvent;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceTargetChallengeResponse.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/amplifyframework/predictions/aws/models/FaceTargetChallengeResponse;", "Lcom/amplifyframework/predictions/models/ChallengeResponseEvent;", "challengeId", "", "targetLocation", "Landroid/graphics/RectF;", "faceInTargetStartTimestamp", "Ljava/util/Date;", "faceInTargetEndTimestamp", "<init>", "(Ljava/lang/String;Landroid/graphics/RectF;Ljava/util/Date;Ljava/util/Date;)V", "getChallengeId", "()Ljava/lang/String;", "getTargetLocation", "()Landroid/graphics/RectF;", "getFaceInTargetStartTimestamp", "()Ljava/util/Date;", "getFaceInTargetEndTimestamp", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final /* data */ class FaceTargetChallengeResponse implements ChallengeResponseEvent {
    private final String challengeId;
    private final Date faceInTargetEndTimestamp;
    private final Date faceInTargetStartTimestamp;
    private final RectF targetLocation;

    public FaceTargetChallengeResponse(String challengeId, RectF targetLocation, Date faceInTargetStartTimestamp, Date faceInTargetEndTimestamp) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(targetLocation, "targetLocation");
        Intrinsics.checkNotNullParameter(faceInTargetStartTimestamp, "faceInTargetStartTimestamp");
        Intrinsics.checkNotNullParameter(faceInTargetEndTimestamp, "faceInTargetEndTimestamp");
        this.challengeId = challengeId;
        this.targetLocation = targetLocation;
        this.faceInTargetStartTimestamp = faceInTargetStartTimestamp;
        this.faceInTargetEndTimestamp = faceInTargetEndTimestamp;
    }

    public static /* synthetic */ FaceTargetChallengeResponse copy$default(FaceTargetChallengeResponse faceTargetChallengeResponse, String str, RectF rectF, Date date, Date date2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = faceTargetChallengeResponse.challengeId;
        }
        if ((i2 & 2) != 0) {
            rectF = faceTargetChallengeResponse.targetLocation;
        }
        if ((i2 & 4) != 0) {
            date = faceTargetChallengeResponse.faceInTargetStartTimestamp;
        }
        if ((i2 & 8) != 0) {
            date2 = faceTargetChallengeResponse.faceInTargetEndTimestamp;
        }
        return faceTargetChallengeResponse.copy(str, rectF, date, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChallengeId() {
        return this.challengeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RectF getTargetLocation() {
        return this.targetLocation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getFaceInTargetStartTimestamp() {
        return this.faceInTargetStartTimestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getFaceInTargetEndTimestamp() {
        return this.faceInTargetEndTimestamp;
    }

    public final FaceTargetChallengeResponse copy(String challengeId, RectF targetLocation, Date faceInTargetStartTimestamp, Date faceInTargetEndTimestamp) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(targetLocation, "targetLocation");
        Intrinsics.checkNotNullParameter(faceInTargetStartTimestamp, "faceInTargetStartTimestamp");
        Intrinsics.checkNotNullParameter(faceInTargetEndTimestamp, "faceInTargetEndTimestamp");
        return new FaceTargetChallengeResponse(challengeId, targetLocation, faceInTargetStartTimestamp, faceInTargetEndTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FaceTargetChallengeResponse)) {
            return false;
        }
        FaceTargetChallengeResponse faceTargetChallengeResponse = (FaceTargetChallengeResponse) other;
        return Intrinsics.areEqual(this.challengeId, faceTargetChallengeResponse.challengeId) && Intrinsics.areEqual(this.targetLocation, faceTargetChallengeResponse.targetLocation) && Intrinsics.areEqual(this.faceInTargetStartTimestamp, faceTargetChallengeResponse.faceInTargetStartTimestamp) && Intrinsics.areEqual(this.faceInTargetEndTimestamp, faceTargetChallengeResponse.faceInTargetEndTimestamp);
    }

    @Override // com.amplifyframework.predictions.models.ChallengeResponseEvent
    public String getChallengeId() {
        return this.challengeId;
    }

    public final Date getFaceInTargetEndTimestamp() {
        return this.faceInTargetEndTimestamp;
    }

    public final Date getFaceInTargetStartTimestamp() {
        return this.faceInTargetStartTimestamp;
    }

    public final RectF getTargetLocation() {
        return this.targetLocation;
    }

    public int hashCode() {
        return this.faceInTargetEndTimestamp.hashCode() + ((this.faceInTargetStartTimestamp.hashCode() + ((this.targetLocation.hashCode() + (this.challengeId.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "FaceTargetChallengeResponse(challengeId=" + this.challengeId + ", targetLocation=" + this.targetLocation + ", faceInTargetStartTimestamp=" + this.faceInTargetStartTimestamp + ", faceInTargetEndTimestamp=" + this.faceInTargetEndTimestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
