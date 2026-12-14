package com.amazon.rabbit.android.accesspoints.presentation.packageconfirmation;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageConfirmationContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/packageconfirmation/PackageConfirmationContract;", "", "packageTreeNode", "Lcom/amazon/treeadapter/TreeNode;", "confirmButtonText", "", "onConfirm", "Lkotlin/Function0;", "", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getPackageTreeNode", "()Lcom/amazon/treeadapter/TreeNode;", "getConfirmButtonText", "()Ljava/lang/String;", "getOnConfirm", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageConfirmationContract {
    private final String confirmButtonText;
    private final Function0<Unit> onConfirm;
    private final TreeNode packageTreeNode;

    public PackageConfirmationContract(TreeNode packageTreeNode, String confirmButtonText, Function0<Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(packageTreeNode, "packageTreeNode");
        Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        this.packageTreeNode = packageTreeNode;
        this.confirmButtonText = confirmButtonText;
        this.onConfirm = onConfirm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackageConfirmationContract copy$default(PackageConfirmationContract packageConfirmationContract, TreeNode treeNode, String str, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            treeNode = packageConfirmationContract.packageTreeNode;
        }
        if ((i2 & 2) != 0) {
            str = packageConfirmationContract.confirmButtonText;
        }
        if ((i2 & 4) != 0) {
            function0 = packageConfirmationContract.onConfirm;
        }
        return packageConfirmationContract.copy(treeNode, str, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TreeNode getPackageTreeNode() {
        return this.packageTreeNode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    public final Function0<Unit> component3() {
        return this.onConfirm;
    }

    public final PackageConfirmationContract copy(TreeNode packageTreeNode, String confirmButtonText, Function0<Unit> onConfirm) {
        Intrinsics.checkNotNullParameter(packageTreeNode, "packageTreeNode");
        Intrinsics.checkNotNullParameter(confirmButtonText, "confirmButtonText");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        return new PackageConfirmationContract(packageTreeNode, confirmButtonText, onConfirm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageConfirmationContract)) {
            return false;
        }
        PackageConfirmationContract packageConfirmationContract = (PackageConfirmationContract) other;
        return Intrinsics.areEqual(this.packageTreeNode, packageConfirmationContract.packageTreeNode) && Intrinsics.areEqual(this.confirmButtonText, packageConfirmationContract.confirmButtonText) && Intrinsics.areEqual(this.onConfirm, packageConfirmationContract.onConfirm);
    }

    public final String getConfirmButtonText() {
        return this.confirmButtonText;
    }

    public final Function0<Unit> getOnConfirm() {
        return this.onConfirm;
    }

    public final TreeNode getPackageTreeNode() {
        return this.packageTreeNode;
    }

    public int hashCode() {
        return this.onConfirm.hashCode() + c$$ExternalSyntheticOutline0.m(this.packageTreeNode.hashCode() * 31, 31, this.confirmButtonText);
    }

    public String toString() {
        return "PackageConfirmationContract(packageTreeNode=" + this.packageTreeNode + ", confirmButtonText=" + this.confirmButtonText + ", onConfirm=" + this.onConfirm + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
