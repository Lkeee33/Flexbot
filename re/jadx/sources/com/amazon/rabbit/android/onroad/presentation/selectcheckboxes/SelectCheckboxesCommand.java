package com.amazon.rabbit.android.onroad.presentation.selectcheckboxes;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectCheckboxesInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesCommand;", "", "<init>", "()V", "NotifyRowSelected", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesCommand$NotifyRowSelected;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SelectCheckboxesCommand {

    /* JADX INFO: compiled from: SelectCheckboxesInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ#\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesCommand$NotifyRowSelected;", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesCommand;", "id", "", "selectedIds", "", "<init>", "(Ljava/lang/String;Ljava/util/Set;)V", "getId$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getSelectedIds$RabbitAndroidOnRoad_release", "()Ljava/util/Set;", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NotifyRowSelected extends SelectCheckboxesCommand {
        private final String id;
        private final Set<String> selectedIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotifyRowSelected(String id, Set<String> selectedIds) {
            super(null);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
            this.id = id;
            this.selectedIds = selectedIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NotifyRowSelected copy$default(NotifyRowSelected notifyRowSelected, String str, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = notifyRowSelected.id;
            }
            if ((i2 & 2) != 0) {
                set = notifyRowSelected.selectedIds;
            }
            return notifyRowSelected.copy(str, set);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Set<String> component2$RabbitAndroidOnRoad_release() {
            return this.selectedIds;
        }

        public final NotifyRowSelected copy(String id, Set<String> selectedIds) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(selectedIds, "selectedIds");
            return new NotifyRowSelected(id, selectedIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotifyRowSelected)) {
                return false;
            }
            NotifyRowSelected notifyRowSelected = (NotifyRowSelected) other;
            return Intrinsics.areEqual(this.id, notifyRowSelected.id) && Intrinsics.areEqual(this.selectedIds, notifyRowSelected.selectedIds);
        }

        public final String getId$RabbitAndroidOnRoad_release() {
            return this.id;
        }

        public final Set<String> getSelectedIds$RabbitAndroidOnRoad_release() {
            return this.selectedIds;
        }

        public int hashCode() {
            return this.selectedIds.hashCode() + (this.id.hashCode() * 31);
        }

        public String toString() {
            return "NotifyRowSelected(id=" + this.id + ", selectedIds=" + this.selectedIds + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private SelectCheckboxesCommand() {
    }

    public /* synthetic */ SelectCheckboxesCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
