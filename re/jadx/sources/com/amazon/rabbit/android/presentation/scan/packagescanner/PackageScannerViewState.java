package com.amazon.rabbit.android.presentation.scan.packagescanner;

import a.c$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageScannerInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState;", "", "<init>", "()V", "Empty", "Setup", "Scanning", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState$Empty;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState$Scanning;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState$Setup;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackageScannerViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PackageScannerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState$Empty;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends PackageScannerViewState {
        public static final int $stable = 0;
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PackageScannerInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState$Scanning;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState;", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "primaryButtonText", "", "isPrimaryButtonVisible", "", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Ljava/lang/String;Z)V", "getRootNode", "()Lcom/amazon/treeadapter/TreeNode;", "getPrimaryButtonText", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Scanning extends PackageScannerViewState {
        public static final int $stable = 8;
        private final boolean isPrimaryButtonVisible;
        private final String primaryButtonText;
        private final TreeNode rootNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Scanning(TreeNode rootNode, String primaryButtonText, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            this.rootNode = rootNode;
            this.primaryButtonText = primaryButtonText;
            this.isPrimaryButtonVisible = z2;
        }

        public static /* synthetic */ Scanning copy$default(Scanning scanning, TreeNode treeNode, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = scanning.rootNode;
            }
            if ((i2 & 2) != 0) {
                str = scanning.primaryButtonText;
            }
            if ((i2 & 4) != 0) {
                z2 = scanning.isPrimaryButtonVisible;
            }
            return scanning.copy(treeNode, str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsPrimaryButtonVisible() {
            return this.isPrimaryButtonVisible;
        }

        public final Scanning copy(TreeNode rootNode, String primaryButtonText, boolean isPrimaryButtonVisible) {
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            return new Scanning(rootNode, primaryButtonText, isPrimaryButtonVisible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scanning)) {
                return false;
            }
            Scanning scanning = (Scanning) other;
            return Intrinsics.areEqual(this.rootNode, scanning.rootNode) && Intrinsics.areEqual(this.primaryButtonText, scanning.primaryButtonText) && this.isPrimaryButtonVisible == scanning.isPrimaryButtonVisible;
        }

        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPrimaryButtonVisible) + c$$ExternalSyntheticOutline0.m(this.rootNode.hashCode() * 31, 31, this.primaryButtonText);
        }

        public final boolean isPrimaryButtonVisible() {
            return this.isPrimaryButtonVisible;
        }

        public String toString() {
            TreeNode treeNode = this.rootNode;
            String str = this.primaryButtonText;
            boolean z2 = this.isPrimaryButtonVisible;
            StringBuilder sb = new StringBuilder("Scanning(rootNode=");
            sb.append(treeNode);
            sb.append(", primaryButtonText=");
            sb.append(str);
            sb.append(", isPrimaryButtonVisible=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: PackageScannerInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/scan/packagescanner/PackageScannerViewState;", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "primaryButtonText", "", "isPrimaryButtonVisible", "", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Ljava/lang/String;Z)V", "getRootNode", "()Lcom/amazon/treeadapter/TreeNode;", "getPrimaryButtonText", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends PackageScannerViewState {
        public static final int $stable = 8;
        private final boolean isPrimaryButtonVisible;
        private final String primaryButtonText;
        private final TreeNode rootNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(TreeNode rootNode, String primaryButtonText, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            this.rootNode = rootNode;
            this.primaryButtonText = primaryButtonText;
            this.isPrimaryButtonVisible = z2;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, TreeNode treeNode, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = setup.rootNode;
            }
            if ((i2 & 2) != 0) {
                str = setup.primaryButtonText;
            }
            if ((i2 & 4) != 0) {
                z2 = setup.isPrimaryButtonVisible;
            }
            return setup.copy(treeNode, str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsPrimaryButtonVisible() {
            return this.isPrimaryButtonVisible;
        }

        public final Setup copy(TreeNode rootNode, String primaryButtonText, boolean isPrimaryButtonVisible) {
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            return new Setup(rootNode, primaryButtonText, isPrimaryButtonVisible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.rootNode, setup.rootNode) && Intrinsics.areEqual(this.primaryButtonText, setup.primaryButtonText) && this.isPrimaryButtonVisible == setup.isPrimaryButtonVisible;
        }

        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPrimaryButtonVisible) + c$$ExternalSyntheticOutline0.m(this.rootNode.hashCode() * 31, 31, this.primaryButtonText);
        }

        public final boolean isPrimaryButtonVisible() {
            return this.isPrimaryButtonVisible;
        }

        public String toString() {
            TreeNode treeNode = this.rootNode;
            String str = this.primaryButtonText;
            boolean z2 = this.isPrimaryButtonVisible;
            StringBuilder sb = new StringBuilder("Setup(rootNode=");
            sb.append(treeNode);
            sb.append(", primaryButtonText=");
            sb.append(str);
            sb.append(", isPrimaryButtonVisible=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private PackageScannerViewState() {
    }

    public /* synthetic */ PackageScannerViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
