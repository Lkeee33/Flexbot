package com.amazon.rabbit.android.stopdetail;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentStopDetailViewState.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/MultiSelectionCheckbox;", "Lcom/amazon/treeadapter/TreeNodeValue;", "state", "Lcom/amazon/rabbit/android/stopdetail/MultiSelectionCheckbox$MultiSelectionState;", "<init>", "(Lcom/amazon/rabbit/android/stopdetail/MultiSelectionCheckbox$MultiSelectionState;)V", "getState", "()Lcom/amazon/rabbit/android/stopdetail/MultiSelectionCheckbox$MultiSelectionState;", "isSameItemAs", "", "other", "", "component1", "copy", "equals", "hashCode", "", "toString", "", "MultiSelectionState", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MultiSelectionCheckbox implements TreeNodeValue {
    private final MultiSelectionState state;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'FILTERED_PARTIAL' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: PresentStopDetailViewState.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018j\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/MultiSelectionCheckbox$MultiSelectionState;", "", "labelResId", "", "checkboxEnabled", "", "checkboxState", "Lcom/amazon/rabbit/android/stopdetail/CheckBoxState;", "<init>", "(Ljava/lang/String;IIZLcom/amazon/rabbit/android/stopdetail/CheckBoxState;)V", "getLabelResId", "()I", "getCheckboxEnabled", "()Z", "getCheckboxState", "()Lcom/amazon/rabbit/android/stopdetail/CheckBoxState;", "FILTERED_PARTIAL", "FILTERED_ALL_SELECTED", "FILTERED_ALL_DESELECTED", "UNFILTERED_PARTIAL", "UNFILTERED_ALL_SELECTED", "UNFILTERED_ALL_DESELECTED", "nextState", "getNextState", "()Lcom/amazon/rabbit/android/stopdetail/MultiSelectionCheckbox$MultiSelectionState;", "Companion", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MultiSelectionState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MultiSelectionState[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final MultiSelectionState FILTERED_ALL_DESELECTED;
        public static final MultiSelectionState FILTERED_ALL_SELECTED;
        public static final MultiSelectionState FILTERED_PARTIAL;
        public static final MultiSelectionState UNFILTERED_ALL_DESELECTED;
        public static final MultiSelectionState UNFILTERED_ALL_SELECTED;
        public static final MultiSelectionState UNFILTERED_PARTIAL;
        private final boolean checkboxEnabled;
        private final CheckBoxState checkboxState;
        private final int labelResId;

        /* JADX INFO: compiled from: PresentStopDetailViewState.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/MultiSelectionCheckbox$MultiSelectionState$Companion;", "", "<init>", "()V", "getState", "Lcom/amazon/rabbit/android/stopdetail/MultiSelectionCheckbox$MultiSelectionState;", "areAllSubstopsEligible", "", "areAllEligibleSubstopsSelected", "isAnySubstopSelected", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final MultiSelectionState getState(boolean areAllSubstopsEligible, boolean areAllEligibleSubstopsSelected, boolean isAnySubstopSelected) {
                if (areAllSubstopsEligible) {
                    if (isAnySubstopSelected) {
                        return areAllEligibleSubstopsSelected ? MultiSelectionState.UNFILTERED_ALL_SELECTED : MultiSelectionState.UNFILTERED_PARTIAL;
                    }
                    return MultiSelectionState.UNFILTERED_ALL_DESELECTED;
                }
                if (isAnySubstopSelected) {
                    return areAllEligibleSubstopsSelected ? MultiSelectionState.FILTERED_ALL_SELECTED : MultiSelectionState.FILTERED_PARTIAL;
                }
                return MultiSelectionState.FILTERED_ALL_DESELECTED;
            }
        }

        /* JADX INFO: compiled from: PresentStopDetailViewState.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MultiSelectionState.values().length];
                try {
                    iArr[MultiSelectionState.FILTERED_PARTIAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MultiSelectionState.FILTERED_ALL_SELECTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MultiSelectionState.FILTERED_ALL_DESELECTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MultiSelectionState.UNFILTERED_PARTIAL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[MultiSelectionState.UNFILTERED_ALL_SELECTED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[MultiSelectionState.UNFILTERED_ALL_DESELECTED.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ MultiSelectionState[] $values() {
            return new MultiSelectionState[]{FILTERED_PARTIAL, FILTERED_ALL_SELECTED, FILTERED_ALL_DESELECTED, UNFILTERED_PARTIAL, UNFILTERED_ALL_SELECTED, UNFILTERED_ALL_DESELECTED};
        }

        static {
            int i2 = R.string.stop_detail_select_all_eligible_locations;
            CheckBoxState checkBoxState = CheckBoxState.INDETERMINATE;
            FILTERED_PARTIAL = new MultiSelectionState("FILTERED_PARTIAL", 0, i2, true, checkBoxState);
            int i3 = R.string.stop_detail_select_all_eligible_locations;
            CheckBoxState checkBoxState2 = CheckBoxState.CHECKED;
            FILTERED_ALL_SELECTED = new MultiSelectionState("FILTERED_ALL_SELECTED", 1, i3, true, checkBoxState2);
            int i4 = R.string.stop_detail_select_a_location;
            CheckBoxState checkBoxState3 = CheckBoxState.UNCHECKED;
            FILTERED_ALL_DESELECTED = new MultiSelectionState("FILTERED_ALL_DESELECTED", 2, i4, false, checkBoxState3);
            UNFILTERED_PARTIAL = new MultiSelectionState("UNFILTERED_PARTIAL", 3, R.string.stop_detail_select_all_locations, true, checkBoxState);
            UNFILTERED_ALL_SELECTED = new MultiSelectionState("UNFILTERED_ALL_SELECTED", 4, R.string.stop_detail_select_all_locations, true, checkBoxState2);
            UNFILTERED_ALL_DESELECTED = new MultiSelectionState("UNFILTERED_ALL_DESELECTED", 5, R.string.stop_detail_select_all_locations, true, checkBoxState3);
            MultiSelectionState[] multiSelectionStateArr$values = $values();
            $VALUES = multiSelectionStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(multiSelectionStateArr$values);
            INSTANCE = new Companion(null);
        }

        private MultiSelectionState(String str, int i2, int i3, boolean z2, CheckBoxState checkBoxState) {
            super(str, i2);
            this.labelResId = i3;
            this.checkboxEnabled = z2;
            this.checkboxState = checkBoxState;
        }

        public static EnumEntries<MultiSelectionState> getEntries() {
            return $ENTRIES;
        }

        public static MultiSelectionState valueOf(String str) {
            return (MultiSelectionState) Enum.valueOf(MultiSelectionState.class, str);
        }

        public static MultiSelectionState[] values() {
            return (MultiSelectionState[]) $VALUES.clone();
        }

        public final boolean getCheckboxEnabled() {
            return this.checkboxEnabled;
        }

        public final CheckBoxState getCheckboxState() {
            return this.checkboxState;
        }

        public final int getLabelResId() {
            return this.labelResId;
        }

        public final MultiSelectionState getNextState() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return FILTERED_ALL_SELECTED;
                case 2:
                    return FILTERED_ALL_DESELECTED;
                case 3:
                    return FILTERED_ALL_DESELECTED;
                case 4:
                    return UNFILTERED_ALL_SELECTED;
                case 5:
                    return UNFILTERED_ALL_DESELECTED;
                case 6:
                    return UNFILTERED_ALL_SELECTED;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public MultiSelectionCheckbox(MultiSelectionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
    }

    public static /* synthetic */ MultiSelectionCheckbox copy$default(MultiSelectionCheckbox multiSelectionCheckbox, MultiSelectionState multiSelectionState, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            multiSelectionState = multiSelectionCheckbox.state;
        }
        return multiSelectionCheckbox.copy(multiSelectionState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MultiSelectionState getState() {
        return this.state;
    }

    public final MultiSelectionCheckbox copy(MultiSelectionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new MultiSelectionCheckbox(state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MultiSelectionCheckbox) && this.state == ((MultiSelectionCheckbox) other).state;
    }

    public final MultiSelectionState getState() {
        return this.state;
    }

    public int hashCode() {
        return this.state.hashCode();
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof MultiSelectionCheckbox;
    }

    public String toString() {
        return "MultiSelectionCheckbox(state=" + this.state + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
