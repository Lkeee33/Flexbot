package com.amazon.rabbit.android.questionverification.tasks.shim.translator;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonParseException;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TranslateItemVerificationStopTaskHandlerInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/questionverification/tasks/shim/translator/ShimJsonParseException;", "Lcom/google/gson/JsonParseException;", "errorCode", "", "actionType", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/String;", "getActionType", "getErrorMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidQuestionVerification_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShimJsonParseException extends JsonParseException {
    private final String actionType;
    private final String errorCode;
    private final String errorMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimJsonParseException(String errorCode, String actionType, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.errorCode = errorCode;
        this.actionType = actionType;
        this.errorMessage = str;
    }

    public /* synthetic */ ShimJsonParseException(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "JSON_PARSING_ERROR" : str, str2, str3);
    }

    public static /* synthetic */ ShimJsonParseException copy$default(ShimJsonParseException shimJsonParseException, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = shimJsonParseException.errorCode;
        }
        if ((i2 & 2) != 0) {
            str2 = shimJsonParseException.actionType;
        }
        if ((i2 & 4) != 0) {
            str3 = shimJsonParseException.errorMessage;
        }
        return shimJsonParseException.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final ShimJsonParseException copy(String errorCode, String actionType, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new ShimJsonParseException(errorCode, actionType, errorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShimJsonParseException)) {
            return false;
        }
        ShimJsonParseException shimJsonParseException = (ShimJsonParseException) other;
        return Intrinsics.areEqual(this.errorCode, shimJsonParseException.errorCode) && Intrinsics.areEqual(this.actionType, shimJsonParseException.actionType) && Intrinsics.areEqual(this.errorMessage, shimJsonParseException.errorMessage);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.errorCode.hashCode() * 31, 31, this.actionType);
        String str = this.errorMessage;
        return iM + (str == null ? 0 : str.hashCode());
    }

    @Override // java.lang.Throwable
    public String toString() {
        String str = this.errorCode;
        String str2 = this.actionType;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ShimJsonParseException(errorCode=", str, ", actionType=", str2, ", errorMessage="), this.errorMessage, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
