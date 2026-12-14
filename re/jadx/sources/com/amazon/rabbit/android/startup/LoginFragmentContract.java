package com.amazon.rabbit.android.startup;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.login.LoginFragment;
import com.amazon.rabbit.android.startup.base.StartupContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LoginFragmentTaskHandler.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/startup/LoginFragmentContract;", "Lcom/amazon/rabbit/android/startup/base/StartupContract;", "isLegacy", "", HintConstants.AUTOFILL_HINT_USERNAME, "", LoginFragment.INITIAL_WORKFLOW_TYPE, "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getUsername", "()Ljava/lang/String;", "getInitialWorkflowType", "useLegacy", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LoginFragmentContract implements StartupContract {
    public static final int $stable = 0;
    private final String initialWorkflowType;
    private final boolean isLegacy;
    private final String username;

    public LoginFragmentContract() {
        this(false, null, null, 7, null);
    }

    public LoginFragmentContract(boolean z2, String str, String str2) {
        this.isLegacy = z2;
        this.username = str;
        this.initialWorkflowType = str2;
    }

    public /* synthetic */ LoginFragmentContract(boolean z2, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }

    public final String getInitialWorkflowType() {
        return this.initialWorkflowType;
    }

    public final String getUsername() {
        return this.username;
    }

    @Override // com.amazon.rabbit.android.startup.base.StartupContract
    /* JADX INFO: renamed from: useLegacy, reason: from getter */
    public boolean getIsLegacy() {
        return this.isLegacy;
    }
}
