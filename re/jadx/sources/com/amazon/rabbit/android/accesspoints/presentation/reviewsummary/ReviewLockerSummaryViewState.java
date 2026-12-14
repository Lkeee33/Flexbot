package com.amazon.rabbit.android.accesspoints.presentation.reviewsummary;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewLockerSummaryInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewLockerSummaryViewState;", "", "<init>", "()V", "Idle", "DisplayingWork", "Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewLockerSummaryViewState$DisplayingWork;", "Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewLockerSummaryViewState$Idle;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewLockerSummaryViewState {

    /* JADX INFO: compiled from: ReviewLockerSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0017J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewLockerSummaryViewState$DisplayingWork;", "Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewLockerSummaryViewState;", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "addressName", "", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_STREET_ADDRESS, "label", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRootNode$RabbitAndroidAccessPoints_release", "()Lcom/amazon/treeadapter/TreeNode;", "getAddressName$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getStreetAddress$RabbitAndroidAccessPoints_release", "getLabel$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayingWork extends ReviewLockerSummaryViewState {
        private final String addressName;
        private final String label;
        private final TreeNode rootNode;
        private final String streetAddress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayingWork(TreeNode rootNode, String str, String streetAddress, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(streetAddress, "streetAddress");
            this.rootNode = rootNode;
            this.addressName = str;
            this.streetAddress = streetAddress;
            this.label = str2;
        }

        public static /* synthetic */ DisplayingWork copy$default(DisplayingWork displayingWork, TreeNode treeNode, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = displayingWork.rootNode;
            }
            if ((i2 & 2) != 0) {
                str = displayingWork.addressName;
            }
            if ((i2 & 4) != 0) {
                str2 = displayingWork.streetAddress;
            }
            if ((i2 & 8) != 0) {
                str3 = displayingWork.label;
            }
            return displayingWork.copy(treeNode, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
        public final String getAddressName() {
            return this.addressName;
        }

        /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
        public final String getStreetAddress() {
            return this.streetAddress;
        }

        /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final DisplayingWork copy(TreeNode rootNode, String addressName, String streetAddress, String label) {
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(streetAddress, "streetAddress");
            return new DisplayingWork(rootNode, addressName, streetAddress, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayingWork)) {
                return false;
            }
            DisplayingWork displayingWork = (DisplayingWork) other;
            return Intrinsics.areEqual(this.rootNode, displayingWork.rootNode) && Intrinsics.areEqual(this.addressName, displayingWork.addressName) && Intrinsics.areEqual(this.streetAddress, displayingWork.streetAddress) && Intrinsics.areEqual(this.label, displayingWork.label);
        }

        public final String getAddressName$RabbitAndroidAccessPoints_release() {
            return this.addressName;
        }

        public final String getLabel$RabbitAndroidAccessPoints_release() {
            return this.label;
        }

        public final TreeNode getRootNode$RabbitAndroidAccessPoints_release() {
            return this.rootNode;
        }

        public final String getStreetAddress$RabbitAndroidAccessPoints_release() {
            return this.streetAddress;
        }

        public int hashCode() {
            int iHashCode = this.rootNode.hashCode() * 31;
            String str = this.addressName;
            int iM = c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.streetAddress);
            String str2 = this.label;
            return iM + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            TreeNode treeNode = this.rootNode;
            String str = this.addressName;
            String str2 = this.streetAddress;
            String str3 = this.label;
            StringBuilder sb = new StringBuilder("DisplayingWork(rootNode=");
            sb.append(treeNode);
            sb.append(", addressName=");
            sb.append(str);
            sb.append(", streetAddress=");
            return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", label=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ReviewLockerSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewLockerSummaryViewState$Idle;", "Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewLockerSummaryViewState;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends ReviewLockerSummaryViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    private ReviewLockerSummaryViewState() {
    }

    public /* synthetic */ ReviewLockerSummaryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
