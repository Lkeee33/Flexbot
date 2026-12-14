package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.forms;

import a.L$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormSelectionOption;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.constants.WasteFormSelectionResource;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteFormCondition.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/forms/WasteFormConditionSelection;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/forms/WasteFormCondition;", "selection", "", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/constants/WasteFormSelectionOption;", "<init>", "(Ljava/util/Set;)V", "getSelection", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteFormConditionSelection extends WasteFormCondition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final WasteFormConditionSelection SELECTION_NO;
    private static final WasteFormConditionSelection SELECTION_OTHER;
    private static final WasteFormConditionSelection SELECTION_YES;
    private final Set<WasteFormSelectionOption> selection;

    /* JADX INFO: compiled from: WasteFormCondition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/forms/WasteFormConditionSelection$Companion;", "", "<init>", "()V", "SELECTION_YES", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/forms/WasteFormConditionSelection;", "getSELECTION_YES", "()Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/util/wasteform/forms/WasteFormConditionSelection;", "SELECTION_NO", "getSELECTION_NO", "SELECTION_OTHER", "getSELECTION_OTHER", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WasteFormConditionSelection getSELECTION_NO() {
            return WasteFormConditionSelection.SELECTION_NO;
        }

        public final WasteFormConditionSelection getSELECTION_OTHER() {
            return WasteFormConditionSelection.SELECTION_OTHER;
        }

        public final WasteFormConditionSelection getSELECTION_YES() {
            return WasteFormConditionSelection.SELECTION_YES;
        }
    }

    static {
        WasteFormSelectionResource.Companion companion = WasteFormSelectionResource.INSTANCE;
        SELECTION_YES = new WasteFormConditionSelection(SetsKt__SetsJVMKt.setOf(companion.getYES()));
        SELECTION_NO = new WasteFormConditionSelection(SetsKt__SetsJVMKt.setOf(companion.getNO()));
        SELECTION_OTHER = new WasteFormConditionSelection(SetsKt__SetsJVMKt.setOf(companion.getOTHER()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WasteFormConditionSelection(Set<? extends WasteFormSelectionOption> selection) {
        super(null);
        Intrinsics.checkNotNullParameter(selection, "selection");
        this.selection = selection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WasteFormConditionSelection copy$default(WasteFormConditionSelection wasteFormConditionSelection, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = wasteFormConditionSelection.selection;
        }
        return wasteFormConditionSelection.copy(set);
    }

    public final Set<WasteFormSelectionOption> component1() {
        return this.selection;
    }

    public final WasteFormConditionSelection copy(Set<? extends WasteFormSelectionOption> selection) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        return new WasteFormConditionSelection(selection);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WasteFormConditionSelection) && Intrinsics.areEqual(this.selection, ((WasteFormConditionSelection) other).selection);
    }

    public final Set<WasteFormSelectionOption> getSelection() {
        return this.selection;
    }

    public int hashCode() {
        return this.selection.hashCode();
    }

    public String toString() {
        return L$$ExternalSyntheticOutline0.m("WasteFormConditionSelection(selection=", CrashDetailKeys.CLOSED_PARENTHESIS, this.selection);
    }
}
