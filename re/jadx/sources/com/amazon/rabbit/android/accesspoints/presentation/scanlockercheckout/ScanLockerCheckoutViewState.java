package com.amazon.rabbit.android.accesspoints.presentation.scanlockercheckout;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanLockerCheckoutInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutViewState;", "", "<init>", "()V", "resources", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutResources;", "getResources", "()Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutResources;", "Setup", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutViewState$Setup;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanLockerCheckoutViewState {

    /* JADX INFO: compiled from: ScanLockerCheckoutInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutViewState$Setup;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutViewState;", "resources", "Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutResources;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutResources;)V", "getResources", "()Lcom/amazon/rabbit/android/accesspoints/presentation/scanlockercheckout/ScanLockerCheckoutResources;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends ScanLockerCheckoutViewState {
        private final ScanLockerCheckoutResources resources;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(ScanLockerCheckoutResources resources) {
            super(null);
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.resources = resources;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, ScanLockerCheckoutResources scanLockerCheckoutResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanLockerCheckoutResources = setup.resources;
            }
            return setup.copy(scanLockerCheckoutResources);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanLockerCheckoutResources getResources() {
            return this.resources;
        }

        public final Setup copy(ScanLockerCheckoutResources resources) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            return new Setup(resources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Setup) && Intrinsics.areEqual(this.resources, ((Setup) other).resources);
        }

        @Override // com.amazon.rabbit.android.accesspoints.presentation.scanlockercheckout.ScanLockerCheckoutViewState
        public ScanLockerCheckoutResources getResources() {
            return this.resources;
        }

        public int hashCode() {
            return this.resources.hashCode();
        }

        public String toString() {
            return "Setup(resources=" + this.resources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanLockerCheckoutViewState() {
    }

    public /* synthetic */ ScanLockerCheckoutViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract ScanLockerCheckoutResources getResources();
}
