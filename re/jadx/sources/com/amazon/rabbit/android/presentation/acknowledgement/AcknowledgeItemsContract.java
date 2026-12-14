package com.amazon.rabbit.android.presentation.acknowledgement;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.platform.tasks.TaskListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcknowledgeItemsContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b\u0014J\u000e\u0010\u0015\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u0016J-\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsContract;", "", "rows", "", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemRow;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "acknowledgeItemsResources", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsResources;", "<init>", "(Ljava/util/List;Lcom/amazon/rabbit/platform/tasks/TaskListener;Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsResources;)V", "getRows$app_StandaloneDefaultPermProdRelease", "()Ljava/util/List;", "getTaskListener$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/platform/tasks/TaskListener;", "getAcknowledgeItemsResources$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsResources;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AcknowledgeItemsContract {
    public static final int $stable = 8;
    private final AcknowledgeItemsResources acknowledgeItemsResources;
    private final List<AcknowledgeItemRow> rows;
    private final TaskListener taskListener;

    /* JADX WARN: Multi-variable type inference failed */
    public AcknowledgeItemsContract(List<? extends AcknowledgeItemRow> rows, TaskListener taskListener, AcknowledgeItemsResources acknowledgeItemsResources) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        Intrinsics.checkNotNullParameter(acknowledgeItemsResources, "acknowledgeItemsResources");
        this.rows = rows;
        this.taskListener = taskListener;
        this.acknowledgeItemsResources = acknowledgeItemsResources;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcknowledgeItemsContract copy$default(AcknowledgeItemsContract acknowledgeItemsContract, List list, TaskListener taskListener, AcknowledgeItemsResources acknowledgeItemsResources, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = acknowledgeItemsContract.rows;
        }
        if ((i2 & 2) != 0) {
            taskListener = acknowledgeItemsContract.taskListener;
        }
        if ((i2 & 4) != 0) {
            acknowledgeItemsResources = acknowledgeItemsContract.acknowledgeItemsResources;
        }
        return acknowledgeItemsContract.copy(list, taskListener, acknowledgeItemsResources);
    }

    public final List<AcknowledgeItemRow> component1$app_StandaloneDefaultPermProdRelease() {
        return this.rows;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final TaskListener getTaskListener() {
        return this.taskListener;
    }

    /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final AcknowledgeItemsResources getAcknowledgeItemsResources() {
        return this.acknowledgeItemsResources;
    }

    public final AcknowledgeItemsContract copy(List<? extends AcknowledgeItemRow> rows, TaskListener taskListener, AcknowledgeItemsResources acknowledgeItemsResources) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(taskListener, "taskListener");
        Intrinsics.checkNotNullParameter(acknowledgeItemsResources, "acknowledgeItemsResources");
        return new AcknowledgeItemsContract(rows, taskListener, acknowledgeItemsResources);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcknowledgeItemsContract)) {
            return false;
        }
        AcknowledgeItemsContract acknowledgeItemsContract = (AcknowledgeItemsContract) other;
        return Intrinsics.areEqual(this.rows, acknowledgeItemsContract.rows) && Intrinsics.areEqual(this.taskListener, acknowledgeItemsContract.taskListener) && Intrinsics.areEqual(this.acknowledgeItemsResources, acknowledgeItemsContract.acknowledgeItemsResources);
    }

    public final AcknowledgeItemsResources getAcknowledgeItemsResources$app_StandaloneDefaultPermProdRelease() {
        return this.acknowledgeItemsResources;
    }

    public final List<AcknowledgeItemRow> getRows$app_StandaloneDefaultPermProdRelease() {
        return this.rows;
    }

    public final TaskListener getTaskListener$app_StandaloneDefaultPermProdRelease() {
        return this.taskListener;
    }

    public int hashCode() {
        return this.acknowledgeItemsResources.hashCode() + ((this.taskListener.hashCode() + (this.rows.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "AcknowledgeItemsContract(rows=" + this.rows + ", taskListener=" + this.taskListener + ", acknowledgeItemsResources=" + this.acknowledgeItemsResources + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
