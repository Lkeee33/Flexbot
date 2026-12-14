package com.amazon.rabbit.android.onroad.presentation.selectcheckboxes;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectCheckboxesInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState;", "", "<init>", "()V", "Idle", "RenderCheckboxRows", "SelectAllMode", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState$Idle;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState$RenderCheckboxRows;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectCheckboxesViewState {

    /* JADX INFO: compiled from: SelectCheckboxesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState$Idle;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends SelectCheckboxesViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SelectCheckboxesInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState$RenderCheckboxRows;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState;", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "selectAllMode", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState$SelectAllMode;", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState$SelectAllMode;)V", "getRootNode$RabbitAndroidOnRoad_release", "()Lcom/amazon/treeadapter/TreeNode;", "getSelectAllMode$RabbitAndroidOnRoad_release", "()Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState$SelectAllMode;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RenderCheckboxRows extends SelectCheckboxesViewState {
        private final TreeNode rootNode;
        private final SelectAllMode selectAllMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RenderCheckboxRows(TreeNode rootNode, SelectAllMode selectAllMode) {
            super(null);
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(selectAllMode, "selectAllMode");
            this.rootNode = rootNode;
            this.selectAllMode = selectAllMode;
        }

        public static /* synthetic */ RenderCheckboxRows copy$default(RenderCheckboxRows renderCheckboxRows, TreeNode treeNode, SelectAllMode selectAllMode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = renderCheckboxRows.rootNode;
            }
            if ((i2 & 2) != 0) {
                selectAllMode = renderCheckboxRows.selectAllMode;
            }
            return renderCheckboxRows.copy(treeNode, selectAllMode);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
        public final SelectAllMode getSelectAllMode() {
            return this.selectAllMode;
        }

        public final RenderCheckboxRows copy(TreeNode rootNode, SelectAllMode selectAllMode) {
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(selectAllMode, "selectAllMode");
            return new RenderCheckboxRows(rootNode, selectAllMode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RenderCheckboxRows)) {
                return false;
            }
            RenderCheckboxRows renderCheckboxRows = (RenderCheckboxRows) other;
            return Intrinsics.areEqual(this.rootNode, renderCheckboxRows.rootNode) && this.selectAllMode == renderCheckboxRows.selectAllMode;
        }

        public final TreeNode getRootNode$RabbitAndroidOnRoad_release() {
            return this.rootNode;
        }

        public final SelectAllMode getSelectAllMode$RabbitAndroidOnRoad_release() {
            return this.selectAllMode;
        }

        public int hashCode() {
            return this.selectAllMode.hashCode() + (this.rootNode.hashCode() * 31);
        }

        public String toString() {
            return "RenderCheckboxRows(rootNode=" + this.rootNode + ", selectAllMode=" + this.selectAllMode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SelectCheckboxesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesViewState$SelectAllMode;", "", "<init>", "(Ljava/lang/String;I)V", "SELECT", "DESELECT", "HIDDEN", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum SelectAllMode {
        SELECT,
        DESELECT,
        HIDDEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SelectAllMode> getEntries() {
            return $ENTRIES;
        }
    }

    private SelectCheckboxesViewState() {
    }

    public /* synthetic */ SelectCheckboxesViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
