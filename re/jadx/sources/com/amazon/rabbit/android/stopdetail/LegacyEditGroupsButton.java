package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/LegacyEditGroupsButton;", "Lcom/amazon/treeadapter/TreeNodeValue;", "buttonState", "Lcom/amazon/rabbit/android/stopdetail/LegacyEditGroupsButton$ButtonState;", "<init>", "(Lcom/amazon/rabbit/android/stopdetail/LegacyEditGroupsButton$ButtonState;)V", "getButtonState", "()Lcom/amazon/rabbit/android/stopdetail/LegacyEditGroupsButton$ButtonState;", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "", "toString", "", "ButtonState", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LegacyEditGroupsButton implements TreeNodeValue {
    private final ButtonState buttonState;

    /* JADX INFO: compiled from: PresentStopDetailViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/LegacyEditGroupsButton$ButtonState;", "", "<init>", "(Ljava/lang/String;I)V", "ADD", "EDIT", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ButtonState {
        ADD,
        EDIT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ButtonState> getEntries() {
            return $ENTRIES;
        }
    }

    public LegacyEditGroupsButton(ButtonState buttonState) {
        Intrinsics.checkNotNullParameter(buttonState, "buttonState");
        this.buttonState = buttonState;
    }

    public static /* synthetic */ LegacyEditGroupsButton copy$default(LegacyEditGroupsButton legacyEditGroupsButton, ButtonState buttonState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            buttonState = legacyEditGroupsButton.buttonState;
        }
        return legacyEditGroupsButton.copy(buttonState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ButtonState getButtonState() {
        return this.buttonState;
    }

    public final LegacyEditGroupsButton copy(ButtonState buttonState) {
        Intrinsics.checkNotNullParameter(buttonState, "buttonState");
        return new LegacyEditGroupsButton(buttonState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LegacyEditGroupsButton) && this.buttonState == ((LegacyEditGroupsButton) other).buttonState;
    }

    public final ButtonState getButtonState() {
        return this.buttonState;
    }

    public int hashCode() {
        return this.buttonState.hashCode();
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof LegacyEditGroupsButton;
    }

    public String toString() {
        return "LegacyEditGroupsButton(buttonState=" + this.buttonState + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
