package com.amazon.rabbit.android.onroad.presentation.selectcheckboxes;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectCheckboxesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\nJ\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxesContract;", "", "rows", "", "Lcom/amazon/rabbit/android/onroad/presentation/selectcheckboxes/SelectCheckboxRow;", "<init>", "(Ljava/util/List;)V", "getRows$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectCheckboxesContract {
    private final List<SelectCheckboxRow> rows;

    /* JADX WARN: Multi-variable type inference failed */
    public SelectCheckboxesContract(List<? extends SelectCheckboxRow> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        this.rows = rows;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectCheckboxesContract copy$default(SelectCheckboxesContract selectCheckboxesContract, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = selectCheckboxesContract.rows;
        }
        return selectCheckboxesContract.copy(list);
    }

    public final List<SelectCheckboxRow> component1$RabbitAndroidOnRoad_release() {
        return this.rows;
    }

    public final SelectCheckboxesContract copy(List<? extends SelectCheckboxRow> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        return new SelectCheckboxesContract(rows);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SelectCheckboxesContract) && Intrinsics.areEqual(this.rows, ((SelectCheckboxesContract) other).rows);
    }

    public final List<SelectCheckboxRow> getRows$RabbitAndroidOnRoad_release() {
        return this.rows;
    }

    public int hashCode() {
        return this.rows.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("SelectCheckboxesContract(rows=", CrashDetailKeys.CLOSED_PARENTHESIS, this.rows);
    }
}
