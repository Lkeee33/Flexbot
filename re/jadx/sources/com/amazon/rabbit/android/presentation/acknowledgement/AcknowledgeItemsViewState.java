package com.amazon.rabbit.android.presentation.acknowledgement;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcknowledgeItemsInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsViewState;", "", "<init>", "()V", "Empty", "Setup", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsViewState$Empty;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsViewState$Setup;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AcknowledgeItemsViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AcknowledgeItemsInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsViewState$Empty;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends AcknowledgeItemsViewState {
        public static final int $stable = 0;
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AcknowledgeItemsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsViewState$Setup;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsViewState;", "headerText", "", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "primaryButtonText", "<init>", "(Ljava/lang/String;Lcom/amazon/treeadapter/TreeNode;Ljava/lang/String;)V", "getHeaderText$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "getRootNode$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/treeadapter/TreeNode;", "getPrimaryButtonText$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends AcknowledgeItemsViewState {
        public static final int $stable = 8;
        private final String headerText;
        private final String primaryButtonText;
        private final TreeNode rootNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(String headerText, TreeNode rootNode, String primaryButtonText) {
            super(null);
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            this.headerText = headerText;
            this.rootNode = rootNode;
            this.primaryButtonText = primaryButtonText;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, String str, TreeNode treeNode, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = setup.headerText;
            }
            if ((i2 & 2) != 0) {
                treeNode = setup.rootNode;
            }
            if ((i2 & 4) != 0) {
                str2 = setup.primaryButtonText;
            }
            return setup.copy(str, treeNode, str2);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getHeaderText() {
            return this.headerText;
        }

        /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        public final Setup copy(String headerText, TreeNode rootNode, String primaryButtonText) {
            Intrinsics.checkNotNullParameter(headerText, "headerText");
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(primaryButtonText, "primaryButtonText");
            return new Setup(headerText, rootNode, primaryButtonText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.headerText, setup.headerText) && Intrinsics.areEqual(this.rootNode, setup.rootNode) && Intrinsics.areEqual(this.primaryButtonText, setup.primaryButtonText);
        }

        public final String getHeaderText$app_StandaloneDefaultPermProdRelease() {
            return this.headerText;
        }

        public final String getPrimaryButtonText$app_StandaloneDefaultPermProdRelease() {
            return this.primaryButtonText;
        }

        public final TreeNode getRootNode$app_StandaloneDefaultPermProdRelease() {
            return this.rootNode;
        }

        public int hashCode() {
            return this.primaryButtonText.hashCode() + ((this.rootNode.hashCode() + (this.headerText.hashCode() * 31)) * 31);
        }

        public String toString() {
            String str = this.headerText;
            TreeNode treeNode = this.rootNode;
            String str2 = this.primaryButtonText;
            StringBuilder sb = new StringBuilder("Setup(headerText=");
            sb.append(str);
            sb.append(", rootNode=");
            sb.append(treeNode);
            sb.append(", primaryButtonText=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private AcknowledgeItemsViewState() {
    }

    public /* synthetic */ AcknowledgeItemsViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
