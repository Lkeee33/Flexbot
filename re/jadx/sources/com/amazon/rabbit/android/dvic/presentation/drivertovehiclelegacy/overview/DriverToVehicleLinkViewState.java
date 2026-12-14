package com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkViewState;", "", "<init>", "()V", "Setup", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkViewState$Setup;", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DriverToVehicleLinkViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DriverToVehicleLinkInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkViewState$Setup;", "Lcom/amazon/rabbit/android/dvic/presentation/drivertovehiclelegacy/overview/DriverToVehicleLinkViewState;", "scanButtonEnabled", "", "noAmazonVehicleText", "<init>", "(ZZ)V", "getScanButtonEnabled", "()Z", "getNoAmazonVehicleText", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends DriverToVehicleLinkViewState {
        public static final int $stable = 0;
        private final boolean noAmazonVehicleText;
        private final boolean scanButtonEnabled;

        public Setup(boolean z2, boolean z3) {
            super(null);
            this.scanButtonEnabled = z2;
            this.noAmazonVehicleText = z3;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, boolean z2, boolean z3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = setup.scanButtonEnabled;
            }
            if ((i2 & 2) != 0) {
                z3 = setup.noAmazonVehicleText;
            }
            return setup.copy(z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getScanButtonEnabled() {
            return this.scanButtonEnabled;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getNoAmazonVehicleText() {
            return this.noAmazonVehicleText;
        }

        public final Setup copy(boolean scanButtonEnabled, boolean noAmazonVehicleText) {
            return new Setup(scanButtonEnabled, noAmazonVehicleText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return this.scanButtonEnabled == setup.scanButtonEnabled && this.noAmazonVehicleText == setup.noAmazonVehicleText;
        }

        public final boolean getNoAmazonVehicleText() {
            return this.noAmazonVehicleText;
        }

        public final boolean getScanButtonEnabled() {
            return this.scanButtonEnabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.noAmazonVehicleText) + (Boolean.hashCode(this.scanButtonEnabled) * 31);
        }

        public String toString() {
            return LMSigParameters$1$$ExternalSyntheticOutline0.m("Setup(scanButtonEnabled=", ", noAmazonVehicleText=", CrashDetailKeys.CLOSED_PARENTHESIS, this.scanButtonEnabled, this.noAmazonVehicleText);
        }
    }

    private DriverToVehicleLinkViewState() {
    }

    public /* synthetic */ DriverToVehicleLinkViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
