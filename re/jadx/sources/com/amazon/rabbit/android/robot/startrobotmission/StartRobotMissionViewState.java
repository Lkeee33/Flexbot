package com.amazon.rabbit.android.robot.startrobotmission;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionViewState;", "", "<init>", "()V", "Idle", "RenderingSteps", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionViewState$Idle;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionViewState$RenderingSteps;", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StartRobotMissionViewState {

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionViewState$Idle;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends StartRobotMissionViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -266852362;
        }

        public String toString() {
            return "Idle";
        }
    }

    /* JADX INFO: compiled from: StartRobotMissionInteractor.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionViewState$RenderingSteps;", "Lcom/amazon/rabbit/android/robot/startrobotmission/StartRobotMissionViewState;", "addressLine", "", "addressName", "packageRoot", "Lcom/amazon/treeadapter/TreeNode;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/treeadapter/TreeNode;)V", "getAddressLine", "()Ljava/lang/String;", "getAddressName", "getPackageRoot", "()Lcom/amazon/treeadapter/TreeNode;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRobotDelivery-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RenderingSteps extends StartRobotMissionViewState {
        private final String addressLine;
        private final String addressName;
        private final TreeNode packageRoot;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RenderingSteps(String addressLine, String addressName, TreeNode packageRoot) {
            super(null);
            Intrinsics.checkNotNullParameter(addressLine, "addressLine");
            Intrinsics.checkNotNullParameter(addressName, "addressName");
            Intrinsics.checkNotNullParameter(packageRoot, "packageRoot");
            this.addressLine = addressLine;
            this.addressName = addressName;
            this.packageRoot = packageRoot;
        }

        public static /* synthetic */ RenderingSteps copy$default(RenderingSteps renderingSteps, String str, String str2, TreeNode treeNode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = renderingSteps.addressLine;
            }
            if ((i2 & 2) != 0) {
                str2 = renderingSteps.addressName;
            }
            if ((i2 & 4) != 0) {
                treeNode = renderingSteps.packageRoot;
            }
            return renderingSteps.copy(str, str2, treeNode);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddressLine() {
            return this.addressLine;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAddressName() {
            return this.addressName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TreeNode getPackageRoot() {
            return this.packageRoot;
        }

        public final RenderingSteps copy(String addressLine, String addressName, TreeNode packageRoot) {
            Intrinsics.checkNotNullParameter(addressLine, "addressLine");
            Intrinsics.checkNotNullParameter(addressName, "addressName");
            Intrinsics.checkNotNullParameter(packageRoot, "packageRoot");
            return new RenderingSteps(addressLine, addressName, packageRoot);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RenderingSteps)) {
                return false;
            }
            RenderingSteps renderingSteps = (RenderingSteps) other;
            return Intrinsics.areEqual(this.addressLine, renderingSteps.addressLine) && Intrinsics.areEqual(this.addressName, renderingSteps.addressName) && Intrinsics.areEqual(this.packageRoot, renderingSteps.packageRoot);
        }

        public final String getAddressLine() {
            return this.addressLine;
        }

        public final String getAddressName() {
            return this.addressName;
        }

        public final TreeNode getPackageRoot() {
            return this.packageRoot;
        }

        public int hashCode() {
            return this.packageRoot.hashCode() + c$$ExternalSyntheticOutline0.m(this.addressLine.hashCode() * 31, 31, this.addressName);
        }

        public String toString() {
            String str = this.addressLine;
            String str2 = this.addressName;
            TreeNode treeNode = this.packageRoot;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RenderingSteps(addressLine=", str, ", addressName=", str2, ", packageRoot=");
            sbM.append(treeNode);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    private StartRobotMissionViewState() {
    }

    public /* synthetic */ StartRobotMissionViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
