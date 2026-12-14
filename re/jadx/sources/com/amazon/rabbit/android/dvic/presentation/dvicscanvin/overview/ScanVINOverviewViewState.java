package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.overview;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.dvic.models.VehicleType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewViewState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewViewState$Setup;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanVINOverviewViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ScanVINOverviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewViewState$Setup;", "Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewViewState;", DVICStateMachineParams.RESCAN_ERROR_TYPE, "", "vehicleType", "Lcom/amazon/rabbit/android/dvic/models/VehicleType;", "noAmazonVehicleText", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/models/VehicleType;Z)V", "getRescanErrorType", "()Ljava/lang/String;", "getVehicleType", "()Lcom/amazon/rabbit/android/dvic/models/VehicleType;", "getNoAmazonVehicleText", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends ScanVINOverviewViewState {
        public static final int $stable = 0;
        private final boolean noAmazonVehicleText;
        private final String rescanErrorType;
        private final VehicleType vehicleType;

        public Setup(String str, VehicleType vehicleType, boolean z2) {
            super(null);
            this.rescanErrorType = str;
            this.vehicleType = vehicleType;
            this.noAmazonVehicleText = z2;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, VehicleType vehicleType, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.rescanErrorType;
            }
            if ((i2 & 2) != 0) {
                vehicleType = setup.vehicleType;
            }
            if ((i2 & 4) != 0) {
                z2 = setup.noAmazonVehicleText;
            }
            return setup.copy(str, vehicleType, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRescanErrorType() {
            return this.rescanErrorType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VehicleType getVehicleType() {
            return this.vehicleType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getNoAmazonVehicleText() {
            return this.noAmazonVehicleText;
        }

        public final Setup copy(String rescanErrorType, VehicleType vehicleType, boolean noAmazonVehicleText) {
            return new Setup(rescanErrorType, vehicleType, noAmazonVehicleText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.rescanErrorType, setup.rescanErrorType) && this.vehicleType == setup.vehicleType && this.noAmazonVehicleText == setup.noAmazonVehicleText;
        }

        public final boolean getNoAmazonVehicleText() {
            return this.noAmazonVehicleText;
        }

        public final String getRescanErrorType() {
            return this.rescanErrorType;
        }

        public final VehicleType getVehicleType() {
            return this.vehicleType;
        }

        public int hashCode() {
            String str = this.rescanErrorType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            VehicleType vehicleType = this.vehicleType;
            return Boolean.hashCode(this.noAmazonVehicleText) + ((iHashCode + (vehicleType != null ? vehicleType.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.rescanErrorType;
            VehicleType vehicleType = this.vehicleType;
            boolean z2 = this.noAmazonVehicleText;
            StringBuilder sb = new StringBuilder("Setup(rescanErrorType=");
            sb.append(str);
            sb.append(", vehicleType=");
            sb.append(vehicleType);
            sb.append(", noAmazonVehicleText=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ScanVINOverviewViewState() {
    }

    public /* synthetic */ ScanVINOverviewViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
