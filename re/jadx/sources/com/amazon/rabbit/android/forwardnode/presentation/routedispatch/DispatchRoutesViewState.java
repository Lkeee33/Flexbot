package com.amazon.rabbit.android.forwardnode.presentation.routedispatch;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DispatchRoutesInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState;", "", "<init>", "()V", "InitializeView", "Idle", "MarkRouteAsDispatched", "Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState$Idle;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState$InitializeView;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState$MarkRouteAsDispatched;", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DispatchRoutesViewState {

    /* JADX INFO: compiled from: DispatchRoutesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState$Idle;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends DispatchRoutesViewState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DispatchRoutesInteractor.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState$InitializeView;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState;", "rootNode", "Lcom/amazon/treeadapter/TreeNode;", "dispatchRouteResources", "Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRouteResources;", "<init>", "(Lcom/amazon/treeadapter/TreeNode;Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRouteResources;)V", "getRootNode", "()Lcom/amazon/treeadapter/TreeNode;", "getDispatchRouteResources", "()Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRouteResources;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitializeView extends DispatchRoutesViewState {
        private final DispatchRouteResources dispatchRouteResources;
        private final TreeNode rootNode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitializeView(TreeNode treeNode, DispatchRouteResources dispatchRouteResources) {
            super(null);
            Intrinsics.checkNotNullParameter(dispatchRouteResources, "dispatchRouteResources");
            this.rootNode = treeNode;
            this.dispatchRouteResources = dispatchRouteResources;
        }

        public static /* synthetic */ InitializeView copy$default(InitializeView initializeView, TreeNode treeNode, DispatchRouteResources dispatchRouteResources, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                treeNode = initializeView.rootNode;
            }
            if ((i2 & 2) != 0) {
                dispatchRouteResources = initializeView.dispatchRouteResources;
            }
            return initializeView.copy(treeNode, dispatchRouteResources);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DispatchRouteResources getDispatchRouteResources() {
            return this.dispatchRouteResources;
        }

        public final InitializeView copy(TreeNode rootNode, DispatchRouteResources dispatchRouteResources) {
            Intrinsics.checkNotNullParameter(dispatchRouteResources, "dispatchRouteResources");
            return new InitializeView(rootNode, dispatchRouteResources);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitializeView)) {
                return false;
            }
            InitializeView initializeView = (InitializeView) other;
            return Intrinsics.areEqual(this.rootNode, initializeView.rootNode) && Intrinsics.areEqual(this.dispatchRouteResources, initializeView.dispatchRouteResources);
        }

        public final DispatchRouteResources getDispatchRouteResources() {
            return this.dispatchRouteResources;
        }

        public final TreeNode getRootNode() {
            return this.rootNode;
        }

        public int hashCode() {
            TreeNode treeNode = this.rootNode;
            return this.dispatchRouteResources.hashCode() + ((treeNode == null ? 0 : treeNode.hashCode()) * 31);
        }

        public String toString() {
            return "InitializeView(rootNode=" + this.rootNode + ", dispatchRouteResources=" + this.dispatchRouteResources + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DispatchRoutesInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState$MarkRouteAsDispatched;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routedispatch/DispatchRoutesViewState;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MarkRouteAsDispatched extends DispatchRoutesViewState {
        public static final MarkRouteAsDispatched INSTANCE = new MarkRouteAsDispatched();

        private MarkRouteAsDispatched() {
            super(null);
        }
    }

    private DispatchRoutesViewState() {
    }

    public /* synthetic */ DispatchRoutesViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
