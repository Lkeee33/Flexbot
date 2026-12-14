package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent;", "", "<init>", "()V", "ViewInitialized", "ViewResumed", "ScanButtonClicked", "NaviDialogConfirmed", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent$ScanButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent$ViewInitialized;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent$ViewResumed;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanVINOverviewEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NaviDialogConfirmed extends ScanVINOverviewEvent {
        public static final int $stable = 0;
        public static final NaviDialogConfirmed INSTANCE = new NaviDialogConfirmed();

        private NaviDialogConfirmed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NaviDialogConfirmed);
        }

        public int hashCode() {
            return 2079104503;
        }

        public String toString() {
            return "NaviDialogConfirmed";
        }
    }

    /* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent$ScanButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScanButtonClicked extends ScanVINOverviewEvent {
        public static final int $stable = 0;
        public static final ScanButtonClicked INSTANCE = new ScanButtonClicked();

        private ScanButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ScanButtonClicked);
        }

        public int hashCode() {
            return -1657817570;
        }

        public String toString() {
            return "ScanButtonClicked";
        }
    }

    /* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent$ViewInitialized;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ViewInitialized extends ScanVINOverviewEvent {
        public static final int $stable = 0;
        public static final ViewInitialized INSTANCE = new ViewInitialized();

        private ViewInitialized() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ViewInitialized);
        }

        public int hashCode() {
            return -1346098827;
        }

        public String toString() {
            return "ViewInitialized";
        }
    }

    /* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent$ViewResumed;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ViewResumed extends ScanVINOverviewEvent {
        public static final int $stable = 0;
        public static final ViewResumed INSTANCE = new ViewResumed();

        private ViewResumed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ViewResumed);
        }

        public int hashCode() {
            return -1849280264;
        }

        public String toString() {
            return "ViewResumed";
        }
    }

    private ScanVINOverviewEvent() {
    }

    public /* synthetic */ ScanVINOverviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
