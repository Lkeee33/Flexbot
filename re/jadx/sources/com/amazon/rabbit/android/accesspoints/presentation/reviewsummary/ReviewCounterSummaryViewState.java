package com.amazon.rabbit.android.accesspoints.presentation.reviewsummary;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.autofill.HintConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewCounterSummaryInteractor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewCounterSummaryViewState;", "", "<init>", "()V", "Idle", "DisplayingWork", "Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewCounterSummaryViewState$DisplayingWork;", "Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewCounterSummaryViewState$Idle;", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewCounterSummaryViewState {

    /* JADX INFO: compiled from: ReviewCounterSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0013J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewCounterSummaryViewState$DisplayingWork;", "Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewCounterSummaryViewState;", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_STREET_ADDRESS, "", "storeName", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Ljava/lang/String;Ljava/lang/String;)V", "getRootNode$RabbitAndroidAccessPoints_release", "()Lcom/amazon/treeadapter/TreeNode;", "getStreetAddress$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getStoreName$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayingWork extends ReviewCounterSummaryViewState {
        private final TreeNode rootNode;
        private final String storeName;
        private final String streetAddress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayingWork(TreeNode rootNode, String streetAddress, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(streetAddress, "streetAddress");
            this.rootNode = rootNode;
            this.streetAddress = streetAddress;
            this.storeName = str;
        }

        public static /* synthetic */ DisplayingWork copy$default(DisplayingWork displayingWork, TreeNode treeNode, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = displayingWork.rootNode;
            }
            if ((i2 & 2) != 0) {
                str = displayingWork.streetAddress;
            }
            if ((i2 & 4) != 0) {
                str2 = displayingWork.storeName;
            }
            return displayingWork.copy(treeNode, str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
        public final String getStreetAddress() {
            return this.streetAddress;
        }

        /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
        public final String getStoreName() {
            return this.storeName;
        }

        public final DisplayingWork copy(TreeNode rootNode, String streetAddress, String storeName) {
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(streetAddress, "streetAddress");
            return new DisplayingWork(rootNode, streetAddress, storeName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayingWork)) {
                return false;
            }
            DisplayingWork displayingWork = (DisplayingWork) other;
            return Intrinsics.areEqual(this.rootNode, displayingWork.rootNode) && Intrinsics.areEqual(this.streetAddress, displayingWork.streetAddress) && Intrinsics.areEqual(this.storeName, displayingWork.storeName);
        }

        public final TreeNode getRootNode$RabbitAndroidAccessPoints_release() {
            return this.rootNode;
        }

        public final String getStoreName$RabbitAndroidAccessPoints_release() {
            return this.storeName;
        }

        public final String getStreetAddress$RabbitAndroidAccessPoints_release() {
            return this.streetAddress;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.rootNode.hashCode() * 31, 31, this.streetAddress);
            String str = this.storeName;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            TreeNode treeNode = this.rootNode;
            String str = this.streetAddress;
            String str2 = this.storeName;
            StringBuilder sb = new StringBuilder("DisplayingWork(rootNode=");
            sb.append(treeNode);
            sb.append(", streetAddress=");
            sb.append(str);
            sb.append(", storeName=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ReviewCounterSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewCounterSummaryViewState$Idle;", "Lcom/amazon/rabbit/android/accesspoints/presentation/reviewsummary/ReviewCounterSummaryViewState;", "<init>", "()V", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends ReviewCounterSummaryViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    private ReviewCounterSummaryViewState() {
    }

    public /* synthetic */ ReviewCounterSummaryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
