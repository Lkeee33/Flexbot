package com.amazon.flex.scheduling.offers.presentation.footerbuttonsview;

import a.J$$ExternalSyntheticOutline0;
import android.content.Context;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.ui.viewutils.RateLimitUnitWrapper;
import com.amazon.flex.scheduling.utils.ExpiryStringProvider;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DoubleButtonsFooterInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010,\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0086\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u00020\nHÖ\u0081\u0004J\n\u00102\u001a\u00020\bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b \u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00063"}, d2 = {"Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/DoubleButtonsFooterContract;", "", "isHorizontal", "", "isPrimaryButtonSwipeButton", "primaryButtonTextProvider", "Lkotlin/Function1;", "Landroid/content/Context;", "", "secondaryButtonTextId", "", "onPrimaryButtonClicked", "Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper;", "onSecondaryButtonClicked", "primaryButtonEnabled", "secondaryButtonEnabled", "infoAlertTextId", "expiryStringProvider", "Lcom/amazon/flex/scheduling/utils/ExpiryStringProvider;", "<init>", "(ZZLkotlin/jvm/functions/Function1;Ljava/lang/Integer;Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper;Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper;ZZLjava/lang/Integer;Lcom/amazon/flex/scheduling/utils/ExpiryStringProvider;)V", "()Z", "getPrimaryButtonTextProvider", "()Lkotlin/jvm/functions/Function1;", "getSecondaryButtonTextId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOnPrimaryButtonClicked", "()Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper;", "getOnSecondaryButtonClicked", "getPrimaryButtonEnabled", "getSecondaryButtonEnabled", "getInfoAlertTextId", "getExpiryStringProvider", "()Lcom/amazon/flex/scheduling/utils/ExpiryStringProvider;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(ZZLkotlin/jvm/functions/Function1;Ljava/lang/Integer;Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper;Lcom/amazon/flex/scheduling/ui/viewutils/RateLimitUnitWrapper;ZZLjava/lang/Integer;Lcom/amazon/flex/scheduling/utils/ExpiryStringProvider;)Lcom/amazon/flex/scheduling/offers/presentation/footerbuttonsview/DoubleButtonsFooterContract;", "equals", "other", "hashCode", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DoubleButtonsFooterContract {
    public static final int $stable = 8;
    private final ExpiryStringProvider expiryStringProvider;
    private final Integer infoAlertTextId;
    private final boolean isHorizontal;
    private final boolean isPrimaryButtonSwipeButton;
    private final RateLimitUnitWrapper onPrimaryButtonClicked;
    private final RateLimitUnitWrapper onSecondaryButtonClicked;
    private final boolean primaryButtonEnabled;
    private final Function1<Context, String> primaryButtonTextProvider;
    private final boolean secondaryButtonEnabled;
    private final Integer secondaryButtonTextId;

    /* JADX WARN: Multi-variable type inference failed */
    public DoubleButtonsFooterContract(boolean z2, boolean z3, Function1<? super Context, String> function1, Integer num, RateLimitUnitWrapper onPrimaryButtonClicked, RateLimitUnitWrapper onSecondaryButtonClicked, boolean z4, boolean z5, Integer num2, ExpiryStringProvider expiryStringProvider) {
        Intrinsics.checkNotNullParameter(onPrimaryButtonClicked, "onPrimaryButtonClicked");
        Intrinsics.checkNotNullParameter(onSecondaryButtonClicked, "onSecondaryButtonClicked");
        this.isHorizontal = z2;
        this.isPrimaryButtonSwipeButton = z3;
        this.primaryButtonTextProvider = function1;
        this.secondaryButtonTextId = num;
        this.onPrimaryButtonClicked = onPrimaryButtonClicked;
        this.onSecondaryButtonClicked = onSecondaryButtonClicked;
        this.primaryButtonEnabled = z4;
        this.secondaryButtonEnabled = z5;
        this.infoAlertTextId = num2;
        this.expiryStringProvider = expiryStringProvider;
    }

    public /* synthetic */ DoubleButtonsFooterContract(boolean z2, boolean z3, Function1 function1, Integer num, RateLimitUnitWrapper rateLimitUnitWrapper, RateLimitUnitWrapper rateLimitUnitWrapper2, boolean z4, boolean z5, Integer num2, ExpiryStringProvider expiryStringProvider, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2, (i2 & 2) != 0 ? false : z3, (i2 & 4) != 0 ? null : function1, (i2 & 8) != 0 ? null : num, rateLimitUnitWrapper, rateLimitUnitWrapper2, (i2 & 64) != 0 ? true : z4, (i2 & 128) != 0 ? true : z5, (i2 & 256) != 0 ? null : num2, (i2 & 512) != 0 ? null : expiryStringProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DoubleButtonsFooterContract copy$default(DoubleButtonsFooterContract doubleButtonsFooterContract, boolean z2, boolean z3, Function1 function1, Integer num, RateLimitUnitWrapper rateLimitUnitWrapper, RateLimitUnitWrapper rateLimitUnitWrapper2, boolean z4, boolean z5, Integer num2, ExpiryStringProvider expiryStringProvider, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = doubleButtonsFooterContract.isHorizontal;
        }
        if ((i2 & 2) != 0) {
            z3 = doubleButtonsFooterContract.isPrimaryButtonSwipeButton;
        }
        if ((i2 & 4) != 0) {
            function1 = doubleButtonsFooterContract.primaryButtonTextProvider;
        }
        if ((i2 & 8) != 0) {
            num = doubleButtonsFooterContract.secondaryButtonTextId;
        }
        if ((i2 & 16) != 0) {
            rateLimitUnitWrapper = doubleButtonsFooterContract.onPrimaryButtonClicked;
        }
        if ((i2 & 32) != 0) {
            rateLimitUnitWrapper2 = doubleButtonsFooterContract.onSecondaryButtonClicked;
        }
        if ((i2 & 64) != 0) {
            z4 = doubleButtonsFooterContract.primaryButtonEnabled;
        }
        if ((i2 & 128) != 0) {
            z5 = doubleButtonsFooterContract.secondaryButtonEnabled;
        }
        if ((i2 & 256) != 0) {
            num2 = doubleButtonsFooterContract.infoAlertTextId;
        }
        if ((i2 & 512) != 0) {
            expiryStringProvider = doubleButtonsFooterContract.expiryStringProvider;
        }
        Integer num3 = num2;
        ExpiryStringProvider expiryStringProvider2 = expiryStringProvider;
        boolean z6 = z4;
        boolean z7 = z5;
        RateLimitUnitWrapper rateLimitUnitWrapper3 = rateLimitUnitWrapper;
        RateLimitUnitWrapper rateLimitUnitWrapper4 = rateLimitUnitWrapper2;
        return doubleButtonsFooterContract.copy(z2, z3, function1, num, rateLimitUnitWrapper3, rateLimitUnitWrapper4, z6, z7, num3, expiryStringProvider2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsHorizontal() {
        return this.isHorizontal;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ExpiryStringProvider getExpiryStringProvider() {
        return this.expiryStringProvider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPrimaryButtonSwipeButton() {
        return this.isPrimaryButtonSwipeButton;
    }

    public final Function1<Context, String> component3() {
        return this.primaryButtonTextProvider;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSecondaryButtonTextId() {
        return this.secondaryButtonTextId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RateLimitUnitWrapper getOnPrimaryButtonClicked() {
        return this.onPrimaryButtonClicked;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RateLimitUnitWrapper getOnSecondaryButtonClicked() {
        return this.onSecondaryButtonClicked;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPrimaryButtonEnabled() {
        return this.primaryButtonEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSecondaryButtonEnabled() {
        return this.secondaryButtonEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getInfoAlertTextId() {
        return this.infoAlertTextId;
    }

    public final DoubleButtonsFooterContract copy(boolean isHorizontal, boolean isPrimaryButtonSwipeButton, Function1<? super Context, String> primaryButtonTextProvider, Integer secondaryButtonTextId, RateLimitUnitWrapper onPrimaryButtonClicked, RateLimitUnitWrapper onSecondaryButtonClicked, boolean primaryButtonEnabled, boolean secondaryButtonEnabled, Integer infoAlertTextId, ExpiryStringProvider expiryStringProvider) {
        Intrinsics.checkNotNullParameter(onPrimaryButtonClicked, "onPrimaryButtonClicked");
        Intrinsics.checkNotNullParameter(onSecondaryButtonClicked, "onSecondaryButtonClicked");
        return new DoubleButtonsFooterContract(isHorizontal, isPrimaryButtonSwipeButton, primaryButtonTextProvider, secondaryButtonTextId, onPrimaryButtonClicked, onSecondaryButtonClicked, primaryButtonEnabled, secondaryButtonEnabled, infoAlertTextId, expiryStringProvider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoubleButtonsFooterContract)) {
            return false;
        }
        DoubleButtonsFooterContract doubleButtonsFooterContract = (DoubleButtonsFooterContract) other;
        return this.isHorizontal == doubleButtonsFooterContract.isHorizontal && this.isPrimaryButtonSwipeButton == doubleButtonsFooterContract.isPrimaryButtonSwipeButton && Intrinsics.areEqual(this.primaryButtonTextProvider, doubleButtonsFooterContract.primaryButtonTextProvider) && Intrinsics.areEqual(this.secondaryButtonTextId, doubleButtonsFooterContract.secondaryButtonTextId) && Intrinsics.areEqual(this.onPrimaryButtonClicked, doubleButtonsFooterContract.onPrimaryButtonClicked) && Intrinsics.areEqual(this.onSecondaryButtonClicked, doubleButtonsFooterContract.onSecondaryButtonClicked) && this.primaryButtonEnabled == doubleButtonsFooterContract.primaryButtonEnabled && this.secondaryButtonEnabled == doubleButtonsFooterContract.secondaryButtonEnabled && Intrinsics.areEqual(this.infoAlertTextId, doubleButtonsFooterContract.infoAlertTextId) && Intrinsics.areEqual(this.expiryStringProvider, doubleButtonsFooterContract.expiryStringProvider);
    }

    public final ExpiryStringProvider getExpiryStringProvider() {
        return this.expiryStringProvider;
    }

    public final Integer getInfoAlertTextId() {
        return this.infoAlertTextId;
    }

    public final RateLimitUnitWrapper getOnPrimaryButtonClicked() {
        return this.onPrimaryButtonClicked;
    }

    public final RateLimitUnitWrapper getOnSecondaryButtonClicked() {
        return this.onSecondaryButtonClicked;
    }

    public final boolean getPrimaryButtonEnabled() {
        return this.primaryButtonEnabled;
    }

    public final Function1<Context, String> getPrimaryButtonTextProvider() {
        return this.primaryButtonTextProvider;
    }

    public final boolean getSecondaryButtonEnabled() {
        return this.secondaryButtonEnabled;
    }

    public final Integer getSecondaryButtonTextId() {
        return this.secondaryButtonTextId;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isHorizontal) * 31, 31, this.isPrimaryButtonSwipeButton);
        Function1<Context, String> function1 = this.primaryButtonTextProvider;
        int iHashCode = (iM + (function1 == null ? 0 : function1.hashCode())) * 31;
        Integer num = this.secondaryButtonTextId;
        int iM2 = J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.onSecondaryButtonClicked.hashCode() + ((this.onPrimaryButtonClicked.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31, 31, this.primaryButtonEnabled), 31, this.secondaryButtonEnabled);
        Integer num2 = this.infoAlertTextId;
        int iHashCode2 = (iM2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        ExpiryStringProvider expiryStringProvider = this.expiryStringProvider;
        return iHashCode2 + (expiryStringProvider != null ? expiryStringProvider.hashCode() : 0);
    }

    public final boolean isHorizontal() {
        return this.isHorizontal;
    }

    public final boolean isPrimaryButtonSwipeButton() {
        return this.isPrimaryButtonSwipeButton;
    }

    public String toString() {
        boolean z2 = this.isHorizontal;
        boolean z3 = this.isPrimaryButtonSwipeButton;
        Function1<Context, String> function1 = this.primaryButtonTextProvider;
        Integer num = this.secondaryButtonTextId;
        RateLimitUnitWrapper rateLimitUnitWrapper = this.onPrimaryButtonClicked;
        RateLimitUnitWrapper rateLimitUnitWrapper2 = this.onSecondaryButtonClicked;
        boolean z4 = this.primaryButtonEnabled;
        boolean z5 = this.secondaryButtonEnabled;
        Integer num2 = this.infoAlertTextId;
        ExpiryStringProvider expiryStringProvider = this.expiryStringProvider;
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("DoubleButtonsFooterContract(isHorizontal=", ", isPrimaryButtonSwipeButton=", ", primaryButtonTextProvider=", z2, z3);
        sbM.append(function1);
        sbM.append(", secondaryButtonTextId=");
        sbM.append(num);
        sbM.append(", onPrimaryButtonClicked=");
        sbM.append(rateLimitUnitWrapper);
        sbM.append(", onSecondaryButtonClicked=");
        sbM.append(rateLimitUnitWrapper2);
        sbM.append(", primaryButtonEnabled=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z4, ", secondaryButtonEnabled=", z5, ", infoAlertTextId=");
        sbM.append(num2);
        sbM.append(", expiryStringProvider=");
        sbM.append(expiryStringProvider);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
