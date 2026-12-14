package com.amazon.flex.scheduling.vegas.models;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardDetails.kt */
/* JADX INFO: loaded from: classes24.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/models/CardDetailsButton;", "", "isSwipe", "", "title", "", "isEnabled", "action", "Lcom/amazon/flex/scheduling/vegas/models/ButtonAction;", "<init>", "(ZLjava/lang/String;ZLcom/amazon/flex/scheduling/vegas/models/ButtonAction;)V", "()Z", "getTitle", "()Ljava/lang/String;", "getAction", "()Lcom/amazon/flex/scheduling/vegas/models/ButtonAction;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CardDetailsButton {
    public static final int $stable = 0;
    private final ButtonAction action;
    private final boolean isEnabled;
    private final boolean isSwipe;
    private final String title;

    public CardDetailsButton(boolean z2, String title, boolean z3, ButtonAction action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(action, "action");
        this.isSwipe = z2;
        this.title = title;
        this.isEnabled = z3;
        this.action = action;
    }

    public static /* synthetic */ CardDetailsButton copy$default(CardDetailsButton cardDetailsButton, boolean z2, String str, boolean z3, ButtonAction buttonAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = cardDetailsButton.isSwipe;
        }
        if ((i2 & 2) != 0) {
            str = cardDetailsButton.title;
        }
        if ((i2 & 4) != 0) {
            z3 = cardDetailsButton.isEnabled;
        }
        if ((i2 & 8) != 0) {
            buttonAction = cardDetailsButton.action;
        }
        return cardDetailsButton.copy(z2, str, z3, buttonAction);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSwipe() {
        return this.isSwipe;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ButtonAction getAction() {
        return this.action;
    }

    public final CardDetailsButton copy(boolean isSwipe, String title, boolean isEnabled, ButtonAction action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(action, "action");
        return new CardDetailsButton(isSwipe, title, isEnabled, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardDetailsButton)) {
            return false;
        }
        CardDetailsButton cardDetailsButton = (CardDetailsButton) other;
        return this.isSwipe == cardDetailsButton.isSwipe && Intrinsics.areEqual(this.title, cardDetailsButton.title) && this.isEnabled == cardDetailsButton.isEnabled && this.action == cardDetailsButton.action;
    }

    public final ButtonAction getAction() {
        return this.action;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.action.hashCode() + J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isSwipe) * 31, 31, this.title), 31, this.isEnabled);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final boolean isSwipe() {
        return this.isSwipe;
    }

    public String toString() {
        boolean z2 = this.isSwipe;
        String str = this.title;
        boolean z3 = this.isEnabled;
        ButtonAction buttonAction = this.action;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("CardDetailsButton(isSwipe=", ", title=", str, ", isEnabled=", z2);
        sbM.append(z3);
        sbM.append(", action=");
        sbM.append(buttonAction);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
