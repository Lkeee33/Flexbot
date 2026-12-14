package com.amazon.rabbit.unifiedpickups.presentation.reviewsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewCustomerPickupSummaryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryViewState;", "", "<init>", "()V", "Idle", "DisplayingWork", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryViewState$DisplayingWork;", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryViewState$Idle;", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewCustomerPickupSummaryViewState {

    /* JADX INFO: compiled from: ReviewCustomerPickupSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u000e\u0010\u000e\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryViewState$DisplayingWork;", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryViewState;", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "hideHeader", "", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Z)V", "getRootNode$RabbitUnifiedPickups_Kotlin_release", "()Lcom/amazon/treeadapter/TreeNode;", "getHideHeader$RabbitUnifiedPickups_Kotlin_release", "()Z", "component1", "component1$RabbitUnifiedPickups_Kotlin_release", "component2", "component2$RabbitUnifiedPickups_Kotlin_release", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayingWork extends ReviewCustomerPickupSummaryViewState {
        private final boolean hideHeader;
        private final TreeNode rootNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayingWork(TreeNode rootNode, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            this.rootNode = rootNode;
            this.hideHeader = z2;
        }

        public /* synthetic */ DisplayingWork(TreeNode treeNode, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(treeNode, (i2 & 2) != 0 ? false : z2);
        }

        public static /* synthetic */ DisplayingWork copy$default(DisplayingWork displayingWork, TreeNode treeNode, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = displayingWork.rootNode;
            }
            if ((i2 & 2) != 0) {
                z2 = displayingWork.hideHeader;
            }
            return displayingWork.copy(treeNode, z2);
        }

        /* JADX INFO: renamed from: component1$RabbitUnifiedPickups_Kotlin_release, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        /* JADX INFO: renamed from: component2$RabbitUnifiedPickups_Kotlin_release, reason: from getter */
        public final boolean getHideHeader() {
            return this.hideHeader;
        }

        public final DisplayingWork copy(TreeNode rootNode, boolean hideHeader) {
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            return new DisplayingWork(rootNode, hideHeader);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayingWork)) {
                return false;
            }
            DisplayingWork displayingWork = (DisplayingWork) other;
            return Intrinsics.areEqual(this.rootNode, displayingWork.rootNode) && this.hideHeader == displayingWork.hideHeader;
        }

        public final boolean getHideHeader$RabbitUnifiedPickups_Kotlin_release() {
            return this.hideHeader;
        }

        public final TreeNode getRootNode$RabbitUnifiedPickups_Kotlin_release() {
            return this.rootNode;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hideHeader) + (this.rootNode.hashCode() * 31);
        }

        public String toString() {
            return "DisplayingWork(rootNode=" + this.rootNode + ", hideHeader=" + this.hideHeader + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ReviewCustomerPickupSummaryInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryViewState$Idle;", "Lcom/amazon/rabbit/unifiedpickups/presentation/reviewsummary/ReviewCustomerPickupSummaryViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitUnifiedPickups-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Idle extends ReviewCustomerPickupSummaryViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Idle);
        }

        public int hashCode() {
            return -1015750424;
        }

        public String toString() {
            return "Idle";
        }
    }

    private ReviewCustomerPickupSummaryViewState() {
    }

    public /* synthetic */ ReviewCustomerPickupSummaryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
