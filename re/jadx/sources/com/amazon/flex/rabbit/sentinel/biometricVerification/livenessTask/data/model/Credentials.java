package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionInfo.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/Credentials;", "", "accessKeyId", "", "secretAccessKey", "sessionToken", "awsRegion", "expiration", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getAccessKeyId", "()Ljava/lang/String;", "getSecretAccessKey", "getSessionToken", "getAwsRegion", "getExpiration", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Credentials {
    public static final int $stable = 0;
    private final String accessKeyId;
    private final String awsRegion;
    private final long expiration;
    private final String secretAccessKey;
    private final String sessionToken;

    public Credentials(String accessKeyId, String secretAccessKey, String sessionToken, String awsRegion, long j2) {
        Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
        Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(awsRegion, "awsRegion");
        this.accessKeyId = accessKeyId;
        this.secretAccessKey = secretAccessKey;
        this.sessionToken = sessionToken;
        this.awsRegion = awsRegion;
        this.expiration = j2;
    }

    public static /* synthetic */ Credentials copy$default(Credentials credentials, String str, String str2, String str3, String str4, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = credentials.accessKeyId;
        }
        if ((i2 & 2) != 0) {
            str2 = credentials.secretAccessKey;
        }
        if ((i2 & 4) != 0) {
            str3 = credentials.sessionToken;
        }
        if ((i2 & 8) != 0) {
            str4 = credentials.awsRegion;
        }
        if ((i2 & 16) != 0) {
            j2 = credentials.expiration;
        }
        long j3 = j2;
        return credentials.copy(str, str2, str3, str4, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessKeyId() {
        return this.accessKeyId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSecretAccessKey() {
        return this.secretAccessKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAwsRegion() {
        return this.awsRegion;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getExpiration() {
        return this.expiration;
    }

    public final Credentials copy(String accessKeyId, String secretAccessKey, String sessionToken, String awsRegion, long expiration) {
        Intrinsics.checkNotNullParameter(accessKeyId, "accessKeyId");
        Intrinsics.checkNotNullParameter(secretAccessKey, "secretAccessKey");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(awsRegion, "awsRegion");
        return new Credentials(accessKeyId, secretAccessKey, sessionToken, awsRegion, expiration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Credentials)) {
            return false;
        }
        Credentials credentials = (Credentials) other;
        return Intrinsics.areEqual(this.accessKeyId, credentials.accessKeyId) && Intrinsics.areEqual(this.secretAccessKey, credentials.secretAccessKey) && Intrinsics.areEqual(this.sessionToken, credentials.sessionToken) && Intrinsics.areEqual(this.awsRegion, credentials.awsRegion) && this.expiration == credentials.expiration;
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

    public final String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return Long.hashCode(this.expiration) + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.accessKeyId.hashCode() * 31, 31, this.secretAccessKey), 31, this.sessionToken), 31, this.awsRegion);
    }

    public String toString() {
        String str = this.accessKeyId;
        String str2 = this.secretAccessKey;
        String str3 = this.sessionToken;
        String str4 = this.awsRegion;
        long j2 = this.expiration;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Credentials(accessKeyId=", str, ", secretAccessKey=", str2, ", sessionToken=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", awsRegion=", str4, ", expiration=");
        return PendingValue$$ExternalSyntheticOutline0.m(j2, CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
