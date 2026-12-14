package com.amplifyframework.predictions.aws.models;

import android.graphics.RectF;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.amplifyframework.annotations.InternalAmplifyApi;
import com.amplifyframework.predictions.models.ChallengeResponseEvent;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitialFaceDetected.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amplifyframework/predictions/aws/models/InitialFaceDetected;", "Lcom/amplifyframework/predictions/models/ChallengeResponseEvent;", "challengeId", "", "faceLocation", "Landroid/graphics/RectF;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Landroid/graphics/RectF;Ljava/util/Date;)V", "getChallengeId", "()Ljava/lang/String;", "getFaceLocation", "()Landroid/graphics/RectF;", "getTimestamp", "()Ljava/util/Date;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "aws-predictions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final /* data */ class InitialFaceDetected implements ChallengeResponseEvent {
    private final String challengeId;
    private final RectF faceLocation;
    private final Date timestamp;

    public InitialFaceDetected(String challengeId, RectF faceLocation, Date timestamp) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(faceLocation, "faceLocation");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.challengeId = challengeId;
        this.faceLocation = faceLocation;
        this.timestamp = timestamp;
    }

    public static /* synthetic */ InitialFaceDetected copy$default(InitialFaceDetected initialFaceDetected, String str, RectF rectF, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = initialFaceDetected.challengeId;
        }
        if ((i2 & 2) != 0) {
            rectF = initialFaceDetected.faceLocation;
        }
        if ((i2 & 4) != 0) {
            date = initialFaceDetected.timestamp;
        }
        return initialFaceDetected.copy(str, rectF, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChallengeId() {
        return this.challengeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RectF getFaceLocation() {
        return this.faceLocation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final InitialFaceDetected copy(String challengeId, RectF faceLocation, Date timestamp) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(faceLocation, "faceLocation");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return new InitialFaceDetected(challengeId, faceLocation, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialFaceDetected)) {
            return false;
        }
        InitialFaceDetected initialFaceDetected = (InitialFaceDetected) other;
        return Intrinsics.areEqual(this.challengeId, initialFaceDetected.challengeId) && Intrinsics.areEqual(this.faceLocation, initialFaceDetected.faceLocation) && Intrinsics.areEqual(this.timestamp, initialFaceDetected.timestamp);
    }

    @Override // com.amplifyframework.predictions.models.ChallengeResponseEvent
    public String getChallengeId() {
        return this.challengeId;
    }

    public final RectF getFaceLocation() {
        return this.faceLocation;
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.timestamp.hashCode() + ((this.faceLocation.hashCode() + (this.challengeId.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "InitialFaceDetected(challengeId=" + this.challengeId + ", faceLocation=" + this.faceLocation + ", timestamp=" + this.timestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
