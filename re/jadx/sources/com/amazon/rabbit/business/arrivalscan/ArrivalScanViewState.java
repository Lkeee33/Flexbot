package com.amazon.rabbit.business.arrivalscan;

import com.amazon.rabbit.android.data.deg.EnrichmentsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrivalScanIncorrectLocationInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanViewState;", "", "<init>", "()V", "Initialize", "Setup", "Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanViewState$Initialize;", "Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanViewState$Setup;", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ArrivalScanViewState {

    /* JADX INFO: compiled from: ArrivalScanIncorrectLocationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanViewState$Initialize;", "Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanViewState;", "<init>", "()V", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initialize extends ArrivalScanViewState {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ArrivalScanIncorrectLocationInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanViewState$Setup;", "Lcom/amazon/rabbit/business/arrivalscan/ArrivalScanViewState;", EnrichmentsDaoConstants.COL_SHIPPERPACKAGESTATIONCODE, "", "<init>", "(Ljava/lang/String;)V", "getStationCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends ArrivalScanViewState {
        private final String stationCode;

        public Setup(String str) {
            super(null);
            this.stationCode = str;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.stationCode;
            }
            return setup.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStationCode() {
            return this.stationCode;
        }

        public final Setup copy(String stationCode) {
            return new Setup(stationCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.stationCode, ((Setup) other).stationCode);
        }

        public final String getStationCode() {
            return this.stationCode;
        }

        public int hashCode() {
            String str = this.stationCode;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Setup(stationCode=", this.stationCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private ArrivalScanViewState() {
    }

    public /* synthetic */ ArrivalScanViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
