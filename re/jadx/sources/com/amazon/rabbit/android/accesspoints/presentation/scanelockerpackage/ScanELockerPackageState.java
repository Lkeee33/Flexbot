package com.amazon.rabbit.android.accesspoints.presentation.scanelockerpackage;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.network.dto.ui.components.Footer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanELockerPackageInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageState;", "", "<init>", "()V", "Initial", "Setup", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageState$Initial;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageState$Setup;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanELockerPackageState {

    /* JADX INFO: compiled from: ScanELockerPackageInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageState$Initial;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageState;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initial extends ScanELockerPackageState {
        public static final Initial INSTANCE = new Initial();

        private Initial() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanELockerPackageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageState$Setup;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageState;", Footer.type, "Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageFooter;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageFooter;)V", "getFooter", "()Lcom/amazon/rabbit/android/accesspoints/presentation/scanelockerpackage/ScanELockerPackageFooter;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends ScanELockerPackageState {
        private final ScanELockerPackageFooter footer;

        public Setup(ScanELockerPackageFooter scanELockerPackageFooter) {
            super(null);
            this.footer = scanELockerPackageFooter;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, ScanELockerPackageFooter scanELockerPackageFooter, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanELockerPackageFooter = setup.footer;
            }
            return setup.copy(scanELockerPackageFooter);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanELockerPackageFooter getFooter() {
            return this.footer;
        }

        public final Setup copy(ScanELockerPackageFooter footer) {
            return new Setup(footer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.footer, ((Setup) other).footer);
        }

        public final ScanELockerPackageFooter getFooter() {
            return this.footer;
        }

        public int hashCode() {
            ScanELockerPackageFooter scanELockerPackageFooter = this.footer;
            if (scanELockerPackageFooter == null) {
                return 0;
            }
            return scanELockerPackageFooter.hashCode();
        }

        public String toString() {
            return "Setup(footer=" + this.footer + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanELockerPackageState() {
    }

    public /* synthetic */ ScanELockerPackageState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
