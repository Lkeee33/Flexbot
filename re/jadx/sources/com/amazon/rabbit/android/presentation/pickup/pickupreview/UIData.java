package com.amazon.rabbit.android.presentation.pickup.pickupreview;

import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupReviewInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/UIData;", "", "showProgressDialog", "", "isPickupComplete", "error", "", "<init>", "(ZZLjava/lang/Integer;)V", "getShowProgressDialog", "()Z", "getError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ZZLjava/lang/Integer;)Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/UIData;", "equals", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UIData {
    public static final int $stable = 0;
    private final Integer error;
    private final boolean isPickupComplete;
    private final boolean showProgressDialog;

    public UIData() {
        this(false, false, null, 7, null);
    }

    public UIData(boolean z2, boolean z3, Integer num) {
        this.showProgressDialog = z2;
        this.isPickupComplete = z3;
        this.error = num;
    }

    public /* synthetic */ UIData(boolean z2, boolean z3, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z3, (i2 & 4) != 0 ? null : num);
    }

    public static /* synthetic */ UIData copy$default(UIData uIData, boolean z2, boolean z3, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = uIData.showProgressDialog;
        }
        if ((i2 & 2) != 0) {
            z3 = uIData.isPickupComplete;
        }
        if ((i2 & 4) != 0) {
            num = uIData.error;
        }
        return uIData.copy(z2, z3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowProgressDialog() {
        return this.showProgressDialog;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPickupComplete() {
        return this.isPickupComplete;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getError() {
        return this.error;
    }

    public final UIData copy(boolean showProgressDialog, boolean isPickupComplete, Integer error) {
        return new UIData(showProgressDialog, isPickupComplete, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIData)) {
            return false;
        }
        UIData uIData = (UIData) other;
        return this.showProgressDialog == uIData.showProgressDialog && this.isPickupComplete == uIData.isPickupComplete && Intrinsics.areEqual(this.error, uIData.error);
    }

    public final Integer getError() {
        return this.error;
    }

    public final boolean getShowProgressDialog() {
        return this.showProgressDialog;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.showProgressDialog) * 31, 31, this.isPickupComplete);
        Integer num = this.error;
        return iM + (num == null ? 0 : num.hashCode());
    }

    public final boolean isPickupComplete() {
        return this.isPickupComplete;
    }

    public String toString() {
        boolean z2 = this.showProgressDialog;
        boolean z3 = this.isPickupComplete;
        return Transition$$ExternalSyntheticLambda2.m(SavedStateReader$$ExternalSyntheticOutline0.m("UIData(showProgressDialog=", ", isPickupComplete=", ", error=", z2, z3), this.error, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
