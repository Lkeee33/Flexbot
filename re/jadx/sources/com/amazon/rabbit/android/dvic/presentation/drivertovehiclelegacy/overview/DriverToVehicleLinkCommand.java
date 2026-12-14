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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand;", "", "<init>", "()V", "AttachScanVIN", "DetachNaviDialog", "CreateD2VLink", "Complete", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand$AttachScanVIN;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand$Complete;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand$CreateD2VLink;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand$DetachNaviDialog;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DriverToVehicleLinkCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand$AttachScanVIN;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachScanVIN extends DriverToVehicleLinkCommand {
        public static final int $stable = 0;
        public static final AttachScanVIN INSTANCE = new AttachScanVIN();

        private AttachScanVIN() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand$Complete;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand;", "result", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/ScanResult;", "<init>", "(Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/ScanResult;)V", "getResult", "()Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/ScanResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends DriverToVehicleLinkCommand {
        public static final int $stable = 0;
        private final ScanResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ScanResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ScanResult scanResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanResult = complete.result;
            }
            return complete.copy(scanResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanResult getResult() {
            return this.result;
        }

        public final Complete copy(ScanResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final ScanResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand$CreateD2VLink;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand;", "barCode", "Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "<init>", "(Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;)V", "getBarCode", "()Lcom/amazon/rabbit/android/dvic/models/ScannedBarCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CreateD2VLink extends DriverToVehicleLinkCommand {
        public static final int $stable = 0;
        private final ScannedBarCode barCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreateD2VLink(ScannedBarCode barCode) {
            super(null);
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            this.barCode = barCode;
        }

        public static /* synthetic */ CreateD2VLink copy$default(CreateD2VLink createD2VLink, ScannedBarCode scannedBarCode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scannedBarCode = createD2VLink.barCode;
            }
            return createD2VLink.copy(scannedBarCode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public final CreateD2VLink copy(ScannedBarCode barCode) {
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            return new CreateD2VLink(barCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateD2VLink) && Intrinsics.areEqual(this.barCode, ((CreateD2VLink) other).barCode);
        }

        public final ScannedBarCode getBarCode() {
            return this.barCode;
        }

        public int hashCode() {
            return this.barCode.hashCode();
        }

        public String toString() {
            return "CreateD2VLink(barCode=" + this.barCode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand$DetachNaviDialog;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkCommand;", "<init>", "()V", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachNaviDialog extends DriverToVehicleLinkCommand {
        public static final int $stable = 0;
        public static final DetachNaviDialog INSTANCE = new DetachNaviDialog();

        private DetachNaviDialog() {
            super(null);
        }
    }

    private DriverToVehicleLinkCommand() {
    }

    public /* synthetic */ DriverToVehicleLinkCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
