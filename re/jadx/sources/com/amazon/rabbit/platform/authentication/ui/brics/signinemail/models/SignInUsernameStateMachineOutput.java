package com.amazon.rabbit.platform.authentication.ui.brics.signinemail.models;

import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SignInUsernameStateMachineOutput.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/models/SignInUsernameStateMachineOutput;", "", HintConstants.AUTOFILL_HINT_USERNAME, "", "workflowType", "Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/models/SignInUsernameOutputWorkflowType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/models/SignInUsernameOutputWorkflowType;)V", "getUsername", "()Ljava/lang/String;", "getWorkflowType", "()Lcom/amazon/rabbit/platform/authentication/ui/brics/signinemail/models/SignInUsernameOutputWorkflowType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAuthenticationUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SignInUsernameStateMachineOutput {
    private final String username;
    private final SignInUsernameOutputWorkflowType workflowType;

    public SignInUsernameStateMachineOutput(String str, SignInUsernameOutputWorkflowType workflowType) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.username = str;
        this.workflowType = workflowType;
    }

    public static /* synthetic */ SignInUsernameStateMachineOutput copy$default(SignInUsernameStateMachineOutput signInUsernameStateMachineOutput, String str, SignInUsernameOutputWorkflowType signInUsernameOutputWorkflowType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = signInUsernameStateMachineOutput.username;
        }
        if ((i2 & 2) != 0) {
            signInUsernameOutputWorkflowType = signInUsernameStateMachineOutput.workflowType;
        }
        return signInUsernameStateMachineOutput.copy(str, signInUsernameOutputWorkflowType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SignInUsernameOutputWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public final SignInUsernameStateMachineOutput copy(String username, SignInUsernameOutputWorkflowType workflowType) {
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new SignInUsernameStateMachineOutput(username, workflowType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInUsernameStateMachineOutput)) {
            return false;
        }
        SignInUsernameStateMachineOutput signInUsernameStateMachineOutput = (SignInUsernameStateMachineOutput) other;
        return Intrinsics.areEqual(this.username, signInUsernameStateMachineOutput.username) && this.workflowType == signInUsernameStateMachineOutput.workflowType;
    }

    public final String getUsername() {
        return this.username;
    }

    public final SignInUsernameOutputWorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        String str = this.username;
        return this.workflowType.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return "SignInUsernameStateMachineOutput(username=" + this.username + ", workflowType=" + this.workflowType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
