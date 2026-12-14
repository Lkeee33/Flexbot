package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OverviewContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand;", "", "<init>", "()V", "InitializeNaviDialog", "AttachNaviDialog", "UserProceed", "ReloadTitle", "DetachNaviDialog", "SkipOverView", "ShowScanFailureModal", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$InitializeNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$ReloadTitle;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$ShowScanFailureModal;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$SkipOverView;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$UserProceed;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OverviewCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachNaviDialog extends OverviewCommand {
        public static final int $stable = 0;
        public static final AttachNaviDialog INSTANCE = new AttachNaviDialog();

        private AttachNaviDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachNaviDialog extends OverviewCommand {
        public static final int $stable = 0;
        public static final DetachNaviDialog INSTANCE = new DetachNaviDialog();

        private DetachNaviDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$InitializeNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InitializeNaviDialog extends OverviewCommand {
        public static final int $stable = 0;
        public static final InitializeNaviDialog INSTANCE = new InitializeNaviDialog();

        private InitializeNaviDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$ReloadTitle;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReloadTitle extends OverviewCommand {
        public static final int $stable = 0;
        public static final ReloadTitle INSTANCE = new ReloadTitle();

        private ReloadTitle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$ShowScanFailureModal;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowScanFailureModal extends OverviewCommand {
        public static final int $stable = 0;
        public static final ShowScanFailureModal INSTANCE = new ShowScanFailureModal();

        private ShowScanFailureModal() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowScanFailureModal);
        }

        public int hashCode() {
            return -47091848;
        }

        public String toString() {
            return "ShowScanFailureModal";
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$SkipOverView;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SkipOverView extends OverviewCommand {
        public static final int $stable = 0;
        public static final SkipOverView INSTANCE = new SkipOverView();

        private SkipOverView() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SkipOverView);
        }

        public int hashCode() {
            return -1957803213;
        }

        public String toString() {
            return "SkipOverView";
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand$UserProceed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UserProceed extends OverviewCommand {
        public static final int $stable = 0;
        public static final UserProceed INSTANCE = new UserProceed();

        private UserProceed() {
            super(null);
        }
    }

    private OverviewCommand() {
    }

    public /* synthetic */ OverviewCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
