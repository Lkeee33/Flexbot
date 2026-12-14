package com.amazon.rabbit.android.dvic.presentation.vehicleinspection.aviavailable;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.business.avi.utils.ScanStateAVI;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AviAvailableContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent;", "", "<init>", "()V", "BackPressed", "StartManualInspection", "ReloadView", "OnBind", "NaviDialogConfirmed", "RestartInspection", "TransitionState", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$BackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$OnBind;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$ReloadView;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$RestartInspection;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$StartManualInspection;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$TransitionState;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AviAvailableEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$BackPressed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BackPressed extends AviAvailableEvent {
        public static final int $stable = 0;
        public static final BackPressed INSTANCE = new BackPressed();

        private BackPressed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BackPressed);
        }

        public int hashCode() {
            return -1075789617;
        }

        public String toString() {
            return "BackPressed";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NaviDialogConfirmed extends AviAvailableEvent {
        public static final int $stable = 0;
        public static final NaviDialogConfirmed INSTANCE = new NaviDialogConfirmed();

        private NaviDialogConfirmed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NaviDialogConfirmed);
        }

        public int hashCode() {
            return -826850811;
        }

        public String toString() {
            return "NaviDialogConfirmed";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$OnBind;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnBind extends AviAvailableEvent {
        public static final int $stable = 0;
        public static final OnBind INSTANCE = new OnBind();

        private OnBind() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnBind);
        }

        public int hashCode() {
            return 1891970728;
        }

        public String toString() {
            return "OnBind";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$ReloadView;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReloadView extends AviAvailableEvent {
        public static final int $stable = 0;
        public static final ReloadView INSTANCE = new ReloadView();

        private ReloadView() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ReloadView);
        }

        public int hashCode() {
            return -259885622;
        }

        public String toString() {
            return "ReloadView";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$RestartInspection;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RestartInspection extends AviAvailableEvent {
        public static final int $stable = 0;
        public static final RestartInspection INSTANCE = new RestartInspection();

        private RestartInspection() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof RestartInspection);
        }

        public int hashCode() {
            return 1538786679;
        }

        public String toString() {
            return "RestartInspection";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$StartManualInspection;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartManualInspection extends AviAvailableEvent {
        public static final int $stable = 0;
        public static final StartManualInspection INSTANCE = new StartManualInspection();

        private StartManualInspection() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof StartManualInspection);
        }

        public int hashCode() {
            return 1348366576;
        }

        public String toString() {
            return "StartManualInspection";
        }
    }

    /* JADX INFO: compiled from: AviAvailableContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent$TransitionState;", "Lcom/amazon/rabbit/android/dvic/presentation/vehicleinspection/aviavailable/AviAvailableEvent;", "newScanState", "Lcom/amazon/rabbit/android/dvic/business/avi/utils/ScanStateAVI;", "<init>", "(Lcom/amazon/rabbit/android/dvic/business/avi/utils/ScanStateAVI;)V", "getNewScanState", "()Lcom/amazon/rabbit/android/dvic/business/avi/utils/ScanStateAVI;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TransitionState extends AviAvailableEvent {
        public static final int $stable = 0;
        private final ScanStateAVI newScanState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransitionState(ScanStateAVI newScanState) {
            super(null);
            Intrinsics.checkNotNullParameter(newScanState, "newScanState");
            this.newScanState = newScanState;
        }

        public static /* synthetic */ TransitionState copy$default(TransitionState transitionState, ScanStateAVI scanStateAVI, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanStateAVI = transitionState.newScanState;
            }
            return transitionState.copy(scanStateAVI);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanStateAVI getNewScanState() {
            return this.newScanState;
        }

        public final TransitionState copy(ScanStateAVI newScanState) {
            Intrinsics.checkNotNullParameter(newScanState, "newScanState");
            return new TransitionState(newScanState);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TransitionState) && this.newScanState == ((TransitionState) other).newScanState;
        }

        public final ScanStateAVI getNewScanState() {
            return this.newScanState;
        }

        public int hashCode() {
            return this.newScanState.hashCode();
        }

        public String toString() {
            return "TransitionState(newScanState=" + this.newScanState + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private AviAvailableEvent() {
    }

    public /* synthetic */ AviAvailableEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
