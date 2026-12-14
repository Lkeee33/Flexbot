package com.amazon.rabbit.android.accesspoints.presentation.packageconfirmation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageConfirmationInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationState;", "", "<init>", "()V", "Initial", "Setup", "Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationState$Initial;", "Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationState$Setup;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackageConfirmationState {

    /* JADX INFO: compiled from: PackageConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationState$Initial;", "Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationState;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Initial extends PackageConfirmationState {
        public static final Initial INSTANCE = new Initial();

        private Initial() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PackageConfirmationInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationState$Setup;", "Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationState;", "treeNode", "Lcom/amazon/treeadapter/TreeNode;", "confirmButtonText", "", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Ljava/lang/String;)V", "getTreeNode", "()Lcom/amazon/treeadapter/TreeNode;", "getConfirmButtonText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends PackageConfirmationState {
        private final String confirmButtonText;
        private final TreeNode treeNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(TreeNode treeNode, String confirmButtonText) {
            super(null);
            Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
            this.treeNode = treeNode;
            this.confirmButtonText = confirmButtonText;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, TreeNode treeNode, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = setup.treeNode;
            }
            if ((i2 & 2) != 0) {
                str = setup.confirmButtonText;
            }
            return setup.copy(treeNode, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TreeNode getTreeNode() {
            return this.treeNode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getConfirmButtonText() {
            return this.confirmButtonText;
        }

        public final Setup copy(TreeNode treeNode, String confirmButtonText) {
            Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
            return new Setup(treeNode, confirmButtonText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.treeNode, setup.treeNode) && Intrinsics.areEqual(this.confirmButtonText, setup.confirmButtonText);
        }

        public final String getConfirmButtonText() {
            return this.confirmButtonText;
        }

        public final TreeNode getTreeNode() {
            return this.treeNode;
        }

        public int hashCode() {
            return this.confirmButtonText.hashCode() + (this.treeNode.hashCode() * 31);
        }

        public String toString() {
            return "Setup(treeNode=" + this.treeNode + ", confirmButtonText=" + this.confirmButtonText + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PackageConfirmationState() {
    }

    public /* synthetic */ PackageConfirmationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
