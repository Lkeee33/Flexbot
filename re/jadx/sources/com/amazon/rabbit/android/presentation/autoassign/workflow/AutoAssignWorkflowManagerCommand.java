package com.amazon.rabbit.android.presentation.autoassign.workflow;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.autoassign.AutoAssignContract;
import com.amazon.rabbit.android.presentation.autoassign.grocery.GroceryAutoAssignContract;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand;", "", "<init>", "()V", PickupPreReqMetricsDelegateImpl.FINISH, "DetachCurrentAttachedChildRouter", "AttachWaitingScreen", "AttachGroceryWaitingScreen", "AttachRouteReadyWithCart", "AttachRouteReadyWithoutCart", "AttachConfirmScanScreen", "LaunchCommingledRouteProgressScreen", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachConfirmScanScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachGroceryWaitingScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachRouteReadyWithCart;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachRouteReadyWithoutCart;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachWaitingScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$DetachCurrentAttachedChildRouter;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$Finish;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$LaunchCommingledRouteProgressScreen;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AutoAssignWorkflowManagerCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachConfirmScanScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand;", "contract", "Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;)V", "getContract", "()Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachConfirmScanScreen extends AutoAssignWorkflowManagerCommand {
        public static final int $stable = 0;
        private final AutoAssignContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachConfirmScanScreen(AutoAssignContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachConfirmScanScreen copy$default(AttachConfirmScanScreen attachConfirmScanScreen, AutoAssignContract autoAssignContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                autoAssignContract = attachConfirmScanScreen.contract;
            }
            return attachConfirmScanScreen.copy(autoAssignContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AutoAssignContract getContract() {
            return this.contract;
        }

        public final AttachConfirmScanScreen copy(AutoAssignContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachConfirmScanScreen(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachConfirmScanScreen) && Intrinsics.areEqual(this.contract, ((AttachConfirmScanScreen) other).contract);
        }

        public final AutoAssignContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachConfirmScanScreen(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachGroceryWaitingScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand;", "contract", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;)V", "getContract", "()Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachGroceryWaitingScreen extends AutoAssignWorkflowManagerCommand {
        public static final int $stable = 0;
        private final GroceryAutoAssignContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachGroceryWaitingScreen(GroceryAutoAssignContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachGroceryWaitingScreen copy$default(AttachGroceryWaitingScreen attachGroceryWaitingScreen, GroceryAutoAssignContract groceryAutoAssignContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                groceryAutoAssignContract = attachGroceryWaitingScreen.contract;
            }
            return attachGroceryWaitingScreen.copy(groceryAutoAssignContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GroceryAutoAssignContract getContract() {
            return this.contract;
        }

        public final AttachGroceryWaitingScreen copy(GroceryAutoAssignContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachGroceryWaitingScreen(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachGroceryWaitingScreen) && Intrinsics.areEqual(this.contract, ((AttachGroceryWaitingScreen) other).contract);
        }

        public final GroceryAutoAssignContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachGroceryWaitingScreen(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachRouteReadyWithCart;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand;", "contract", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;)V", "getContract", "()Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachRouteReadyWithCart extends AutoAssignWorkflowManagerCommand {
        public static final int $stable = 0;
        private final GroceryAutoAssignContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachRouteReadyWithCart(GroceryAutoAssignContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachRouteReadyWithCart copy$default(AttachRouteReadyWithCart attachRouteReadyWithCart, GroceryAutoAssignContract groceryAutoAssignContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                groceryAutoAssignContract = attachRouteReadyWithCart.contract;
            }
            return attachRouteReadyWithCart.copy(groceryAutoAssignContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GroceryAutoAssignContract getContract() {
            return this.contract;
        }

        public final AttachRouteReadyWithCart copy(GroceryAutoAssignContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachRouteReadyWithCart(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachRouteReadyWithCart) && Intrinsics.areEqual(this.contract, ((AttachRouteReadyWithCart) other).contract);
        }

        public final GroceryAutoAssignContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachRouteReadyWithCart(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachRouteReadyWithoutCart;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand;", "contract", "Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;)V", "getContract", "()Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachRouteReadyWithoutCart extends AutoAssignWorkflowManagerCommand {
        public static final int $stable = 0;
        private final GroceryAutoAssignContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachRouteReadyWithoutCart(GroceryAutoAssignContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachRouteReadyWithoutCart copy$default(AttachRouteReadyWithoutCart attachRouteReadyWithoutCart, GroceryAutoAssignContract groceryAutoAssignContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                groceryAutoAssignContract = attachRouteReadyWithoutCart.contract;
            }
            return attachRouteReadyWithoutCart.copy(groceryAutoAssignContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GroceryAutoAssignContract getContract() {
            return this.contract;
        }

        public final AttachRouteReadyWithoutCart copy(GroceryAutoAssignContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachRouteReadyWithoutCart(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachRouteReadyWithoutCart) && Intrinsics.areEqual(this.contract, ((AttachRouteReadyWithoutCart) other).contract);
        }

        public final GroceryAutoAssignContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachRouteReadyWithoutCart(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$AttachWaitingScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand;", "contract", "Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;)V", "getContract", "()Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachWaitingScreen extends AutoAssignWorkflowManagerCommand {
        public static final int $stable = 0;
        private final AutoAssignContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachWaitingScreen(AutoAssignContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachWaitingScreen copy$default(AttachWaitingScreen attachWaitingScreen, AutoAssignContract autoAssignContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                autoAssignContract = attachWaitingScreen.contract;
            }
            return attachWaitingScreen.copy(autoAssignContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AutoAssignContract getContract() {
            return this.contract;
        }

        public final AttachWaitingScreen copy(AutoAssignContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachWaitingScreen(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachWaitingScreen) && Intrinsics.areEqual(this.contract, ((AttachWaitingScreen) other).contract);
        }

        public final AutoAssignContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachWaitingScreen(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$DetachCurrentAttachedChildRouter;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachCurrentAttachedChildRouter extends AutoAssignWorkflowManagerCommand {
        public static final int $stable = 0;
        public static final DetachCurrentAttachedChildRouter INSTANCE = new DetachCurrentAttachedChildRouter();

        private DetachCurrentAttachedChildRouter() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$Finish;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends AutoAssignWorkflowManagerCommand {
        public static final int $stable = 0;
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand$LaunchCommingledRouteProgressScreen;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AutoAssignWorkflowManagerCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchCommingledRouteProgressScreen extends AutoAssignWorkflowManagerCommand {
        public static final int $stable = 0;
        public static final LaunchCommingledRouteProgressScreen INSTANCE = new LaunchCommingledRouteProgressScreen();

        private LaunchCommingledRouteProgressScreen() {
            super(null);
        }
    }

    private AutoAssignWorkflowManagerCommand() {
    }

    public /* synthetic */ AutoAssignWorkflowManagerCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
