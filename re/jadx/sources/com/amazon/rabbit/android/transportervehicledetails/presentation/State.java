package com.amazon.rabbit.android.transportervehicledetails.presentation;

import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.transportervehicledetails.business.models.VehicleData;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State;", "", "<init>", "()V", "Loading", "EnterNewData", "ConfirmData", "EditData", "LicenseIsValid", "LicenseIsInvalid", "DataIsValid", "EBikeSelected", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$ConfirmData;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$DataIsValid;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$EBikeSelected;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$EditData;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$EnterNewData;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$LicenseIsInvalid;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$LicenseIsValid;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$Loading;", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class State {

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$ConfirmData;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "<init>", "(Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;)V", "getVehicleData", "()Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ConfirmData extends State {
        private final VehicleData vehicleData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConfirmData(VehicleData vehicleData) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            this.vehicleData = vehicleData;
        }

        public static /* synthetic */ ConfirmData copy$default(ConfirmData confirmData, VehicleData vehicleData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleData = confirmData.vehicleData;
            }
            return confirmData.copy(vehicleData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public final ConfirmData copy(VehicleData vehicleData) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            return new ConfirmData(vehicleData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConfirmData) && Intrinsics.areEqual(this.vehicleData, ((ConfirmData) other).vehicleData);
        }

        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public int hashCode() {
            return this.vehicleData.hashCode();
        }

        public String toString() {
            return "ConfirmData(vehicleData=" + this.vehicleData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$DataIsValid;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State;", "<init>", "()V", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DataIsValid extends State {
        public static final DataIsValid INSTANCE = new DataIsValid();

        private DataIsValid() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\u000b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$EBikeSelected;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State;", "vehicleTypes", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getVehicleTypes", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EBikeSelected extends State {
        private final ArrayList<String> vehicleTypes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EBikeSelected(ArrayList<String> vehicleTypes) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleTypes, "vehicleTypes");
            this.vehicleTypes = vehicleTypes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EBikeSelected copy$default(EBikeSelected eBikeSelected, ArrayList arrayList, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                arrayList = eBikeSelected.vehicleTypes;
            }
            return eBikeSelected.copy(arrayList);
        }

        public final ArrayList<String> component1() {
            return this.vehicleTypes;
        }

        public final EBikeSelected copy(ArrayList<String> vehicleTypes) {
            Intrinsics.checkNotNullParameter(vehicleTypes, "vehicleTypes");
            return new EBikeSelected(vehicleTypes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EBikeSelected) && Intrinsics.areEqual(this.vehicleTypes, ((EBikeSelected) other).vehicleTypes);
        }

        public final ArrayList<String> getVehicleTypes() {
            return this.vehicleTypes;
        }

        public int hashCode() {
            return this.vehicleTypes.hashCode();
        }

        public String toString() {
            return "EBikeSelected(vehicleTypes=" + this.vehicleTypes + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$EditData;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State;", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "vehicleTypes", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "<init>", "(Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;Ljava/util/ArrayList;)V", "getVehicleData", "()Lcom/amazon/rabbit/android/transportervehicledetails/business/models/VehicleData;", "getVehicleTypes", "()Ljava/util/ArrayList;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EditData extends State {
        private final VehicleData vehicleData;
        private final ArrayList<String> vehicleTypes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditData(VehicleData vehicleData, ArrayList<String> vehicleTypes) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            Intrinsics.checkNotNullParameter(vehicleTypes, "vehicleTypes");
            this.vehicleData = vehicleData;
            this.vehicleTypes = vehicleTypes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EditData copy$default(EditData editData, VehicleData vehicleData, ArrayList arrayList, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                vehicleData = editData.vehicleData;
            }
            if ((i2 & 2) != 0) {
                arrayList = editData.vehicleTypes;
            }
            return editData.copy(vehicleData, arrayList);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public final ArrayList<String> component2() {
            return this.vehicleTypes;
        }

        public final EditData copy(VehicleData vehicleData, ArrayList<String> vehicleTypes) {
            Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
            Intrinsics.checkNotNullParameter(vehicleTypes, "vehicleTypes");
            return new EditData(vehicleData, vehicleTypes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EditData)) {
                return false;
            }
            EditData editData = (EditData) other;
            return Intrinsics.areEqual(this.vehicleData, editData.vehicleData) && Intrinsics.areEqual(this.vehicleTypes, editData.vehicleTypes);
        }

        public final VehicleData getVehicleData() {
            return this.vehicleData;
        }

        public final ArrayList<String> getVehicleTypes() {
            return this.vehicleTypes;
        }

        public int hashCode() {
            return this.vehicleTypes.hashCode() + (this.vehicleData.hashCode() * 31);
        }

        public String toString() {
            return "EditData(vehicleData=" + this.vehicleData + ", vehicleTypes=" + this.vehicleTypes + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\u000b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0004HÖ\u0081\u0004R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$EnterNewData;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State;", "vehicleTypes", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getVehicleTypes", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class EnterNewData extends State {
        private final ArrayList<String> vehicleTypes;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EnterNewData(ArrayList<String> vehicleTypes) {
            super(null);
            Intrinsics.checkNotNullParameter(vehicleTypes, "vehicleTypes");
            this.vehicleTypes = vehicleTypes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EnterNewData copy$default(EnterNewData enterNewData, ArrayList arrayList, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                arrayList = enterNewData.vehicleTypes;
            }
            return enterNewData.copy(arrayList);
        }

        public final ArrayList<String> component1() {
            return this.vehicleTypes;
        }

        public final EnterNewData copy(ArrayList<String> vehicleTypes) {
            Intrinsics.checkNotNullParameter(vehicleTypes, "vehicleTypes");
            return new EnterNewData(vehicleTypes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EnterNewData) && Intrinsics.areEqual(this.vehicleTypes, ((EnterNewData) other).vehicleTypes);
        }

        public final ArrayList<String> getVehicleTypes() {
            return this.vehicleTypes;
        }

        public int hashCode() {
            return this.vehicleTypes.hashCode();
        }

        public String toString() {
            return "EnterNewData(vehicleTypes=" + this.vehicleTypes + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$LicenseIsInvalid;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State;", "<init>", "()V", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LicenseIsInvalid extends State {
        public static final LicenseIsInvalid INSTANCE = new LicenseIsInvalid();

        private LicenseIsInvalid() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$LicenseIsValid;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State;", "<init>", "()V", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LicenseIsValid extends State {
        public static final LicenseIsValid INSTANCE = new LicenseIsValid();

        private LicenseIsValid() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: TransporterVehicleDetailsInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State$Loading;", "Lcom/amazon/rabbit/android/transportervehicledetails/presentation/State;", "<init>", "()V", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends State {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    private State() {
    }

    public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
