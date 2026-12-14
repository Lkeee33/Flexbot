package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/ToggleSelectionsButton;", "Lcom/amazon/treeadapter/TreeNodeValue;", "toggleState", "Lcom/amazon/rabbit/android/stopdetail/ToggleSelectionsButton$ToggleState;", "<init>", "(Lcom/amazon/rabbit/android/stopdetail/ToggleSelectionsButton$ToggleState;)V", "getToggleState", "()Lcom/amazon/rabbit/android/stopdetail/ToggleSelectionsButton$ToggleState;", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "", "toString", "", "ToggleState", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ToggleSelectionsButton implements TreeNodeValue {
    private final ToggleState toggleState;

    /* JADX INFO: compiled from: PresentStopDetailViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/ToggleSelectionsButton$ToggleState;", "", "<init>", "(Ljava/lang/String;I)V", "SELECT_ALL", "DESELECT_ALL", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ToggleState {
        SELECT_ALL,
        DESELECT_ALL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ToggleState> getEntries() {
            return $ENTRIES;
        }
    }

    public ToggleSelectionsButton(ToggleState toggleState) {
        Intrinsics.checkNotNullParameter(toggleState, "toggleState");
        this.toggleState = toggleState;
    }

    public static /* synthetic */ ToggleSelectionsButton copy$default(ToggleSelectionsButton toggleSelectionsButton, ToggleState toggleState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            toggleState = toggleSelectionsButton.toggleState;
        }
        return toggleSelectionsButton.copy(toggleState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ToggleState getToggleState() {
        return this.toggleState;
    }

    public final ToggleSelectionsButton copy(ToggleState toggleState) {
        Intrinsics.checkNotNullParameter(toggleState, "toggleState");
        return new ToggleSelectionsButton(toggleState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ToggleSelectionsButton) && this.toggleState == ((ToggleSelectionsButton) other).toggleState;
    }

    public final ToggleState getToggleState() {
        return this.toggleState;
    }

    public int hashCode() {
        return this.toggleState.hashCode();
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof ToggleSelectionsButton;
    }

    public String toString() {
        return "ToggleSelectionsButton(toggleState=" + this.toggleState + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
