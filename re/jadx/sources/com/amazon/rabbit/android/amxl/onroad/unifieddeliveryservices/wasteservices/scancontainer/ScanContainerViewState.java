package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scancontainer;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanContainerInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState;", "", "<init>", "()V", "Empty", "Setup", "Scanning", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState$Empty;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState$Scanning;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState$Setup;", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanContainerViewState {

    /* JADX INFO: compiled from: ScanContainerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState$Empty;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState;", "<init>", "()V", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends ScanContainerViewState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanContainerInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState$Scanning;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState;", "primaryButtonText", "", "isPrimaryButtonVisible", "", "<init>", "(Ljava/lang/String;Z)V", "getPrimaryButtonText", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Scanning extends ScanContainerViewState {
        private final boolean isPrimaryButtonVisible;
        private final String primaryButtonText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Scanning(String primaryButtonText, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            this.primaryButtonText = primaryButtonText;
            this.isPrimaryButtonVisible = z2;
        }

        public static /* synthetic */ Scanning copy$default(Scanning scanning, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = scanning.primaryButtonText;
            }
            if ((i2 & 2) != 0) {
                z2 = scanning.isPrimaryButtonVisible;
            }
            return scanning.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsPrimaryButtonVisible() {
            return this.isPrimaryButtonVisible;
        }

        public final Scanning copy(String primaryButtonText, boolean isPrimaryButtonVisible) {
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            return new Scanning(primaryButtonText, isPrimaryButtonVisible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scanning)) {
                return false;
            }
            Scanning scanning = (Scanning) other;
            return Intrinsics.areEqual(this.primaryButtonText, scanning.primaryButtonText) && this.isPrimaryButtonVisible == scanning.isPrimaryButtonVisible;
        }

        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPrimaryButtonVisible) + (this.primaryButtonText.hashCode() * 31);
        }

        public final boolean isPrimaryButtonVisible() {
            return this.isPrimaryButtonVisible;
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("Scanning(primaryButtonText=", this.primaryButtonText, ", isPrimaryButtonVisible=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isPrimaryButtonVisible);
        }
    }

    /* JADX INFO: compiled from: ScanContainerInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState$Setup;", "Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/scancontainer/ScanContainerViewState;", "primaryButtonText", "", "isPrimaryButtonVisible", "", "<init>", "(Ljava/lang/String;Z)V", "getPrimaryButtonText", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends ScanContainerViewState {
        private final boolean isPrimaryButtonVisible;
        private final String primaryButtonText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(String primaryButtonText, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            this.primaryButtonText = primaryButtonText;
            this.isPrimaryButtonVisible = z2;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.primaryButtonText;
            }
            if ((i2 & 2) != 0) {
                z2 = setup.isPrimaryButtonVisible;
            }
            return setup.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsPrimaryButtonVisible() {
            return this.isPrimaryButtonVisible;
        }

        public final Setup copy(String primaryButtonText, boolean isPrimaryButtonVisible) {
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            return new Setup(primaryButtonText, isPrimaryButtonVisible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.primaryButtonText, setup.primaryButtonText) && this.isPrimaryButtonVisible == setup.isPrimaryButtonVisible;
        }

        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPrimaryButtonVisible) + (this.primaryButtonText.hashCode() * 31);
        }

        public final boolean isPrimaryButtonVisible() {
            return this.isPrimaryButtonVisible;
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("Setup(primaryButtonText=", this.primaryButtonText, ", isPrimaryButtonVisible=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isPrimaryButtonVisible);
        }
    }

    private ScanContainerViewState() {
    }

    public /* synthetic */ ScanContainerViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
