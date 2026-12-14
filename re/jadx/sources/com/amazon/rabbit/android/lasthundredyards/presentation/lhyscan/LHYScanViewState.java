package com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.asn1.bc.ExternalValue$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: LHYScanViewState.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/LHYScanViewState;", "", "<init>", "()V", "Init", "Ready", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/LHYScanViewState$Init;", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/LHYScanViewState$Ready;", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LHYScanViewState {

    /* JADX INFO: compiled from: LHYScanViewState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/LHYScanViewState$Init;", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/LHYScanViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Init extends LHYScanViewState {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Init);
        }

        public int hashCode() {
            return 126642523;
        }

        public String toString() {
            return "Init";
        }
    }

    /* JADX INFO: compiled from: LHYScanViewState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/LHYScanViewState$Ready;", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/lhyscan/LHYScanViewState;", "totalPackageCount", "", "scannedPackageCount", "<init>", "(II)V", "getTotalPackageCount", "()I", "getScannedPackageCount", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Ready extends LHYScanViewState {
        private final int scannedPackageCount;
        private final int totalPackageCount;

        public Ready(int i2, int i3) {
            super(null);
            this.totalPackageCount = i2;
            this.scannedPackageCount = i3;
        }

        public static /* synthetic */ Ready copy$default(Ready ready, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = ready.totalPackageCount;
            }
            if ((i4 & 2) != 0) {
                i3 = ready.scannedPackageCount;
            }
            return ready.copy(i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTotalPackageCount() {
            return this.totalPackageCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getScannedPackageCount() {
            return this.scannedPackageCount;
        }

        public final Ready copy(int totalPackageCount, int scannedPackageCount) {
            return new Ready(totalPackageCount, scannedPackageCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ready)) {
                return false;
            }
            Ready ready = (Ready) other;
            return this.totalPackageCount == ready.totalPackageCount && this.scannedPackageCount == ready.scannedPackageCount;
        }

        public final int getScannedPackageCount() {
            return this.scannedPackageCount;
        }

        public final int getTotalPackageCount() {
            return this.totalPackageCount;
        }

        public int hashCode() {
            return Integer.hashCode(this.scannedPackageCount) + (Integer.hashCode(this.totalPackageCount) * 31);
        }

        public String toString() {
            return ExternalValue$$ExternalSyntheticOutline0.m("Ready(totalPackageCount=", this.totalPackageCount, ", scannedPackageCount=", this.scannedPackageCount, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private LHYScanViewState() {
    }

    public /* synthetic */ LHYScanViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
