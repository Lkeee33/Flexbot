package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand;", "", "<init>", "()V", "InitializeNaviDialog", "AttachNaviDialog", "Complete", "DetachNaviDialog", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand$Complete;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand$InitializeNaviDialog;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanVINOverviewCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand$AttachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachNaviDialog extends ScanVINOverviewCommand {
        public static final int $stable = 0;
        public static final AttachNaviDialog INSTANCE = new AttachNaviDialog();

        private AttachNaviDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof AttachNaviDialog);
        }

        public int hashCode() {
            return 2062961884;
        }

        public String toString() {
            return "AttachNaviDialog";
        }
    }

    /* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand$Complete;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ScanVINOverviewCommand {
        public static final int $stable = 0;
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Complete);
        }

        public int hashCode() {
            return -904221086;
        }

        public String toString() {
            return "Complete";
        }
    }

    /* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DetachNaviDialog extends ScanVINOverviewCommand {
        public static final int $stable = 0;
        public static final DetachNaviDialog INSTANCE = new DetachNaviDialog();

        private DetachNaviDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DetachNaviDialog);
        }

        public int hashCode() {
            return -607081302;
        }

        public String toString() {
            return "DetachNaviDialog";
        }
    }

    /* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand$InitializeNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewCommand;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitializeNaviDialog extends ScanVINOverviewCommand {
        public static final int $stable = 0;
        public static final InitializeNaviDialog INSTANCE = new InitializeNaviDialog();

        private InitializeNaviDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InitializeNaviDialog);
        }

        public int hashCode() {
            return 1385368551;
        }

        public String toString() {
            return "InitializeNaviDialog";
        }
    }

    private ScanVINOverviewCommand() {
    }

    public /* synthetic */ ScanVINOverviewCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
