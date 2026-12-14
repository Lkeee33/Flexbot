package com.amazon.rabbit.android.onroad.presentation.reviewsummary.exchangereviewsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewExchangeDeliverySummaryInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/exchangereviewsummary/ReviewExchangeDeliverySummaryViewState;", "", "<init>", "()V", "Idle", "DisplayingWork", "Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/exchangereviewsummary/ReviewExchangeDeliverySummaryViewState$DisplayingWork;", "Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/exchangereviewsummary/ReviewExchangeDeliverySummaryViewState$Idle;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewExchangeDeliverySummaryViewState {

    /* JADX INFO: compiled from: ReviewExchangeDeliverySummaryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/exchangereviewsummary/ReviewExchangeDeliverySummaryViewState$DisplayingWork;", "Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/exchangereviewsummary/ReviewExchangeDeliverySummaryViewState;", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "<init>", "(Lcom/amazon/treeadapter/TreeNode;)V", "getRootNode$RabbitAndroidOnRoad_release", "()Lcom/amazon/treeadapter/TreeNode;", "component1", "component1$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DisplayingWork extends ReviewExchangeDeliverySummaryViewState {
        private final TreeNode rootNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayingWork(TreeNode rootNode) {
            super(null);
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            this.rootNode = rootNode;
        }

        public static /* synthetic */ DisplayingWork copy$default(DisplayingWork displayingWork, TreeNode treeNode, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = displayingWork.rootNode;
            }
            return displayingWork.copy(treeNode);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        public final DisplayingWork copy(TreeNode rootNode) {
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            return new DisplayingWork(rootNode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingWork) && Intrinsics.areEqual(this.rootNode, ((DisplayingWork) other).rootNode);
        }

        public final TreeNode getRootNode$RabbitAndroidOnRoad_release() {
            return this.rootNode;
        }

        public int hashCode() {
            return this.rootNode.hashCode();
        }

        public String toString() {
            return "DisplayingWork(rootNode=" + this.rootNode + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ReviewExchangeDeliverySummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/exchangereviewsummary/ReviewExchangeDeliverySummaryViewState$Idle;", "Lcom/amazon/rabbit/android/onroad/presentation/reviewsummary/exchangereviewsummary/ReviewExchangeDeliverySummaryViewState;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends ReviewExchangeDeliverySummaryViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    private ReviewExchangeDeliverySummaryViewState() {
    }

    public /* synthetic */ ReviewExchangeDeliverySummaryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
