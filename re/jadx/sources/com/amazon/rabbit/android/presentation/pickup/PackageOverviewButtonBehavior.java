package com.amazon.rabbit.android.presentation.pickup;

import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageOverviewViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "", "buttonText", "", "buttonAction", "Lkotlin/Function0;", "", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "getButtonText", "()I", "getButtonAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageOverviewButtonBehavior {
    public static final int $stable = 0;
    private final Function0<Unit> buttonAction;
    private final int buttonText;

    public PackageOverviewButtonBehavior(@StringRes int i2, Function0<Unit> buttonAction) {
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        this.buttonText = i2;
        this.buttonAction = buttonAction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackageOverviewButtonBehavior copy$default(PackageOverviewButtonBehavior packageOverviewButtonBehavior, int i2, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = packageOverviewButtonBehavior.buttonText;
        }
        if ((i3 & 2) != 0) {
            function0 = packageOverviewButtonBehavior.buttonAction;
        }
        return packageOverviewButtonBehavior.copy(i2, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getButtonText() {
        return this.buttonText;
    }

    public final Function0<Unit> component2() {
        return this.buttonAction;
    }

    public final PackageOverviewButtonBehavior copy(@StringRes int buttonText, Function0<Unit> buttonAction) {
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        return new PackageOverviewButtonBehavior(buttonText, buttonAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageOverviewButtonBehavior)) {
            return false;
        }
        PackageOverviewButtonBehavior packageOverviewButtonBehavior = (PackageOverviewButtonBehavior) other;
        return this.buttonText == packageOverviewButtonBehavior.buttonText && Intrinsics.areEqual(this.buttonAction, packageOverviewButtonBehavior.buttonAction);
    }

    public final Function0<Unit> getButtonAction() {
        return this.buttonAction;
    }

    public final int getButtonText() {
        return this.buttonText;
    }

    public int hashCode() {
        return this.buttonAction.hashCode() + (Integer.hashCode(this.buttonText) * 31);
    }

    public String toString() {
        return "PackageOverviewButtonBehavior(buttonText=" + this.buttonText + ", buttonAction=" + this.buttonAction + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
