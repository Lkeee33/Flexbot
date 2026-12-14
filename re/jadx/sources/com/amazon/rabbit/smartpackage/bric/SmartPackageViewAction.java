package com.amazon.rabbit.smartpackage.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartPackageViewAction.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction;", "", "GetQrCodes", "NextCode", "PreviousCode", "SelectCode", "ScannedAll", "ViewInstructions", "SkipQrCode", "SkipQrCodeFromMenu", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$GetQrCodes;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$NextCode;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$PreviousCode;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$ScannedAll;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$SelectCode;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$SkipQrCode;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$SkipQrCodeFromMenu;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$ViewInstructions;", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SmartPackageViewAction {

    /* JADX INFO: compiled from: SmartPackageViewAction.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$GetQrCodes;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GetQrCodes implements SmartPackageViewAction {
        public static final int $stable = 0;
        public static final GetQrCodes INSTANCE = new GetQrCodes();

        private GetQrCodes() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GetQrCodes);
        }

        public int hashCode() {
            return 621076731;
        }

        public String toString() {
            return "GetQrCodes";
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewAction.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$NextCode;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NextCode implements SmartPackageViewAction {
        public static final int $stable = 0;
        public static final NextCode INSTANCE = new NextCode();

        private NextCode() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NextCode);
        }

        public int hashCode() {
            return -592732884;
        }

        public String toString() {
            return "NextCode";
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewAction.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$PreviousCode;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PreviousCode implements SmartPackageViewAction {
        public static final int $stable = 0;
        public static final PreviousCode INSTANCE = new PreviousCode();

        private PreviousCode() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PreviousCode);
        }

        public int hashCode() {
            return 1701541168;
        }

        public String toString() {
            return "PreviousCode";
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewAction.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$ScannedAll;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ScannedAll implements SmartPackageViewAction {
        public static final int $stable = 0;
        public static final ScannedAll INSTANCE = new ScannedAll();

        private ScannedAll() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ScannedAll);
        }

        public int hashCode() {
            return -1286476739;
        }

        public String toString() {
            return "ScannedAll";
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewAction.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$SelectCode;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction;", "index", "", "<init>", "(I)V", "getIndex", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SelectCode implements SmartPackageViewAction {
        public static final int $stable = 0;
        private final int index;

        public SelectCode(int i2) {
            this.index = i2;
        }

        public static /* synthetic */ SelectCode copy$default(SelectCode selectCode, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = selectCode.index;
            }
            return selectCode.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final SelectCode copy(int index) {
            return new SelectCode(index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectCode) && this.index == ((SelectCode) other).index;
        }

        public final int getIndex() {
            return this.index;
        }

        public int hashCode() {
            return Integer.hashCode(this.index);
        }

        public String toString() {
            return Transition$$ExternalSyntheticLambda2.m(this.index, "SelectCode(index=", CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewAction.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$SkipQrCode;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SkipQrCode implements SmartPackageViewAction {
        public static final int $stable = 0;
        public static final SkipQrCode INSTANCE = new SkipQrCode();

        private SkipQrCode() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SkipQrCode);
        }

        public int hashCode() {
            return -847801159;
        }

        public String toString() {
            return "SkipQrCode";
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewAction.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$SkipQrCodeFromMenu;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SkipQrCodeFromMenu implements SmartPackageViewAction {
        public static final int $stable = 0;
        public static final SkipQrCodeFromMenu INSTANCE = new SkipQrCodeFromMenu();

        private SkipQrCodeFromMenu() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SkipQrCodeFromMenu);
        }

        public int hashCode() {
            return -708908030;
        }

        public String toString() {
            return "SkipQrCodeFromMenu";
        }
    }

    /* JADX INFO: compiled from: SmartPackageViewAction.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction$ViewInstructions;", "Lcom/amazon/rabbit/smartpackage/bric/SmartPackageViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ViewInstructions implements SmartPackageViewAction {
        public static final int $stable = 0;
        public static final ViewInstructions INSTANCE = new ViewInstructions();

        private ViewInstructions() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ViewInstructions);
        }

        public int hashCode() {
            return -1440114026;
        }

        public String toString() {
            return "ViewInstructions";
        }
    }
}
