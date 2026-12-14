package com.amazon.rabbit.android.lasthundredyards.presentation.gather;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GatherPackageInteractor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/gather/GatherPackagesViewState;", "", "<init>", "()V", "GatherEaseViewReady", "Init", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/gather/GatherPackagesViewState$GatherEaseViewReady;", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/gather/GatherPackagesViewState$Init;", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class GatherPackagesViewState {

    /* JADX INFO: compiled from: GatherPackageInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/gather/GatherPackagesViewState$GatherEaseViewReady;", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/gather/GatherPackagesViewState;", "packageCount", "", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "<init>", "(ILcom/amazon/treeadapter/TreeNode;)V", "getPackageCount", "()I", "getRootNode", "()Lcom/amazon/treeadapter/TreeNode;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GatherEaseViewReady extends GatherPackagesViewState {
        private final int packageCount;
        private final TreeNode rootNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GatherEaseViewReady(int i2, TreeNode rootNode) {
            super(null);
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            this.packageCount = i2;
            this.rootNode = rootNode;
        }

        public /* synthetic */ GatherEaseViewReady(int i2, TreeNode treeNode, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2, (i3 & 2) != 0 ? new TreeNode(null, false, false, null, 15, null) : treeNode);
        }

        public static /* synthetic */ GatherEaseViewReady copy$default(GatherEaseViewReady gatherEaseViewReady, int i2, TreeNode treeNode, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = gatherEaseViewReady.packageCount;
            }
            if ((i3 & 2) != 0) {
                treeNode = gatherEaseViewReady.rootNode;
            }
            return gatherEaseViewReady.copy(i2, treeNode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPackageCount() {
            return this.packageCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        public final GatherEaseViewReady copy(int packageCount, TreeNode rootNode) {
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            return new GatherEaseViewReady(packageCount, rootNode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GatherEaseViewReady)) {
                return false;
            }
            GatherEaseViewReady gatherEaseViewReady = (GatherEaseViewReady) other;
            return this.packageCount == gatherEaseViewReady.packageCount && Intrinsics.areEqual(this.rootNode, gatherEaseViewReady.rootNode);
        }

        public final int getPackageCount() {
            return this.packageCount;
        }

        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        public int hashCode() {
            return this.rootNode.hashCode() + (Integer.hashCode(this.packageCount) * 31);
        }

        public String toString() {
            return "GatherEaseViewReady(packageCount=" + this.packageCount + ", rootNode=" + this.rootNode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: GatherPackageInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/gather/GatherPackagesViewState$Init;", "Lcom/amazon/rabbit/android/lasthundredyards/presentation/gather/GatherPackagesViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Init extends GatherPackagesViewState {
        public static final Init INSTANCE = new Init();

        private Init() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Init);
        }

        public int hashCode() {
            return -825642032;
        }

        public String toString() {
            return "Init";
        }
    }

    private GatherPackagesViewState() {
    }

    public /* synthetic */ GatherPackagesViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
