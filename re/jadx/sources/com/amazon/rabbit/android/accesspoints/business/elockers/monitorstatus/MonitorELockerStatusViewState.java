package com.amazon.rabbit.android.accesspoints.business.elockers.monitorstatus;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState;", "", "<init>", "()V", "UpdateStatus", "DismissDisconnectedDialog", "Hide", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState$DismissDisconnectedDialog;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState$Hide;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState$UpdateStatus;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MonitorELockerStatusViewState {

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState$DismissDisconnectedDialog;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DismissDisconnectedDialog extends MonitorELockerStatusViewState {
        public static final DismissDisconnectedDialog INSTANCE = new DismissDisconnectedDialog();

        private DismissDisconnectedDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState$Hide;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Hide extends MonitorELockerStatusViewState {
        public static final Hide INSTANCE = new Hide();

        private Hide() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MonitorELockerStatusInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState$UpdateStatus;", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerStatusViewState;", "bannerRes", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerBannerResources;", "dialogRes", "Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerDialogResources;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerBannerResources;Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerDialogResources;)V", "getBannerRes", "()Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerBannerResources;", "getDialogRes", "()Lcom/amazon/rabbit/android/accesspoints/business/elockers/monitorstatus/MonitorELockerDialogResources;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateStatus extends MonitorELockerStatusViewState {
        private final MonitorELockerBannerResources bannerRes;
        private final MonitorELockerDialogResources dialogRes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateStatus(MonitorELockerBannerResources bannerRes, MonitorELockerDialogResources monitorELockerDialogResources) {
            super(null);
            Intrinsics.checkNotNullParameter(bannerRes, "bannerRes");
            this.bannerRes = bannerRes;
            this.dialogRes = monitorELockerDialogResources;
        }

        public /* synthetic */ UpdateStatus(MonitorELockerBannerResources monitorELockerBannerResources, MonitorELockerDialogResources monitorELockerDialogResources, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(monitorELockerBannerResources, (i2 & 2) != 0 ? null : monitorELockerDialogResources);
        }

        public static /* synthetic */ UpdateStatus copy$default(UpdateStatus updateStatus, MonitorELockerBannerResources monitorELockerBannerResources, MonitorELockerDialogResources monitorELockerDialogResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                monitorELockerBannerResources = updateStatus.bannerRes;
            }
            if ((i2 & 2) != 0) {
                monitorELockerDialogResources = updateStatus.dialogRes;
            }
            return updateStatus.copy(monitorELockerBannerResources, monitorELockerDialogResources);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MonitorELockerBannerResources getBannerRes() {
            return this.bannerRes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MonitorELockerDialogResources getDialogRes() {
            return this.dialogRes;
        }

        public final UpdateStatus copy(MonitorELockerBannerResources bannerRes, MonitorELockerDialogResources dialogRes) {
            Intrinsics.checkNotNullParameter(bannerRes, "bannerRes");
            return new UpdateStatus(bannerRes, dialogRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateStatus)) {
                return false;
            }
            UpdateStatus updateStatus = (UpdateStatus) other;
            return Intrinsics.areEqual(this.bannerRes, updateStatus.bannerRes) && Intrinsics.areEqual(this.dialogRes, updateStatus.dialogRes);
        }

        public final MonitorELockerBannerResources getBannerRes() {
            return this.bannerRes;
        }

        public final MonitorELockerDialogResources getDialogRes() {
            return this.dialogRes;
        }

        public int hashCode() {
            int iHashCode = this.bannerRes.hashCode() * 31;
            MonitorELockerDialogResources monitorELockerDialogResources = this.dialogRes;
            return iHashCode + (monitorELockerDialogResources == null ? 0 : monitorELockerDialogResources.hashCode());
        }

        public String toString() {
            return "UpdateStatus(bannerRes=" + this.bannerRes + ", dialogRes=" + this.dialogRes + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private MonitorELockerStatusViewState() {
    }

    public /* synthetic */ MonitorELockerStatusViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
