package com.amazon.rabbit.asl.model;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/asl/model/FailState;", "Lcom/amazon/rabbit/asl/model/State;", "error", "", "cause", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getCause", "isTerminal", "", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FailState extends State {

    @SerializedName("Cause")
    private final String cause;

    @SerializedName("Error")
    private final String error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FailState(String error, String cause) {
        super("Fail", null, 2, null);
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.error = error;
        this.cause = cause;
    }

    public static /* synthetic */ FailState copy$default(FailState failState, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = failState.error;
        }
        if ((i2 & 2) != 0) {
            str2 = failState.cause;
        }
        return failState.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCause() {
        return this.cause;
    }

    public final FailState copy(String error, String cause) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(cause, "cause");
        return new FailState(error, cause);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FailState)) {
            return false;
        }
        FailState failState = (FailState) other;
        return Intrinsics.areEqual(this.error, failState.error) && Intrinsics.areEqual(this.cause, failState.cause);
    }

    public final String getCause() {
        return this.cause;
    }

    public final String getError() {
        return this.error;
    }

    public int hashCode() {
        return this.cause.hashCode() + (this.error.hashCode() * 31);
    }

    @Override // com.amazon.rabbit.asl.model.State
    public boolean isTerminal() {
        return true;
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("FailState(error=", this.error, ", cause=", this.cause, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
