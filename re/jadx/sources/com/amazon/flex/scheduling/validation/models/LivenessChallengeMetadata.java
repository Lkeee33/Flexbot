package com.amazon.flex.scheduling.validation.models;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.parser.CLElement$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengeMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006+"}, d2 = {"Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;", "Lcom/amazon/flex/scheduling/validation/models/ChallengeMetadata;", "accessKeyId", "", "awsRegion", "expiration", "", "secretAccessKey", "sessionId", "sessionToken", "validationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessKeyId", "()Ljava/lang/String;", "getAwsRegion", "getExpiration", "()J", "getSecretAccessKey", "getSessionId", "getSessionToken", "getValidationId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LivenessChallengeMetadata extends ChallengeMetadata {
    public static final Parcelable.Creator<LivenessChallengeMetadata> CREATOR = new Creator();
    private final String accessKeyId;
    private final String awsRegion;
    private final long expiration;
    private final String secretAccessKey;
    private final String sessionId;
    private final String sessionToken;
    private final String validationId;

    /* JADX INFO: compiled from: ChallengeMetadata.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LivenessChallengeMetadata> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LivenessChallengeMetadata createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LivenessChallengeMetadata(parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LivenessChallengeMetadata[] newArray(int i2) {
            return new LivenessChallengeMetadata[i2];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivenessChallengeMetadata(String accessKeyId, String awsRegion, long j2, String secretAccessKey, String sessionId, String sessionToken, String validationId) {
        super(null);
        Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
        Intrinsics.checkNotNullParameter(awsRegion, "awsRegion");
        Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(validationId, "validationId");
        this.accessKeyId = accessKeyId;
        this.awsRegion = awsRegion;
        this.expiration = j2;
        this.secretAccessKey = secretAccessKey;
        this.sessionId = sessionId;
        this.sessionToken = sessionToken;
        this.validationId = validationId;
    }

    public static /* synthetic */ LivenessChallengeMetadata copy$default(LivenessChallengeMetadata livenessChallengeMetadata, String str, String str2, long j2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = livenessChallengeMetadata.accessKeyId;
        }
        if ((i2 & 2) != 0) {
            str2 = livenessChallengeMetadata.awsRegion;
        }
        if ((i2 & 4) != 0) {
            j2 = livenessChallengeMetadata.expiration;
        }
        if ((i2 & 8) != 0) {
            str3 = livenessChallengeMetadata.secretAccessKey;
        }
        if ((i2 & 16) != 0) {
            str4 = livenessChallengeMetadata.sessionId;
        }
        if ((i2 & 32) != 0) {
            str5 = livenessChallengeMetadata.sessionToken;
        }
        if ((i2 & 64) != 0) {
            str6 = livenessChallengeMetadata.validationId;
        }
        long j3 = j2;
        return livenessChallengeMetadata.copy(str, str2, j3, str3, str4, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAwsRegion() {
        return this.awsRegion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExpiration() {
        return this.expiration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getValidationId() {
        return this.validationId;
    }

    public final LivenessChallengeMetadata copy(String accessKeyId, String awsRegion, long expiration, String secretAccessKey, String sessionId, String sessionToken, String validationId) {
        Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
        Intrinsics.checkNotNullParameter(awsRegion, "awsRegion");
        Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(validationId, "validationId");
        return new LivenessChallengeMetadata(accessKeyId, awsRegion, expiration, secretAccessKey, sessionId, sessionToken, validationId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LivenessChallengeMetadata)) {
            return false;
        }
        LivenessChallengeMetadata livenessChallengeMetadata = (LivenessChallengeMetadata) other;
        return Intrinsics.areEqual(this.accessKeyId, livenessChallengeMetadata.accessKeyId) && Intrinsics.areEqual(this.awsRegion, livenessChallengeMetadata.awsRegion) && this.expiration == livenessChallengeMetadata.expiration && Intrinsics.areEqual(this.secretAccessKey, livenessChallengeMetadata.secretAccessKey) && Intrinsics.areEqual(this.sessionId, livenessChallengeMetadata.sessionId) && Intrinsics.areEqual(this.sessionToken, livenessChallengeMetadata.sessionToken) && Intrinsics.areEqual(this.validationId, livenessChallengeMetadata.validationId);
    }

    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    public final String getAwsRegion() {
        return this.awsRegion;
    }

    public final long getExpiration() {
        return this.expiration;
    }

    public final String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final String getValidationId() {
        return this.validationId;
    }

    public int hashCode() {
        return this.validationId.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(this.accessKeyId.hashCode() * 31, 31, this.awsRegion), 31, this.expiration), 31, this.secretAccessKey), 31, this.sessionId), 31, this.sessionToken);
    }

    public String toString() {
        String str = this.accessKeyId;
        String str2 = this.awsRegion;
        long j2 = this.expiration;
        String str3 = this.secretAccessKey;
        String str4 = this.sessionId;
        String str5 = this.sessionToken;
        String str6 = this.validationId;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("LivenessChallengeMetadata(accessKeyId=", str, ", awsRegion=", str2, ", expiration=");
        CLElement$$ExternalSyntheticOutline0.m(j2, ", secretAccessKey=", str3, sbM);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", sessionId=", str4, ", sessionToken=", str5);
        return MetricSchema$$ExternalSyntheticOutline1.m(sbM, ", validationId=", str6, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.accessKeyId);
        dest.writeString(this.awsRegion);
        dest.writeLong(this.expiration);
        dest.writeString(this.secretAccessKey);
        dest.writeString(this.sessionId);
        dest.writeString(this.sessionToken);
        dest.writeString(this.validationId);
    }
}
