package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.models.ScannedBarCode;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent;", "", "<init>", "()V", "ScanButtonClicked", "NaviDialogConfirmed", "ResumeView", "VINInput", "LinkCreated", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$LinkCreated;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$ResumeView;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$ScanButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$VINInput;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DriverToVehicleLinkEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$LinkCreated;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent;", "result", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/ScanResult;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/ScanResult;)V", "getResult", "()Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/ScanResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LinkCreated extends DriverToVehicleLinkEvent {
        public static final int $stable = 0;
        private final ScanResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkCreated(ScanResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ LinkCreated copy$default(LinkCreated linkCreated, ScanResult scanResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanResult = linkCreated.result;
            }
            return linkCreated.copy(scanResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanResult getResult() {
            return this.result;
        }

        public final LinkCreated copy(ScanResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new LinkCreated(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LinkCreated) && Intrinsics.areEqual(this.result, ((LinkCreated) other).result);
        }

        public final ScanResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "LinkCreated(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$NaviDialogConfirmed;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NaviDialogConfirmed extends DriverToVehicleLinkEvent {
        public static final int $stable = 0;
        public static final NaviDialogConfirmed INSTANCE = new NaviDialogConfirmed();

        private NaviDialogConfirmed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$ResumeView;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ResumeView extends DriverToVehicleLinkEvent {
        public static final int $stable = 0;
        public static final ResumeView INSTANCE = new ResumeView();

        private ResumeView() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$ScanButtonClicked;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScanButtonClicked extends DriverToVehicleLinkEvent {
        public static final int $stable = 0;
        public static final ScanButtonClicked INSTANCE = new ScanButtonClicked();

        private ScanButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent$VINInput;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkEvent;", "barCode", "Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "<init>", "(Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;)V", "getBarCode", "()Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VINInput extends DriverToVehicleLinkEvent {
        public static final int $stable = 0;
        private final ScannedBarCode barCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VINInput(ScannedBarCode barCode) {
            super(null);
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            this.barCode = barCode;
        }

        public static /* synthetic */ VINInput copy$default(VINInput vINInput, ScannedBarCode scannedBarCode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scannedBarCode = vINInput.barCode;
            }
            return vINInput.copy(scannedBarCode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public final VINInput copy(ScannedBarCode barCode) {
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            return new VINInput(barCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VINInput) && Intrinsics.areEqual(this.barCode, ((VINInput) other).barCode);
        }

        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public int hashCode() {
            return this.barCode.hashCode();
        }

        public String toString() {
            return "VINInput(barCode=" + this.barCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private DriverToVehicleLinkEvent() {
    }

    public /* synthetic */ DriverToVehicleLinkEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
