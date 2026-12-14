package com.amazon.rabbit.android.lasthundredyards.notes.brics.dialog;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.lasthundredyards.shared.notes.ui.DropPointHeaderRow;
import com.amazon.rabbit.android.lasthundredyards.shared.notes.ui.NotesInfoRow;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesDialogInteractor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/notes/brics/dialog/NotesViewState;", "", "<init>", "()V", "Loading", CommunicationMetricFailedReason.SUCCESS, "Lcom/amazon/rabbit/android/lasthundredyards/notes/brics/dialog/NotesViewState$Loading;", "Lcom/amazon/rabbit/android/lasthundredyards/notes/brics/dialog/NotesViewState$Success;", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class NotesViewState {

    /* JADX INFO: compiled from: NotesDialogInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/notes/brics/dialog/NotesViewState$Loading;", "Lcom/amazon/rabbit/android/lasthundredyards/notes/brics/dialog/NotesViewState;", "<init>", "()V", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends NotesViewState {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: NotesDialogInteractor.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/notes/brics/dialog/NotesViewState$Success;", "Lcom/amazon/rabbit/android/lasthundredyards/notes/brics/dialog/NotesViewState;", "packageNotesRows", "", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/NotesInfoRow;", "dropPointHeaderRow", "Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/DropPointHeaderRow;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/DropPointHeaderRow;)V", "getPackageNotesRows", "()Ljava/util/List;", "getDropPointHeaderRow", "()Lcom/amazon/rabbit/android/lasthundredyards/shared/notes/ui/DropPointHeaderRow;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends NotesViewState {
        private final DropPointHeaderRow dropPointHeaderRow;
        private final List<NotesInfoRow> packageNotesRows;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<NotesInfoRow> packageNotesRows, DropPointHeaderRow dropPointHeaderRow) {
            super(null);
            Intrinsics.checkNotNullParameter(packageNotesRows, "packageNotesRows");
            this.packageNotesRows = packageNotesRows;
            this.dropPointHeaderRow = dropPointHeaderRow;
        }

        public /* synthetic */ Success(List list, DropPointHeaderRow dropPointHeaderRow, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i2 & 2) != 0 ? null : dropPointHeaderRow);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, DropPointHeaderRow dropPointHeaderRow, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = success.packageNotesRows;
            }
            if ((i2 & 2) != 0) {
                dropPointHeaderRow = success.dropPointHeaderRow;
            }
            return success.copy(list, dropPointHeaderRow);
        }

        public final List<NotesInfoRow> component1() {
            return this.packageNotesRows;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DropPointHeaderRow getDropPointHeaderRow() {
            return this.dropPointHeaderRow;
        }

        public final Success copy(List<NotesInfoRow> packageNotesRows, DropPointHeaderRow dropPointHeaderRow) {
            Intrinsics.checkNotNullParameter(packageNotesRows, "packageNotesRows");
            return new Success(packageNotesRows, dropPointHeaderRow);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.packageNotesRows, success.packageNotesRows) && Intrinsics.areEqual(this.dropPointHeaderRow, success.dropPointHeaderRow);
        }

        public final DropPointHeaderRow getDropPointHeaderRow() {
            return this.dropPointHeaderRow;
        }

        public final List<NotesInfoRow> getPackageNotesRows() {
            return this.packageNotesRows;
        }

        public int hashCode() {
            int iHashCode = this.packageNotesRows.hashCode() * 31;
            DropPointHeaderRow dropPointHeaderRow = this.dropPointHeaderRow;
            return iHashCode + (dropPointHeaderRow == null ? 0 : dropPointHeaderRow.hashCode());
        }

        public String toString() {
            return "Success(packageNotesRows=" + this.packageNotesRows + ", dropPointHeaderRow=" + this.dropPointHeaderRow + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private NotesViewState() {
    }

    public /* synthetic */ NotesViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
