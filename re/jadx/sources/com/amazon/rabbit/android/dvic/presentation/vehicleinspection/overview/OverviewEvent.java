package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OverviewContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent;", "", "<init>", "()V", "ViewInitialized", "ShowScanFailureModal", "AttachNaviDialog", "Proceed", "SkipOverView", "ReloadForOffline", "NaviDialogConfirmed", "ReturnFromNext", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$Proceed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$ReloadForOffline;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$ReturnFromNext;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$ShowScanFailureModal;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$SkipOverView;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$ViewInitialized;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class OverviewEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachNaviDialog extends OverviewEvent {
        public static final int $stable = 0;
        public static final AttachNaviDialog INSTANCE = new AttachNaviDialog();

        private AttachNaviDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AttachNaviDialog);
        }

        public int hashCode() {
            return -762471233;
        }

        public String toString() {
            return "AttachNaviDialog";
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NaviDialogConfirmed extends OverviewEvent {
        public static final int $stable = 0;
        public static final NaviDialogConfirmed INSTANCE = new NaviDialogConfirmed();

        private NaviDialogConfirmed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$Proceed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Proceed extends OverviewEvent {
        public static final int $stable = 0;
        public static final Proceed INSTANCE = new Proceed();

        private Proceed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$ReloadForOffline;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReloadForOffline extends OverviewEvent {
        public static final int $stable = 0;
        public static final ReloadForOffline INSTANCE = new ReloadForOffline();

        private ReloadForOffline() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$ReturnFromNext;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ReturnFromNext extends OverviewEvent {
        public static final int $stable = 0;
        public static final ReturnFromNext INSTANCE = new ReturnFromNext();

        private ReturnFromNext() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$ShowScanFailureModal;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowScanFailureModal extends OverviewEvent {
        public static final int $stable = 0;
        public static final ShowScanFailureModal INSTANCE = new ShowScanFailureModal();

        private ShowScanFailureModal() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowScanFailureModal);
        }

        public int hashCode() {
            return 1667611017;
        }

        public String toString() {
            return "ShowScanFailureModal";
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$SkipOverView;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SkipOverView extends OverviewEvent {
        public static final int $stable = 0;
        public static final SkipOverView INSTANCE = new SkipOverView();

        private SkipOverView() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SkipOverView);
        }

        public int hashCode() {
            return -1173211580;
        }

        public String toString() {
            return "SkipOverView";
        }
    }

    /* JADX INFO: compiled from: OverviewContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent$ViewInitialized;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/overview/OverviewEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewInitialized extends OverviewEvent {
        public static final int $stable = 0;
        public static final ViewInitialized INSTANCE = new ViewInitialized();

        private ViewInitialized() {
            super(null);
        }
    }

    private OverviewEvent() {
    }

    public /* synthetic */ OverviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
