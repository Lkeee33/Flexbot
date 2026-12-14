package com.amazon.apollo.flex.scheduling.graphql.models.fragment;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.apollo.flex.scheduling.graphql.models.type.CardDetailsButtonAction;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardDetailsButtonFragment.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u0003\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u0006\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011¨\u0006 "}, d2 = {"Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsButtonFragment;", "", "", "isSwipe", "", "title", "isEnabled", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/CardDetailsButtonAction;", "action", "<init>", "(ZLjava/lang/String;ZLcom/amazon/apollo/flex/scheduling/graphql/models/type/CardDetailsButtonAction;)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/amazon/apollo/flex/scheduling/graphql/models/type/CardDetailsButtonAction;", "copy", "(ZLjava/lang/String;ZLcom/amazon/apollo/flex/scheduling/graphql/models/type/CardDetailsButtonAction;)Lcom/amazon/apollo/flex/scheduling/graphql/models/fragment/CardDetailsButtonFragment;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Ljava/lang/String;", "getTitle", "Lcom/amazon/apollo/flex/scheduling/graphql/models/type/CardDetailsButtonAction;", "getAction", "FlexGraphQL-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CardDetailsButtonFragment {
    private final CardDetailsButtonAction action;
    private final boolean isEnabled;
    private final boolean isSwipe;
    private final String title;

    public CardDetailsButtonFragment(boolean z2, String title, boolean z3, CardDetailsButtonAction action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(action, "action");
        this.isSwipe = z2;
        this.title = title;
        this.isEnabled = z3;
        this.action = action;
    }

    public static /* synthetic */ CardDetailsButtonFragment copy$default(CardDetailsButtonFragment cardDetailsButtonFragment, boolean z2, String str, boolean z3, CardDetailsButtonAction cardDetailsButtonAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = cardDetailsButtonFragment.isSwipe;
        }
        if ((i2 & 2) != 0) {
            str = cardDetailsButtonFragment.title;
        }
        if ((i2 & 4) != 0) {
            z3 = cardDetailsButtonFragment.isEnabled;
        }
        if ((i2 & 8) != 0) {
            cardDetailsButtonAction = cardDetailsButtonFragment.action;
        }
        return cardDetailsButtonFragment.copy(z2, str, z3, cardDetailsButtonAction);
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
    public final CardDetailsButtonAction getAction() {
        return this.action;
    }

    public final CardDetailsButtonFragment copy(boolean isSwipe, String title, boolean isEnabled, CardDetailsButtonAction action) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(action, "action");
        return new CardDetailsButtonFragment(isSwipe, title, isEnabled, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardDetailsButtonFragment)) {
            return false;
        }
        CardDetailsButtonFragment cardDetailsButtonFragment = (CardDetailsButtonFragment) other;
        return this.isSwipe == cardDetailsButtonFragment.isSwipe && Intrinsics.areEqual(this.title, cardDetailsButtonFragment.title) && this.isEnabled == cardDetailsButtonFragment.isEnabled && this.action == cardDetailsButtonFragment.action;
    }

    public final CardDetailsButtonAction getAction() {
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
        CardDetailsButtonAction cardDetailsButtonAction = this.action;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("CardDetailsButtonFragment(isSwipe=", ", title=", str, ", isEnabled=", z2);
        sbM.append(z3);
        sbM.append(", action=");
        sbM.append(cardDetailsButtonAction);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
