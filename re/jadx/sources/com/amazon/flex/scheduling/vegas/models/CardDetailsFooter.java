package com.amazon.flex.scheduling.vegas.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardDetails.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/CardDetailsFooter;", "", "alertText", "", "buttonLayoutDirection", "Lcom/amazon/flex/scheduling/vegas/models/ButtonLayoutDirection;", "primaryButton", "Lcom/amazon/flex/scheduling/vegas/models/CardDetailsButton;", "secondaryButton", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/scheduling/vegas/models/ButtonLayoutDirection;Lcom/amazon/flex/scheduling/vegas/models/CardDetailsButton;Lcom/amazon/flex/scheduling/vegas/models/CardDetailsButton;)V", "getAlertText", "()Ljava/lang/String;", "getButtonLayoutDirection", "()Lcom/amazon/flex/scheduling/vegas/models/ButtonLayoutDirection;", "getPrimaryButton", "()Lcom/amazon/flex/scheduling/vegas/models/CardDetailsButton;", "getSecondaryButton", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CardDetailsFooter {
    public static final int $stable = 0;
    private final String alertText;
    private final ButtonLayoutDirection buttonLayoutDirection;
    private final CardDetailsButton primaryButton;
    private final CardDetailsButton secondaryButton;

    public CardDetailsFooter(String str, ButtonLayoutDirection buttonLayoutDirection, CardDetailsButton cardDetailsButton, CardDetailsButton cardDetailsButton2) {
        Intrinsics.checkNotNullParameter(buttonLayoutDirection, "buttonLayoutDirection");
        this.alertText = str;
        this.buttonLayoutDirection = buttonLayoutDirection;
        this.primaryButton = cardDetailsButton;
        this.secondaryButton = cardDetailsButton2;
    }

    public static /* synthetic */ CardDetailsFooter copy$default(CardDetailsFooter cardDetailsFooter, String str, ButtonLayoutDirection buttonLayoutDirection, CardDetailsButton cardDetailsButton, CardDetailsButton cardDetailsButton2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cardDetailsFooter.alertText;
        }
        if ((i2 & 2) != 0) {
            buttonLayoutDirection = cardDetailsFooter.buttonLayoutDirection;
        }
        if ((i2 & 4) != 0) {
            cardDetailsButton = cardDetailsFooter.primaryButton;
        }
        if ((i2 & 8) != 0) {
            cardDetailsButton2 = cardDetailsFooter.secondaryButton;
        }
        return cardDetailsFooter.copy(str, buttonLayoutDirection, cardDetailsButton, cardDetailsButton2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlertText() {
        return this.alertText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ButtonLayoutDirection getButtonLayoutDirection() {
        return this.buttonLayoutDirection;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CardDetailsButton getPrimaryButton() {
        return this.primaryButton;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CardDetailsButton getSecondaryButton() {
        return this.secondaryButton;
    }

    public final CardDetailsFooter copy(String alertText, ButtonLayoutDirection buttonLayoutDirection, CardDetailsButton primaryButton, CardDetailsButton secondaryButton) {
        Intrinsics.checkNotNullParameter(buttonLayoutDirection, "buttonLayoutDirection");
        return new CardDetailsFooter(alertText, buttonLayoutDirection, primaryButton, secondaryButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardDetailsFooter)) {
            return false;
        }
        CardDetailsFooter cardDetailsFooter = (CardDetailsFooter) other;
        return Intrinsics.areEqual(this.alertText, cardDetailsFooter.alertText) && this.buttonLayoutDirection == cardDetailsFooter.buttonLayoutDirection && Intrinsics.areEqual(this.primaryButton, cardDetailsFooter.primaryButton) && Intrinsics.areEqual(this.secondaryButton, cardDetailsFooter.secondaryButton);
    }

    public final String getAlertText() {
        return this.alertText;
    }

    public final ButtonLayoutDirection getButtonLayoutDirection() {
        return this.buttonLayoutDirection;
    }

    public final CardDetailsButton getPrimaryButton() {
        return this.primaryButton;
    }

    public final CardDetailsButton getSecondaryButton() {
        return this.secondaryButton;
    }

    public int hashCode() {
        String str = this.alertText;
        int iHashCode = (this.buttonLayoutDirection.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        CardDetailsButton cardDetailsButton = this.primaryButton;
        int iHashCode2 = (iHashCode + (cardDetailsButton == null ? 0 : cardDetailsButton.hashCode())) * 31;
        CardDetailsButton cardDetailsButton2 = this.secondaryButton;
        return iHashCode2 + (cardDetailsButton2 != null ? cardDetailsButton2.hashCode() : 0);
    }

    public String toString() {
        return "CardDetailsFooter(alertText=" + this.alertText + ", buttonLayoutDirection=" + this.buttonLayoutDirection + ", primaryButton=" + this.primaryButton + ", secondaryButton=" + this.secondaryButton + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
