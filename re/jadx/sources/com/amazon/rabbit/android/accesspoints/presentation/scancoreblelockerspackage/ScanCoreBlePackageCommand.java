package com.amazon.rabbit.android.accesspoints.presentation.scancoreblelockerspackage;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanCoreBlePackageInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand;", "", "<init>", "()V", "PackageSent", "ScanFailure", "Complete", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand$PackageSent;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand$ScanFailure;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanCoreBlePackageCommand {

    /* JADX INFO: compiled from: ScanCoreBlePackageInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand$Complete;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand;", "result", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageResult;", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageResult;)V", "getResult", "()Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ScanCoreBlePackageCommand {
        private final ScanCoreBlePackageResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ScanCoreBlePackageResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ScanCoreBlePackageResult scanCoreBlePackageResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                scanCoreBlePackageResult = complete.result;
            }
            return complete.copy(scanCoreBlePackageResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScanCoreBlePackageResult getResult() {
            return this.result;
        }

        public final Complete copy(ScanCoreBlePackageResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final ScanCoreBlePackageResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ScanCoreBlePackageInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand$PackageSent;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand;", "trackingId", "", "<init>", "(Ljava/lang/String;)V", "getTrackingId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PackageSent extends ScanCoreBlePackageCommand {
        private final String trackingId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageSent(String trackingId) {
            super(null);
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            this.trackingId = trackingId;
        }

        public static /* synthetic */ PackageSent copy$default(PackageSent packageSent, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = packageSent.trackingId;
            }
            return packageSent.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTrackingId() {
            return this.trackingId;
        }

        public final PackageSent copy(String trackingId) {
            Intrinsics.checkNotNullParameter(trackingId, "trackingId");
            return new PackageSent(trackingId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageSent) && Intrinsics.areEqual(this.trackingId, ((PackageSent) other).trackingId);
        }

        public final String getTrackingId() {
            return this.trackingId;
        }

        public int hashCode() {
            return this.trackingId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PackageSent(trackingId=", this.trackingId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ScanCoreBlePackageInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand$ScanFailure;", "Lcom/amazon/rabbit/android/accesspoints/presentation/scancoreblelockerspackage/ScanCoreBlePackageCommand;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ScanFailure extends ScanCoreBlePackageCommand {
        public static final ScanFailure INSTANCE = new ScanFailure();

        private ScanFailure() {
            super(null);
        }
    }

    private ScanCoreBlePackageCommand() {
    }

    public /* synthetic */ ScanCoreBlePackageCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
