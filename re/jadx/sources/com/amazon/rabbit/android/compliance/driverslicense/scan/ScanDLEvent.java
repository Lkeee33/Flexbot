package com.amazon.rabbit.android.compliance.driverslicense.scan;

import com.amazon.rabbit.android.guidance.GuidanceActions;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanDLInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLEvent;", "", "<init>", "()V", "BarCodeScanned", GuidanceActions.COMPLETED, "Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLEvent$BarCodeScanned;", "Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLEvent$Completed;", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanDLEvent {

    /* JADX INFO: compiled from: ScanDLInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLEvent$BarCodeScanned;", "Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLEvent;", "barCode", "", "<init>", "(Ljava/lang/String;)V", "getBarCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BarCodeScanned extends ScanDLEvent {
        private final String barCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BarCodeScanned(String barCode) {
            super(null);
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            this.barCode = barCode;
        }

        public static /* synthetic */ BarCodeScanned copy$default(BarCodeScanned barCodeScanned, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = barCodeScanned.barCode;
            }
            return barCodeScanned.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBarCode() {
            return this.barCode;
        }

        public final BarCodeScanned copy(String barCode) {
            Intrinsics.checkNotNullParameter(barCode, "barCode");
            return new BarCodeScanned(barCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BarCodeScanned) && Intrinsics.areEqual(this.barCode, ((BarCodeScanned) other).barCode);
        }

        public final String getBarCode() {
            return this.barCode;
        }

        public int hashCode() {
            return this.barCode.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("BarCodeScanned(barCode=", this.barCode, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanDLInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLEvent$Completed;", "Lcom/amazon/rabbit/android/compliance/driverslicense/scan/ScanDLEvent;", "<init>", "()V", "RabbitDriverDocumentVerification-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Completed extends ScanDLEvent {
        public static final Completed INSTANCE = new Completed();

        private Completed() {
            super(null);
        }
    }

    private ScanDLEvent() {
    }

    public /* synthetic */ ScanDLEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
