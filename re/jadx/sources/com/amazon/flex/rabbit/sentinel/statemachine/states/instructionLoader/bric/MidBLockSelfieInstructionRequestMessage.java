package com.amazon.flex.rabbit.sentinel.statemachine.states.instructionLoader.bric;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InstructionLoaderRouter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/statemachine/states/instructionLoader/bric/MidBLockSelfieInstructionRequestMessage;", "", "sessionId", "", "selfieCheckRequestType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "setSessionId", "(Ljava/lang/String;)V", "getSelfieCheckRequestType", "setSelfieCheckRequestType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class MidBLockSelfieInstructionRequestMessage {
    private String selfieCheckRequestType;
    private String sessionId;

    public MidBLockSelfieInstructionRequestMessage(String str, String selfieCheckRequestType) {
        Intrinsics.checkNotNullParameter(selfieCheckRequestType, "selfieCheckRequestType");
        this.sessionId = str;
        this.selfieCheckRequestType = selfieCheckRequestType;
    }

    public static /* synthetic */ MidBLockSelfieInstructionRequestMessage copy$default(MidBLockSelfieInstructionRequestMessage midBLockSelfieInstructionRequestMessage, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = midBLockSelfieInstructionRequestMessage.sessionId;
        }
        if ((i2 & 2) != 0) {
            str2 = midBLockSelfieInstructionRequestMessage.selfieCheckRequestType;
        }
        return midBLockSelfieInstructionRequestMessage.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSelfieCheckRequestType() {
        return this.selfieCheckRequestType;
    }

    public final MidBLockSelfieInstructionRequestMessage copy(String sessionId, String selfieCheckRequestType) {
        Intrinsics.checkNotNullParameter(selfieCheckRequestType, "selfieCheckRequestType");
        return new MidBLockSelfieInstructionRequestMessage(sessionId, selfieCheckRequestType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MidBLockSelfieInstructionRequestMessage)) {
            return false;
        }
        MidBLockSelfieInstructionRequestMessage midBLockSelfieInstructionRequestMessage = (MidBLockSelfieInstructionRequestMessage) other;
        return Intrinsics.areEqual(this.sessionId, midBLockSelfieInstructionRequestMessage.sessionId) && Intrinsics.areEqual(this.selfieCheckRequestType, midBLockSelfieInstructionRequestMessage.selfieCheckRequestType);
    }

    public final String getSelfieCheckRequestType() {
        return this.selfieCheckRequestType;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        String str = this.sessionId;
        return this.selfieCheckRequestType.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final void setSelfieCheckRequestType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selfieCheckRequestType = str;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("MidBLockSelfieInstructionRequestMessage(sessionId=", this.sessionId, ", selfieCheckRequestType=", this.selfieCheckRequestType, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
