package com.amazon.rabbit.android.onroad.pickupalert;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupAlertSender.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertContent;", "", "<init>", "()V", "pickupAlertType", "Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertType;", "getPickupAlertType", "()Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertType;", "CubeOut", "Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertContent$CubeOut;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PickupAlertContent {

    /* JADX INFO: compiled from: PickupAlertSender.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertContent$CubeOut;", "Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertContent;", "taskIDs", "", "", ExecutionEventDaoConstants.COLUMN_RELEVANT_SCANNABLE_IDS, "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getTaskIDs", "()Ljava/util/List;", "getScannableIds", "pickupAlertType", "Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertType;", "getPickupAlertType", "()Lcom/amazon/rabbit/android/onroad/pickupalert/PickupAlertType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CubeOut extends PickupAlertContent {
        private final List<String> scannableIds;
        private final List<String> taskIDs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CubeOut(List<String> taskIDs, List<String> scannableIds) {
            super(null);
            Intrinsics.checkNotNullParameter(taskIDs, "taskIDs");
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            this.taskIDs = taskIDs;
            this.scannableIds = scannableIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CubeOut copy$default(CubeOut cubeOut, List list, List list2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = cubeOut.taskIDs;
            }
            if ((i2 & 2) != 0) {
                list2 = cubeOut.scannableIds;
            }
            return cubeOut.copy(list, list2);
        }

        public final List<String> component1() {
            return this.taskIDs;
        }

        public final List<String> component2() {
            return this.scannableIds;
        }

        public final CubeOut copy(List<String> taskIDs, List<String> scannableIds) {
            Intrinsics.checkNotNullParameter(taskIDs, "taskIDs");
            Intrinsics.checkNotNullParameter(scannableIds, "scannableIds");
            return new CubeOut(taskIDs, scannableIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CubeOut)) {
                return false;
            }
            CubeOut cubeOut = (CubeOut) other;
            return Intrinsics.areEqual(this.taskIDs, cubeOut.taskIDs) && Intrinsics.areEqual(this.scannableIds, cubeOut.scannableIds);
        }

        @Override // com.amazon.rabbit.android.onroad.pickupalert.PickupAlertContent
        public PickupAlertType getPickupAlertType() {
            return PickupAlertType.VEHICLE_CUBE_OUT;
        }

        public final List<String> getScannableIds() {
            return this.scannableIds;
        }

        public final List<String> getTaskIDs() {
            return this.taskIDs;
        }

        public int hashCode() {
            return this.scannableIds.hashCode() + (this.taskIDs.hashCode() * 31);
        }

        public String toString() {
            return CascadingMenuPopup$$ExternalSyntheticOutline0.m("CubeOut(taskIDs=", ", scannableIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.taskIDs, this.scannableIds);
        }
    }

    private PickupAlertContent() {
    }

    public /* synthetic */ PickupAlertContent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract PickupAlertType getPickupAlertType();
}
