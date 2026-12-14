package com.amazon.rabbit.android.presentation.scan.spoo;

import a.L$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpooVerifyInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent;", "", "<init>", "()V", "Init", "SpooScanComplete", "FirstTimeDialogAcknowledged", "ExceptionsAcknowledgementFinished", "SpooScanned", "HelpOptionClicked", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$ExceptionsAcknowledgementFinished;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$FirstTimeDialogAcknowledged;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$HelpOptionClicked;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$Init;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$SpooScanComplete;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$SpooScanned;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SpooVerifyEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: SpooVerifyInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$ExceptionsAcknowledgementFinished;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent;", "exceptionMarkedPackageIds", "", "", "<init>", "(Ljava/util/Set;)V", "getExceptionMarkedPackageIds", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ExceptionsAcknowledgementFinished extends SpooVerifyEvent {
        public static final int $stable = 8;
        private final Set<String> exceptionMarkedPackageIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExceptionsAcknowledgementFinished(Set<String> exceptionMarkedPackageIds) {
            super(null);
            Intrinsics.checkNotNullParameter(exceptionMarkedPackageIds, "exceptionMarkedPackageIds");
            this.exceptionMarkedPackageIds = exceptionMarkedPackageIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExceptionsAcknowledgementFinished copy$default(ExceptionsAcknowledgementFinished exceptionsAcknowledgementFinished, Set set, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                set = exceptionsAcknowledgementFinished.exceptionMarkedPackageIds;
            }
            return exceptionsAcknowledgementFinished.copy(set);
        }

        public final Set<String> component1() {
            return this.exceptionMarkedPackageIds;
        }

        public final ExceptionsAcknowledgementFinished copy(Set<String> exceptionMarkedPackageIds) {
            Intrinsics.checkNotNullParameter(exceptionMarkedPackageIds, "exceptionMarkedPackageIds");
            return new ExceptionsAcknowledgementFinished(exceptionMarkedPackageIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExceptionsAcknowledgementFinished) && Intrinsics.areEqual(this.exceptionMarkedPackageIds, ((ExceptionsAcknowledgementFinished) other).exceptionMarkedPackageIds);
        }

        public final Set<String> getExceptionMarkedPackageIds() {
            return this.exceptionMarkedPackageIds;
        }

        public int hashCode() {
            return this.exceptionMarkedPackageIds.hashCode();
        }

        public String toString() {
            return L$$ExternalSyntheticOutline0.m("ExceptionsAcknowledgementFinished(exceptionMarkedPackageIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.exceptionMarkedPackageIds);
        }
    }

    /* JADX INFO: compiled from: SpooVerifyInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$FirstTimeDialogAcknowledged;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FirstTimeDialogAcknowledged extends SpooVerifyEvent {
        public static final int $stable = 0;
        public static final FirstTimeDialogAcknowledged INSTANCE = new FirstTimeDialogAcknowledged();

        private FirstTimeDialogAcknowledged() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SpooVerifyInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$HelpOptionClicked;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent;", "tag", "", "<init>", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class HelpOptionClicked extends SpooVerifyEvent {
        public static final int $stable = 0;
        private final String tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HelpOptionClicked(String tag) {
            super(null);
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.tag = tag;
        }

        public static /* synthetic */ HelpOptionClicked copy$default(HelpOptionClicked helpOptionClicked, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = helpOptionClicked.tag;
            }
            return helpOptionClicked.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public final HelpOptionClicked copy(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new HelpOptionClicked(tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HelpOptionClicked) && Intrinsics.areEqual(this.tag, ((HelpOptionClicked) other).tag);
        }

        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            return this.tag.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("HelpOptionClicked(tag=", this.tag, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SpooVerifyInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$Init;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Init extends SpooVerifyEvent {
        public static final int $stable = 0;
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SpooVerifyInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$SpooScanComplete;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SpooScanComplete extends SpooVerifyEvent {
        public static final int $stable = 0;
        public static final SpooScanComplete INSTANCE = new SpooScanComplete();

        private SpooScanComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SpooVerifyInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent$SpooScanned;", "Lcom/amazon/rabbit/android/presentation/scan/spoo/SpooVerifyEvent;", "scannedSpooId", "", "<init>", "(Ljava/lang/String;)V", "getScannedSpooId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SpooScanned extends SpooVerifyEvent {
        public static final int $stable = 0;
        private final String scannedSpooId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SpooScanned(String scannedSpooId) {
            super(null);
            Intrinsics.checkNotNullParameter(scannedSpooId, "scannedSpooId");
            this.scannedSpooId = scannedSpooId;
        }

        public static /* synthetic */ SpooScanned copy$default(SpooScanned spooScanned, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = spooScanned.scannedSpooId;
            }
            return spooScanned.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScannedSpooId() {
            return this.scannedSpooId;
        }

        public final SpooScanned copy(String scannedSpooId) {
            Intrinsics.checkNotNullParameter(scannedSpooId, "scannedSpooId");
            return new SpooScanned(scannedSpooId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SpooScanned) && Intrinsics.areEqual(this.scannedSpooId, ((SpooScanned) other).scannedSpooId);
        }

        public final String getScannedSpooId() {
            return this.scannedSpooId;
        }

        public int hashCode() {
            return this.scannedSpooId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SpooScanned(scannedSpooId=", this.scannedSpooId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private SpooVerifyEvent() {
    }

    public /* synthetic */ SpooVerifyEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
