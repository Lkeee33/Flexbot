package com.amazon.rabbit.android.securedelivery.reviewsummary;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewSecureDeliverySummaryInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/reviewsummary/ReviewSecureDeliverySummaryViewState;", "", "<init>", "()V", "Empty", "Display", "Lcom/amazon/rabbit/android/securedelivery/reviewsummary/ReviewSecureDeliverySummaryViewState$Display;", "Lcom/amazon/rabbit/android/securedelivery/reviewsummary/ReviewSecureDeliverySummaryViewState$Empty;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReviewSecureDeliverySummaryViewState {

    /* JADX INFO: compiled from: ReviewSecureDeliverySummaryInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0013J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/reviewsummary/ReviewSecureDeliverySummaryViewState$Display;", "Lcom/amazon/rabbit/android/securedelivery/reviewsummary/ReviewSecureDeliverySummaryViewState;", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "addressFirstLine", "", "addressName", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Ljava/lang/String;Ljava/lang/String;)V", "getRootNode$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/treeadapter/TreeNode;", "getAddressFirstLine$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getAddressName$RabbitAndroidSecureDelivery_release", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Display extends ReviewSecureDeliverySummaryViewState {
        private final String addressFirstLine;
        private final String addressName;
        private final TreeNode rootNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Display(TreeNode rootNode, String addressFirstLine, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(addressFirstLine, "addressFirstLine");
            this.rootNode = rootNode;
            this.addressFirstLine = addressFirstLine;
            this.addressName = str;
        }

        public static /* synthetic */ Display copy$default(Display display, TreeNode treeNode, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = display.rootNode;
            }
            if ((i2 & 2) != 0) {
                str = display.addressFirstLine;
            }
            if ((i2 & 4) != 0) {
                str2 = display.addressName;
            }
            return display.copy(treeNode, str, str2);
        }

        /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        /* JADX INFO: renamed from: component2$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final String getAddressFirstLine() {
            return this.addressFirstLine;
        }

        /* JADX INFO: renamed from: component3$RabbitAndroidSecureDelivery_release, reason: from getter */
        public final String getAddressName() {
            return this.addressName;
        }

        public final Display copy(TreeNode rootNode, String addressFirstLine, String addressName) {
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(addressFirstLine, "addressFirstLine");
            return new Display(rootNode, addressFirstLine, addressName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Display)) {
                return false;
            }
            Display display = (Display) other;
            return Intrinsics.areEqual(this.rootNode, display.rootNode) && Intrinsics.areEqual(this.addressFirstLine, display.addressFirstLine) && Intrinsics.areEqual(this.addressName, display.addressName);
        }

        public final String getAddressFirstLine$RabbitAndroidSecureDelivery_release() {
            return this.addressFirstLine;
        }

        public final String getAddressName$RabbitAndroidSecureDelivery_release() {
            return this.addressName;
        }

        public final TreeNode getRootNode$RabbitAndroidSecureDelivery_release() {
            return this.rootNode;
        }

        public int hashCode() {
            int iM = c$$ExternalSyntheticOutline0.m(this.rootNode.hashCode() * 31, 31, this.addressFirstLine);
            String str = this.addressName;
            return iM + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            TreeNode treeNode = this.rootNode;
            String str = this.addressFirstLine;
            String str2 = this.addressName;
            StringBuilder sb = new StringBuilder("Display(rootNode=");
            sb.append(treeNode);
            sb.append(", addressFirstLine=");
            sb.append(str);
            sb.append(", addressName=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: ReviewSecureDeliverySummaryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/reviewsummary/ReviewSecureDeliverySummaryViewState$Empty;", "Lcom/amazon/rabbit/android/securedelivery/reviewsummary/ReviewSecureDeliverySummaryViewState;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends ReviewSecureDeliverySummaryViewState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    private ReviewSecureDeliverySummaryViewState() {
    }

    public /* synthetic */ ReviewSecureDeliverySummaryViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
