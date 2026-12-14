package com.amplifyframework.predictions.models;

import com.amplifyframework.annotations.InternalAmplifyApi;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceLivenessSessionInformation.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB?\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\b\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/amplifyframework/predictions/models/FaceLivenessSessionInformation;", "", "videoWidth", "", "videoHeight", "challenge", "", "region", "<init>", "(FFLjava/lang/String;Ljava/lang/String;)V", "challengeVersions", "", "Lcom/amplifyframework/predictions/models/Challenge;", "preCheckViewEnabled", "", "attemptCount", "", "(FFLjava/lang/String;Ljava/util/List;ZI)V", "getVideoWidth", "()F", "getVideoHeight", "getChallengeVersions", "()Ljava/util/List;", "getRegion", "()Ljava/lang/String;", "getPreCheckViewEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAttemptCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final class FaceLivenessSessionInformation {
    private final Integer attemptCount;
    private final List<Challenge> challengeVersions;
    private final Boolean preCheckViewEnabled;
    private final String region;
    private final float videoHeight;
    private final float videoWidth;

    @Deprecated
    public FaceLivenessSessionInformation(float f2, float f3, String challenge, String region) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(region, "region");
        this.videoWidth = f2;
        this.videoHeight = f3;
        this.challengeVersions = CollectionsKt__CollectionsJVMKt.listOf(new Challenge.FaceMovementAndLightChallenge("1.0.0"));
        this.region = region;
        this.preCheckViewEnabled = null;
        this.attemptCount = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FaceLivenessSessionInformation(float f2, float f3, String region, List<? extends Challenge> challengeVersions, boolean z2, int i2) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(challengeVersions, "challengeVersions");
        this.videoWidth = f2;
        this.videoHeight = f3;
        this.region = region;
        this.challengeVersions = challengeVersions;
        this.preCheckViewEnabled = Boolean.valueOf(z2);
        this.attemptCount = Integer.valueOf(i2);
    }

    public final Integer getAttemptCount() {
        return this.attemptCount;
    }

    public final List<Challenge> getChallengeVersions() {
        return this.challengeVersions;
    }

    public final Boolean getPreCheckViewEnabled() {
        return this.preCheckViewEnabled;
    }

    public final String getRegion() {
        return this.region;
    }

    public final float getVideoHeight() {
        return this.videoHeight;
    }

    public final float getVideoWidth() {
        return this.videoWidth;
    }
}
