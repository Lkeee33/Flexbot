package com.amazon.rabbit.android.onroad.core.presentoverview;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentOverviewContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/presentoverview/PresentOverviewContract;", "", "title", "", "header", "infoDetails", "Lcom/amazon/rabbit/android/onroad/core/presentoverview/PresentOverviewInfo;", "primaryButtonTitle", "packageRootNode", "Lcom/amazon/treeadapter/TreeNode;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/presentoverview/PresentOverviewInfo;Ljava/lang/String;Lcom/amazon/treeadapter/TreeNode;)V", "getTitle", "()Ljava/lang/String;", "getHeader", "getInfoDetails", "()Lcom/amazon/rabbit/android/onroad/core/presentoverview/PresentOverviewInfo;", "getPrimaryButtonTitle", "getPackageRootNode", "()Lcom/amazon/treeadapter/TreeNode;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PresentOverviewContract {
    private final String header;
    private final PresentOverviewInfo infoDetails;
    private final TreeNode packageRootNode;
    private final String primaryButtonTitle;
    private final String title;

    public PresentOverviewContract(String title, String header, PresentOverviewInfo presentOverviewInfo, String primaryButtonTitle, TreeNode packageRootNode) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        Intrinsics.checkNotNullParameter(packageRootNode, "packageRootNode");
        this.title = title;
        this.header = header;
        this.infoDetails = presentOverviewInfo;
        this.primaryButtonTitle = primaryButtonTitle;
        this.packageRootNode = packageRootNode;
    }

    public static /* synthetic */ PresentOverviewContract copy$default(PresentOverviewContract presentOverviewContract, String str, String str2, PresentOverviewInfo presentOverviewInfo, String str3, TreeNode treeNode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = presentOverviewContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = presentOverviewContract.header;
        }
        if ((i2 & 4) != 0) {
            presentOverviewInfo = presentOverviewContract.infoDetails;
        }
        if ((i2 & 8) != 0) {
            str3 = presentOverviewContract.primaryButtonTitle;
        }
        if ((i2 & 16) != 0) {
            treeNode = presentOverviewContract.packageRootNode;
        }
        TreeNode treeNode2 = treeNode;
        PresentOverviewInfo presentOverviewInfo2 = presentOverviewInfo;
        return presentOverviewContract.copy(str, str2, presentOverviewInfo2, str3, treeNode2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PresentOverviewInfo getInfoDetails() {
        return this.infoDetails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TreeNode getPackageRootNode() {
        return this.packageRootNode;
    }

    public final PresentOverviewContract copy(String title, String header, PresentOverviewInfo infoDetails, String primaryButtonTitle, TreeNode packageRootNode) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        Intrinsics.checkNotNullParameter(packageRootNode, "packageRootNode");
        return new PresentOverviewContract(title, header, infoDetails, primaryButtonTitle, packageRootNode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentOverviewContract)) {
            return false;
        }
        PresentOverviewContract presentOverviewContract = (PresentOverviewContract) other;
        return Intrinsics.areEqual(this.title, presentOverviewContract.title) && Intrinsics.areEqual(this.header, presentOverviewContract.header) && Intrinsics.areEqual(this.infoDetails, presentOverviewContract.infoDetails) && Intrinsics.areEqual(this.primaryButtonTitle, presentOverviewContract.primaryButtonTitle) && Intrinsics.areEqual(this.packageRootNode, presentOverviewContract.packageRootNode);
    }

    public final String getHeader() {
        return this.header;
    }

    public final PresentOverviewInfo getInfoDetails() {
        return this.infoDetails;
    }

    public final TreeNode getPackageRootNode() {
        return this.packageRootNode;
    }

    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.header);
        PresentOverviewInfo presentOverviewInfo = this.infoDetails;
        return this.packageRootNode.hashCode() + c$$ExternalSyntheticOutline0.m((iM + (presentOverviewInfo == null ? 0 : presentOverviewInfo.hashCode())) * 31, 31, this.primaryButtonTitle);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.header;
        PresentOverviewInfo presentOverviewInfo = this.infoDetails;
        String str3 = this.primaryButtonTitle;
        TreeNode treeNode = this.packageRootNode;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PresentOverviewContract(title=", str, ", header=", str2, ", infoDetails=");
        sbM.append(presentOverviewInfo);
        sbM.append(", primaryButtonTitle=");
        sbM.append(str3);
        sbM.append(", packageRootNode=");
        sbM.append(treeNode);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
