package com.amazon.rabbit.android.onroad.presentation.scanpackages;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPackagesInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesViewState;", "", "<init>", "()V", "Initial", "Idle", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesViewState$Idle;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesViewState$Initial;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ScanPackagesViewState {

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesViewState$Idle;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesViewState;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends ScanPackagesViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ScanPackagesInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesViewState$Initial;", "Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/ScanPackagesViewState;", "root", "Lcom/amazon/treeadapter/TreeNode;", "isCardless", "", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Z)V", "getRoot", "()Lcom/amazon/treeadapter/TreeNode;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initial extends ScanPackagesViewState {
        private final boolean isCardless;
        private final TreeNode root;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initial(TreeNode root, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(root, "root");
            this.root = root;
            this.isCardless = z2;
        }

        public static /* synthetic */ Initial copy$default(Initial initial, TreeNode treeNode, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = initial.root;
            }
            if ((i2 & 2) != 0) {
                z2 = initial.isCardless;
            }
            return initial.copy(treeNode, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TreeNode getRoot() {
            return this.root;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsCardless() {
            return this.isCardless;
        }

        public final Initial copy(TreeNode root, boolean isCardless) {
            Intrinsics.checkNotNullParameter(root, "root");
            return new Initial(root, isCardless);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initial)) {
                return false;
            }
            Initial initial = (Initial) other;
            return Intrinsics.areEqual(this.root, initial.root) && this.isCardless == initial.isCardless;
        }

        public final TreeNode getRoot() {
            return this.root;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isCardless) + (this.root.hashCode() * 31);
        }

        public final boolean isCardless() {
            return this.isCardless;
        }

        public String toString() {
            return "Initial(root=" + this.root + ", isCardless=" + this.isCardless + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ScanPackagesViewState() {
    }

    public /* synthetic */ ScanPackagesViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
