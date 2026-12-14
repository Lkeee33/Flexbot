package com.amazon.rabbit.android.presentation.checkin.partner.driver.helperqrscan;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualHelperCodeInputInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/partner/driver/helperqrscan/ManualHelperCodeInputViewState;", "", "title", "", "primaryButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPrimaryButtonText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManualHelperCodeInputViewState {
    public static final int $stable = 0;
    private final String primaryButtonText;
    private final String title;

    public ManualHelperCodeInputViewState(String title, String primaryButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        this.title = title;
        this.primaryButtonText = primaryButtonText;
    }

    public static /* synthetic */ ManualHelperCodeInputViewState copy$default(ManualHelperCodeInputViewState manualHelperCodeInputViewState, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = manualHelperCodeInputViewState.title;
        }
        if ((i2 & 2) != 0) {
            str2 = manualHelperCodeInputViewState.primaryButtonText;
        }
        return manualHelperCodeInputViewState.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final ManualHelperCodeInputViewState copy(String title, String primaryButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
        return new ManualHelperCodeInputViewState(title, primaryButtonText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualHelperCodeInputViewState)) {
            return false;
        }
        ManualHelperCodeInputViewState manualHelperCodeInputViewState = (ManualHelperCodeInputViewState) other;
        return Intrinsics.areEqual(this.title, manualHelperCodeInputViewState.title) && Intrinsics.areEqual(this.primaryButtonText, manualHelperCodeInputViewState.primaryButtonText);
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.primaryButtonText.hashCode() + (this.title.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("ManualHelperCodeInputViewState(title=", this.title, ", primaryButtonText=", this.primaryButtonText, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
