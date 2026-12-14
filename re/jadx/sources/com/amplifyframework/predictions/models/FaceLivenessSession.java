package com.amplifyframework.predictions.models;

import com.amplifyframework.annotations.InternalAmplifyApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaceLivenessSession.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\n\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000bJ\u000e\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u000eJ\u0019\u0010\u001d\u001a\u00020\f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amplifyframework/predictions/models/FaceLivenessSession;", "", "challengeId", "", "challengeType", "Lcom/amplifyframework/predictions/models/FaceLivenessChallengeType;", "challenges", "", "Lcom/amplifyframework/predictions/models/FaceLivenessSessionChallenge;", "onVideoEvent", "Lkotlin/Function1;", "Lcom/amplifyframework/predictions/models/VideoEvent;", "", "onChallengeResponseEvent", "Lcom/amplifyframework/predictions/models/ChallengeResponseEvent;", "stopLivenessSession", "", "<init>", "(Ljava/lang/String;Lcom/amplifyframework/predictions/models/FaceLivenessChallengeType;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getChallengeId", "()Ljava/lang/String;", "getChallengeType", "()Lcom/amplifyframework/predictions/models/FaceLivenessChallengeType;", "getChallenges", "()Ljava/util/List;", "sendVideoEvent", "videoEvent", "sendChallengeResponseEvent", "challengeResponseEvent", "stopSession", "reasonCode", "(Ljava/lang/Integer;)V", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@InternalAmplifyApi
public final class FaceLivenessSession {
    private final String challengeId;
    private final FaceLivenessChallengeType challengeType;
    private final List<FaceLivenessSessionChallenge> challenges;
    private final Function1<ChallengeResponseEvent, Unit> onChallengeResponseEvent;
    private final Function1<VideoEvent, Unit> onVideoEvent;
    private final Function1<Integer, Unit> stopLivenessSession;

    /* JADX WARN: Multi-variable type inference failed */
    public FaceLivenessSession(String challengeId, FaceLivenessChallengeType challengeType, List<? extends FaceLivenessSessionChallenge> challenges, Function1<? super VideoEvent, Unit> onVideoEvent, Function1<? super ChallengeResponseEvent, Unit> onChallengeResponseEvent, Function1<? super Integer, Unit> stopLivenessSession) {
        Intrinsics.checkNotNullParameter(challengeId, "challengeId");
        Intrinsics.checkNotNullParameter(challengeType, "challengeType");
        Intrinsics.checkNotNullParameter(challenges, "challenges");
        Intrinsics.checkNotNullParameter(onVideoEvent, "onVideoEvent");
        Intrinsics.checkNotNullParameter(onChallengeResponseEvent, "onChallengeResponseEvent");
        Intrinsics.checkNotNullParameter(stopLivenessSession, "stopLivenessSession");
        this.challengeId = challengeId;
        this.challengeType = challengeType;
        this.challenges = challenges;
        this.onVideoEvent = onVideoEvent;
        this.onChallengeResponseEvent = onChallengeResponseEvent;
        this.stopLivenessSession = stopLivenessSession;
    }

    public static /* synthetic */ void stopSession$default(FaceLivenessSession faceLivenessSession, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = null;
        }
        faceLivenessSession.stopSession(num);
    }

    public final String getChallengeId() {
        return this.challengeId;
    }

    public final FaceLivenessChallengeType getChallengeType() {
        return this.challengeType;
    }

    public final List<FaceLivenessSessionChallenge> getChallenges() {
        return this.challenges;
    }

    public final void sendChallengeResponseEvent(ChallengeResponseEvent challengeResponseEvent) {
        Intrinsics.checkNotNullParameter(challengeResponseEvent, "challengeResponseEvent");
        this.onChallengeResponseEvent.invoke(challengeResponseEvent);
    }

    public final void sendVideoEvent(VideoEvent videoEvent) {
        Intrinsics.checkNotNullParameter(videoEvent, "videoEvent");
        this.onVideoEvent.invoke(videoEvent);
    }

    public final void stopSession() {
        stopSession$default(this, null, 1, null);
    }

    public final void stopSession(Integer reasonCode) {
        this.stopLivenessSession.invoke(reasonCode);
    }
}
