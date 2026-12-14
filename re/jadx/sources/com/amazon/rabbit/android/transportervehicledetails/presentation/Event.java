package com.amazon.rabbit.android.transportervehicledetails.presentation;

import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.transportervehicledetails.business.models.VehicleData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", "", "<init>", "()V", "InitData", "ConfirmButtonClicked", "EditButtonClicked", "CancelButtonClicked", "DataFound", "NoDataFound", "DataEntered", "SaveButton", "VehicleTypeSelected", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$CancelButtonClicked;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$ConfirmButtonClicked;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$DataEntered;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$DataFound;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$EditButtonClicked;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$InitData;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$NoDataFound;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$SaveButton;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$VehicleTypeSelected;", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class Event {

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$CancelButtonClicked;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "<init>", "(Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;)V", "getVehicleData", "()Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CancelButtonClicked extends Event {
        private final VehicleData vehicleData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CancelButtonClicked(VehicleData vehicleData) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            this.vehicleData = vehicleData;
        }

        public static /* synthetic */ CancelButtonClicked copy$default(CancelButtonClicked cancelButtonClicked, VehicleData vehicleData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleData = cancelButtonClicked.vehicleData;
            }
            return cancelButtonClicked.copy(vehicleData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public final CancelButtonClicked copy(VehicleData vehicleData) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            return new CancelButtonClicked(vehicleData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CancelButtonClicked) && Intrinsics.areEqual(this.vehicleData, ((CancelButtonClicked) other).vehicleData);
        }

        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public int hashCode() {
            return this.vehicleData.hashCode();
        }

        public String toString() {
            return "CancelButtonClicked(vehicleData=" + this.vehicleData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$ConfirmButtonClicked;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", "<init>", "()V", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConfirmButtonClicked extends Event {
        public static final ConfirmButtonClicked INSTANCE = new ConfirmButtonClicked();

        private ConfirmButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$DataEntered;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "<init>", "(Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;)V", "getVehicleData", "()Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DataEntered extends Event {
        private final VehicleData vehicleData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataEntered(VehicleData vehicleData) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            this.vehicleData = vehicleData;
        }

        public static /* synthetic */ DataEntered copy$default(DataEntered dataEntered, VehicleData vehicleData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleData = dataEntered.vehicleData;
            }
            return dataEntered.copy(vehicleData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public final DataEntered copy(VehicleData vehicleData) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            return new DataEntered(vehicleData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DataEntered) && Intrinsics.areEqual(this.vehicleData, ((DataEntered) other).vehicleData);
        }

        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public int hashCode() {
            return this.vehicleData.hashCode();
        }

        public String toString() {
            return "DataEntered(vehicleData=" + this.vehicleData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$DataFound;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "<init>", "(Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;)V", "getVehicleData", "()Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DataFound extends Event {
        private final VehicleData vehicleData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataFound(VehicleData vehicleData) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            this.vehicleData = vehicleData;
        }

        public static /* synthetic */ DataFound copy$default(DataFound dataFound, VehicleData vehicleData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleData = dataFound.vehicleData;
            }
            return dataFound.copy(vehicleData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public final DataFound copy(VehicleData vehicleData) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            return new DataFound(vehicleData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DataFound) && Intrinsics.areEqual(this.vehicleData, ((DataFound) other).vehicleData);
        }

        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public int hashCode() {
            return this.vehicleData.hashCode();
        }

        public String toString() {
            return "DataFound(vehicleData=" + this.vehicleData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$EditButtonClicked;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "<init>", "(Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;)V", "getVehicleData", "()Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EditButtonClicked extends Event {
        private final VehicleData vehicleData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditButtonClicked(VehicleData vehicleData) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            this.vehicleData = vehicleData;
        }

        public static /* synthetic */ EditButtonClicked copy$default(EditButtonClicked editButtonClicked, VehicleData vehicleData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleData = editButtonClicked.vehicleData;
            }
            return editButtonClicked.copy(vehicleData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public final EditButtonClicked copy(VehicleData vehicleData) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            return new EditButtonClicked(vehicleData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EditButtonClicked) && Intrinsics.areEqual(this.vehicleData, ((EditButtonClicked) other).vehicleData);
        }

        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public int hashCode() {
            return this.vehicleData.hashCode();
        }

        public String toString() {
            return "EditButtonClicked(vehicleData=" + this.vehicleData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$InitData;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", "<init>", "()V", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InitData extends Event {
        public static final InitData INSTANCE = new InitData();

        private InitData() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$NoDataFound;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", "<init>", "()V", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoDataFound extends Event {
        public static final NoDataFound INSTANCE = new NoDataFound();

        private NoDataFound() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$SaveButton;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "<init>", "(Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;)V", "getVehicleData", "()Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SaveButton extends Event {
        private final VehicleData vehicleData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveButton(VehicleData vehicleData) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            this.vehicleData = vehicleData;
        }

        public static /* synthetic */ SaveButton copy$default(SaveButton saveButton, VehicleData vehicleData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleData = saveButton.vehicleData;
            }
            return saveButton.copy(vehicleData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public final SaveButton copy(VehicleData vehicleData) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            return new SaveButton(vehicleData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveButton) && Intrinsics.areEqual(this.vehicleData, ((SaveButton) other).vehicleData);
        }

        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public int hashCode() {
            return this.vehicleData.hashCode();
        }

        public String toString() {
            return "SaveButton(vehicleData=" + this.vehicleData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event$VehicleTypeSelected;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/Event;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "<init>", "(Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;)V", "getVehicleData", "()Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VehicleTypeSelected extends Event {
        private final VehicleData vehicleData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VehicleTypeSelected(VehicleData vehicleData) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            this.vehicleData = vehicleData;
        }

        public static /* synthetic */ VehicleTypeSelected copy$default(VehicleTypeSelected vehicleTypeSelected, VehicleData vehicleData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleData = vehicleTypeSelected.vehicleData;
            }
            return vehicleTypeSelected.copy(vehicleData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public final VehicleTypeSelected copy(VehicleData vehicleData) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            return new VehicleTypeSelected(vehicleData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VehicleTypeSelected) && Intrinsics.areEqual(this.vehicleData, ((VehicleTypeSelected) other).vehicleData);
        }

        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public int hashCode() {
            return this.vehicleData.hashCode();
        }

        public String toString() {
            return "VehicleTypeSelected(vehicleData=" + this.vehicleData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private Event() {
    }

    public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
