package com.amazon.rabbit.android.presentation.pickup;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.livedata.SingleEvent;
import com.amazon.rabbit.android.data.pickup.PickupException;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageOverviewViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0013\u0014\u0015\u0016\u0017B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0005\u0018\u0019\u001a\u001b\u001c¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate;", "", "<init>", "()V", "primaryButtonBehavior", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "getPrimaryButtonBehavior", "()Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "secondaryButtonBehavior", "getSecondaryButtonBehavior", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "getTransportRequests", "()Ljava/util/List;", "showPackageCubeOutHelpOption", "", "getShowPackageCubeOutHelpOption", "()Z", "RefreshView", "ShowTRExceptionDialog", "StartPackageCubeOutWorkflow", "StartPickupReview", "StartVerificationPickup", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$RefreshView;", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$ShowTRExceptionDialog;", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$StartPackageCubeOutWorkflow;", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$StartPickupReview;", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$StartVerificationPickup;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackageOverviewViewUpdate {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PackageOverviewViewModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$RefreshView;", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate;", "primaryButtonBehavior", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "secondaryButtonBehavior", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "showPackageCubeOutHelpOption", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Ljava/util/List;Z)V", "getPrimaryButtonBehavior", "()Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "getSecondaryButtonBehavior", "getTransportRequests", "()Ljava/util/List;", "getShowPackageCubeOutHelpOption", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RefreshView extends PackageOverviewViewUpdate {
        public static final int $stable = 8;
        private final PackageOverviewButtonBehavior primaryButtonBehavior;
        private final PackageOverviewButtonBehavior secondaryButtonBehavior;
        private final boolean showPackageCubeOutHelpOption;
        private final List<TransportRequest> transportRequests;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RefreshView(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior, List<TransportRequest> transportRequests, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            this.primaryButtonBehavior = primaryButtonBehavior;
            this.secondaryButtonBehavior = packageOverviewButtonBehavior;
            this.transportRequests = transportRequests;
            this.showPackageCubeOutHelpOption = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RefreshView copy$default(RefreshView refreshView, PackageOverviewButtonBehavior packageOverviewButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior2, List list, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                packageOverviewButtonBehavior = refreshView.primaryButtonBehavior;
            }
            if ((i2 & 2) != 0) {
                packageOverviewButtonBehavior2 = refreshView.secondaryButtonBehavior;
            }
            if ((i2 & 4) != 0) {
                list = refreshView.transportRequests;
            }
            if ((i2 & 8) != 0) {
                z2 = refreshView.showPackageCubeOutHelpOption;
            }
            return refreshView.copy(packageOverviewButtonBehavior, packageOverviewButtonBehavior2, list, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        public final List<TransportRequest> component3() {
            return this.transportRequests;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        public final RefreshView copy(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior secondaryButtonBehavior, List<TransportRequest> transportRequests, boolean showPackageCubeOutHelpOption) {
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            return new RefreshView(primaryButtonBehavior, secondaryButtonBehavior, transportRequests, showPackageCubeOutHelpOption);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefreshView)) {
                return false;
            }
            RefreshView refreshView = (RefreshView) other;
            return Intrinsics.areEqual(this.primaryButtonBehavior, refreshView.primaryButtonBehavior) && Intrinsics.areEqual(this.secondaryButtonBehavior, refreshView.secondaryButtonBehavior) && Intrinsics.areEqual(this.transportRequests, refreshView.transportRequests) && this.showPackageCubeOutHelpOption == refreshView.showPackageCubeOutHelpOption;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public List<TransportRequest> getTransportRequests() {
            return this.transportRequests;
        }

        public int hashCode() {
            int iHashCode = this.primaryButtonBehavior.hashCode() * 31;
            PackageOverviewButtonBehavior packageOverviewButtonBehavior = this.secondaryButtonBehavior;
            return Boolean.hashCode(this.showPackageCubeOutHelpOption) + B$$ExternalSyntheticOutline0.m((iHashCode + (packageOverviewButtonBehavior == null ? 0 : packageOverviewButtonBehavior.hashCode())) * 31, 31, this.transportRequests);
        }

        public String toString() {
            return "RefreshView(primaryButtonBehavior=" + this.primaryButtonBehavior + ", secondaryButtonBehavior=" + this.secondaryButtonBehavior + ", transportRequests=" + this.transportRequests + ", showPackageCubeOutHelpOption=" + this.showPackageCubeOutHelpOption + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PackageOverviewViewModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$ShowTRExceptionDialog;", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate;", "primaryButtonBehavior", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "secondaryButtonBehavior", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "showPackageCubeOutHelpOption", "", "pickupExceptions", "Lcom/amazon/rabbit/android/data/livedata/SingleEvent;", "", "Lcom/amazon/rabbit/android/data/pickup/PickupException;", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Ljava/util/List;ZLcom/amazon/rabbit/android/data/livedata/SingleEvent;)V", "getPrimaryButtonBehavior", "()Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "getSecondaryButtonBehavior", "getTransportRequests", "()Ljava/util/List;", "getShowPackageCubeOutHelpOption", "()Z", "getPickupExceptions", "()Lcom/amazon/rabbit/android/data/livedata/SingleEvent;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowTRExceptionDialog extends PackageOverviewViewUpdate {
        public static final int $stable = 8;
        private final SingleEvent<Collection<PickupException>> pickupExceptions;
        private final PackageOverviewButtonBehavior primaryButtonBehavior;
        private final PackageOverviewButtonBehavior secondaryButtonBehavior;
        private final boolean showPackageCubeOutHelpOption;
        private final List<TransportRequest> transportRequests;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ShowTRExceptionDialog(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior, List<TransportRequest> transportRequests, boolean z2, SingleEvent<? extends Collection<PickupException>> pickupExceptions) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            Intrinsics.checkNotNullParameter(pickupExceptions, "pickupExceptions");
            this.primaryButtonBehavior = primaryButtonBehavior;
            this.secondaryButtonBehavior = packageOverviewButtonBehavior;
            this.transportRequests = transportRequests;
            this.showPackageCubeOutHelpOption = z2;
            this.pickupExceptions = pickupExceptions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShowTRExceptionDialog copy$default(ShowTRExceptionDialog showTRExceptionDialog, PackageOverviewButtonBehavior packageOverviewButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior2, List list, boolean z2, SingleEvent singleEvent, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                packageOverviewButtonBehavior = showTRExceptionDialog.primaryButtonBehavior;
            }
            if ((i2 & 2) != 0) {
                packageOverviewButtonBehavior2 = showTRExceptionDialog.secondaryButtonBehavior;
            }
            if ((i2 & 4) != 0) {
                list = showTRExceptionDialog.transportRequests;
            }
            if ((i2 & 8) != 0) {
                z2 = showTRExceptionDialog.showPackageCubeOutHelpOption;
            }
            if ((i2 & 16) != 0) {
                singleEvent = showTRExceptionDialog.pickupExceptions;
            }
            SingleEvent singleEvent2 = singleEvent;
            List list2 = list;
            return showTRExceptionDialog.copy(packageOverviewButtonBehavior, packageOverviewButtonBehavior2, list2, z2, singleEvent2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        public final List<TransportRequest> component3() {
            return this.transportRequests;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        public final SingleEvent<Collection<PickupException>> component5() {
            return this.pickupExceptions;
        }

        public final ShowTRExceptionDialog copy(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior secondaryButtonBehavior, List<TransportRequest> transportRequests, boolean showPackageCubeOutHelpOption, SingleEvent<? extends Collection<PickupException>> pickupExceptions) {
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            Intrinsics.checkNotNullParameter(pickupExceptions, "pickupExceptions");
            return new ShowTRExceptionDialog(primaryButtonBehavior, secondaryButtonBehavior, transportRequests, showPackageCubeOutHelpOption, pickupExceptions);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowTRExceptionDialog)) {
                return false;
            }
            ShowTRExceptionDialog showTRExceptionDialog = (ShowTRExceptionDialog) other;
            return Intrinsics.areEqual(this.primaryButtonBehavior, showTRExceptionDialog.primaryButtonBehavior) && Intrinsics.areEqual(this.secondaryButtonBehavior, showTRExceptionDialog.secondaryButtonBehavior) && Intrinsics.areEqual(this.transportRequests, showTRExceptionDialog.transportRequests) && this.showPackageCubeOutHelpOption == showTRExceptionDialog.showPackageCubeOutHelpOption && Intrinsics.areEqual(this.pickupExceptions, showTRExceptionDialog.pickupExceptions);
        }

        public final SingleEvent<Collection<PickupException>> getPickupExceptions() {
            return this.pickupExceptions;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public List<TransportRequest> getTransportRequests() {
            return this.transportRequests;
        }

        public int hashCode() {
            int iHashCode = this.primaryButtonBehavior.hashCode() * 31;
            PackageOverviewButtonBehavior packageOverviewButtonBehavior = this.secondaryButtonBehavior;
            return this.pickupExceptions.hashCode() + J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iHashCode + (packageOverviewButtonBehavior == null ? 0 : packageOverviewButtonBehavior.hashCode())) * 31, 31, this.transportRequests), 31, this.showPackageCubeOutHelpOption);
        }

        public String toString() {
            PackageOverviewButtonBehavior packageOverviewButtonBehavior = this.primaryButtonBehavior;
            PackageOverviewButtonBehavior packageOverviewButtonBehavior2 = this.secondaryButtonBehavior;
            List<TransportRequest> list = this.transportRequests;
            boolean z2 = this.showPackageCubeOutHelpOption;
            SingleEvent<Collection<PickupException>> singleEvent = this.pickupExceptions;
            StringBuilder sb = new StringBuilder("ShowTRExceptionDialog(primaryButtonBehavior=");
            sb.append(packageOverviewButtonBehavior);
            sb.append(", secondaryButtonBehavior=");
            sb.append(packageOverviewButtonBehavior2);
            sb.append(", transportRequests=");
            F$$ExternalSyntheticOutline3.m(sb, list, ", showPackageCubeOutHelpOption=", z2, ", pickupExceptions=");
            sb.append(singleEvent);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: PackageOverviewViewModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u000bHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\fHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$StartPackageCubeOutWorkflow;", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate;", "primaryButtonBehavior", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "secondaryButtonBehavior", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "showPackageCubeOutHelpOption", "", "selectableScannableIds", "Lcom/amazon/rabbit/android/data/livedata/SingleEvent;", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Ljava/util/List;ZLcom/amazon/rabbit/android/data/livedata/SingleEvent;)V", "getPrimaryButtonBehavior", "()Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "getSecondaryButtonBehavior", "getTransportRequests", "()Ljava/util/List;", "getShowPackageCubeOutHelpOption", "()Z", "getSelectableScannableIds", "()Lcom/amazon/rabbit/android/data/livedata/SingleEvent;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartPackageCubeOutWorkflow extends PackageOverviewViewUpdate {
        public static final int $stable = 8;
        private final PackageOverviewButtonBehavior primaryButtonBehavior;
        private final PackageOverviewButtonBehavior secondaryButtonBehavior;
        private final SingleEvent<List<String>> selectableScannableIds;
        private final boolean showPackageCubeOutHelpOption;
        private final List<TransportRequest> transportRequests;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public StartPackageCubeOutWorkflow(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior, List<TransportRequest> transportRequests, boolean z2, SingleEvent<? extends List<String>> selectableScannableIds) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            Intrinsics.checkNotNullParameter(selectableScannableIds, "selectableScannableIds");
            this.primaryButtonBehavior = primaryButtonBehavior;
            this.secondaryButtonBehavior = packageOverviewButtonBehavior;
            this.transportRequests = transportRequests;
            this.showPackageCubeOutHelpOption = z2;
            this.selectableScannableIds = selectableScannableIds;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StartPackageCubeOutWorkflow copy$default(StartPackageCubeOutWorkflow startPackageCubeOutWorkflow, PackageOverviewButtonBehavior packageOverviewButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior2, List list, boolean z2, SingleEvent singleEvent, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                packageOverviewButtonBehavior = startPackageCubeOutWorkflow.primaryButtonBehavior;
            }
            if ((i2 & 2) != 0) {
                packageOverviewButtonBehavior2 = startPackageCubeOutWorkflow.secondaryButtonBehavior;
            }
            if ((i2 & 4) != 0) {
                list = startPackageCubeOutWorkflow.transportRequests;
            }
            if ((i2 & 8) != 0) {
                z2 = startPackageCubeOutWorkflow.showPackageCubeOutHelpOption;
            }
            if ((i2 & 16) != 0) {
                singleEvent = startPackageCubeOutWorkflow.selectableScannableIds;
            }
            SingleEvent singleEvent2 = singleEvent;
            List list2 = list;
            return startPackageCubeOutWorkflow.copy(packageOverviewButtonBehavior, packageOverviewButtonBehavior2, list2, z2, singleEvent2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        public final List<TransportRequest> component3() {
            return this.transportRequests;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        public final SingleEvent<List<String>> component5() {
            return this.selectableScannableIds;
        }

        public final StartPackageCubeOutWorkflow copy(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior secondaryButtonBehavior, List<TransportRequest> transportRequests, boolean showPackageCubeOutHelpOption, SingleEvent<? extends List<String>> selectableScannableIds) {
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            Intrinsics.checkNotNullParameter(selectableScannableIds, "selectableScannableIds");
            return new StartPackageCubeOutWorkflow(primaryButtonBehavior, secondaryButtonBehavior, transportRequests, showPackageCubeOutHelpOption, selectableScannableIds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartPackageCubeOutWorkflow)) {
                return false;
            }
            StartPackageCubeOutWorkflow startPackageCubeOutWorkflow = (StartPackageCubeOutWorkflow) other;
            return Intrinsics.areEqual(this.primaryButtonBehavior, startPackageCubeOutWorkflow.primaryButtonBehavior) && Intrinsics.areEqual(this.secondaryButtonBehavior, startPackageCubeOutWorkflow.secondaryButtonBehavior) && Intrinsics.areEqual(this.transportRequests, startPackageCubeOutWorkflow.transportRequests) && this.showPackageCubeOutHelpOption == startPackageCubeOutWorkflow.showPackageCubeOutHelpOption && Intrinsics.areEqual(this.selectableScannableIds, startPackageCubeOutWorkflow.selectableScannableIds);
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        public final SingleEvent<List<String>> getSelectableScannableIds() {
            return this.selectableScannableIds;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public List<TransportRequest> getTransportRequests() {
            return this.transportRequests;
        }

        public int hashCode() {
            int iHashCode = this.primaryButtonBehavior.hashCode() * 31;
            PackageOverviewButtonBehavior packageOverviewButtonBehavior = this.secondaryButtonBehavior;
            return this.selectableScannableIds.hashCode() + J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iHashCode + (packageOverviewButtonBehavior == null ? 0 : packageOverviewButtonBehavior.hashCode())) * 31, 31, this.transportRequests), 31, this.showPackageCubeOutHelpOption);
        }

        public String toString() {
            PackageOverviewButtonBehavior packageOverviewButtonBehavior = this.primaryButtonBehavior;
            PackageOverviewButtonBehavior packageOverviewButtonBehavior2 = this.secondaryButtonBehavior;
            List<TransportRequest> list = this.transportRequests;
            boolean z2 = this.showPackageCubeOutHelpOption;
            SingleEvent<List<String>> singleEvent = this.selectableScannableIds;
            StringBuilder sb = new StringBuilder("StartPackageCubeOutWorkflow(primaryButtonBehavior=");
            sb.append(packageOverviewButtonBehavior);
            sb.append(", secondaryButtonBehavior=");
            sb.append(packageOverviewButtonBehavior2);
            sb.append(", transportRequests=");
            F$$ExternalSyntheticOutline3.m(sb, list, ", showPackageCubeOutHelpOption=", z2, ", selectableScannableIds=");
            sb.append(singleEvent);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: PackageOverviewViewModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\fHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$StartPickupReview;", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate;", "primaryButtonBehavior", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "secondaryButtonBehavior", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "showPackageCubeOutHelpOption", "", "stopId", "Lcom/amazon/rabbit/android/data/livedata/SingleEvent;", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Ljava/util/List;ZLcom/amazon/rabbit/android/data/livedata/SingleEvent;)V", "getPrimaryButtonBehavior", "()Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "getSecondaryButtonBehavior", "getTransportRequests", "()Ljava/util/List;", "getShowPackageCubeOutHelpOption", "()Z", "getStopId", "()Lcom/amazon/rabbit/android/data/livedata/SingleEvent;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartPickupReview extends PackageOverviewViewUpdate {
        public static final int $stable = 8;
        private final PackageOverviewButtonBehavior primaryButtonBehavior;
        private final PackageOverviewButtonBehavior secondaryButtonBehavior;
        private final boolean showPackageCubeOutHelpOption;
        private final SingleEvent<String> stopId;
        private final List<TransportRequest> transportRequests;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartPickupReview(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior, List<TransportRequest> transportRequests, boolean z2, SingleEvent<String> stopId) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            this.primaryButtonBehavior = primaryButtonBehavior;
            this.secondaryButtonBehavior = packageOverviewButtonBehavior;
            this.transportRequests = transportRequests;
            this.showPackageCubeOutHelpOption = z2;
            this.stopId = stopId;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StartPickupReview copy$default(StartPickupReview startPickupReview, PackageOverviewButtonBehavior packageOverviewButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior2, List list, boolean z2, SingleEvent singleEvent, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                packageOverviewButtonBehavior = startPickupReview.primaryButtonBehavior;
            }
            if ((i2 & 2) != 0) {
                packageOverviewButtonBehavior2 = startPickupReview.secondaryButtonBehavior;
            }
            if ((i2 & 4) != 0) {
                list = startPickupReview.transportRequests;
            }
            if ((i2 & 8) != 0) {
                z2 = startPickupReview.showPackageCubeOutHelpOption;
            }
            if ((i2 & 16) != 0) {
                singleEvent = startPickupReview.stopId;
            }
            SingleEvent singleEvent2 = singleEvent;
            List list2 = list;
            return startPickupReview.copy(packageOverviewButtonBehavior, packageOverviewButtonBehavior2, list2, z2, singleEvent2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        public final List<TransportRequest> component3() {
            return this.transportRequests;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        public final SingleEvent<String> component5() {
            return this.stopId;
        }

        public final StartPickupReview copy(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior secondaryButtonBehavior, List<TransportRequest> transportRequests, boolean showPackageCubeOutHelpOption, SingleEvent<String> stopId) {
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            return new StartPickupReview(primaryButtonBehavior, secondaryButtonBehavior, transportRequests, showPackageCubeOutHelpOption, stopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartPickupReview)) {
                return false;
            }
            StartPickupReview startPickupReview = (StartPickupReview) other;
            return Intrinsics.areEqual(this.primaryButtonBehavior, startPickupReview.primaryButtonBehavior) && Intrinsics.areEqual(this.secondaryButtonBehavior, startPickupReview.secondaryButtonBehavior) && Intrinsics.areEqual(this.transportRequests, startPickupReview.transportRequests) && this.showPackageCubeOutHelpOption == startPickupReview.showPackageCubeOutHelpOption && Intrinsics.areEqual(this.stopId, startPickupReview.stopId);
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        public final SingleEvent<String> getStopId() {
            return this.stopId;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public List<TransportRequest> getTransportRequests() {
            return this.transportRequests;
        }

        public int hashCode() {
            int iHashCode = this.primaryButtonBehavior.hashCode() * 31;
            PackageOverviewButtonBehavior packageOverviewButtonBehavior = this.secondaryButtonBehavior;
            return this.stopId.hashCode() + J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iHashCode + (packageOverviewButtonBehavior == null ? 0 : packageOverviewButtonBehavior.hashCode())) * 31, 31, this.transportRequests), 31, this.showPackageCubeOutHelpOption);
        }

        public String toString() {
            PackageOverviewButtonBehavior packageOverviewButtonBehavior = this.primaryButtonBehavior;
            PackageOverviewButtonBehavior packageOverviewButtonBehavior2 = this.secondaryButtonBehavior;
            List<TransportRequest> list = this.transportRequests;
            boolean z2 = this.showPackageCubeOutHelpOption;
            SingleEvent<String> singleEvent = this.stopId;
            StringBuilder sb = new StringBuilder("StartPickupReview(primaryButtonBehavior=");
            sb.append(packageOverviewButtonBehavior);
            sb.append(", secondaryButtonBehavior=");
            sb.append(packageOverviewButtonBehavior2);
            sb.append(", transportRequests=");
            F$$ExternalSyntheticOutline3.m(sb, list, ", showPackageCubeOutHelpOption=", z2, ", stopId=");
            sb.append(singleEvent);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: PackageOverviewViewModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JI\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\fHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate$StartVerificationPickup;", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewViewUpdate;", "primaryButtonBehavior", "Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "secondaryButtonBehavior", "transportRequests", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "showPackageCubeOutHelpOption", "", "stopId", "Lcom/amazon/rabbit/android/data/livedata/SingleEvent;", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;Ljava/util/List;ZLcom/amazon/rabbit/android/data/livedata/SingleEvent;)V", "getPrimaryButtonBehavior", "()Lcom/amazon/rabbit/android/presentation/pickup/PackageOverviewButtonBehavior;", "getSecondaryButtonBehavior", "getTransportRequests", "()Ljava/util/List;", "getShowPackageCubeOutHelpOption", "()Z", "getStopId", "()Lcom/amazon/rabbit/android/data/livedata/SingleEvent;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StartVerificationPickup extends PackageOverviewViewUpdate {
        public static final int $stable = 8;
        private final PackageOverviewButtonBehavior primaryButtonBehavior;
        private final PackageOverviewButtonBehavior secondaryButtonBehavior;
        private final boolean showPackageCubeOutHelpOption;
        private final SingleEvent<String> stopId;
        private final List<TransportRequest> transportRequests;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartVerificationPickup(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior, List<TransportRequest> transportRequests, boolean z2, SingleEvent<String> stopId) {
            super(null);
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            this.primaryButtonBehavior = primaryButtonBehavior;
            this.secondaryButtonBehavior = packageOverviewButtonBehavior;
            this.transportRequests = transportRequests;
            this.showPackageCubeOutHelpOption = z2;
            this.stopId = stopId;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StartVerificationPickup copy$default(StartVerificationPickup startVerificationPickup, PackageOverviewButtonBehavior packageOverviewButtonBehavior, PackageOverviewButtonBehavior packageOverviewButtonBehavior2, List list, boolean z2, SingleEvent singleEvent, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                packageOverviewButtonBehavior = startVerificationPickup.primaryButtonBehavior;
            }
            if ((i2 & 2) != 0) {
                packageOverviewButtonBehavior2 = startVerificationPickup.secondaryButtonBehavior;
            }
            if ((i2 & 4) != 0) {
                list = startVerificationPickup.transportRequests;
            }
            if ((i2 & 8) != 0) {
                z2 = startVerificationPickup.showPackageCubeOutHelpOption;
            }
            if ((i2 & 16) != 0) {
                singleEvent = startVerificationPickup.stopId;
            }
            SingleEvent singleEvent2 = singleEvent;
            List list2 = list;
            return startVerificationPickup.copy(packageOverviewButtonBehavior, packageOverviewButtonBehavior2, list2, z2, singleEvent2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        public final List<TransportRequest> component3() {
            return this.transportRequests;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        public final SingleEvent<String> component5() {
            return this.stopId;
        }

        public final StartVerificationPickup copy(PackageOverviewButtonBehavior primaryButtonBehavior, PackageOverviewButtonBehavior secondaryButtonBehavior, List<TransportRequest> transportRequests, boolean showPackageCubeOutHelpOption, SingleEvent<String> stopId) {
            Intrinsics.checkNotNullParameter(primaryButtonBehavior, "primaryButtonBehavior");
            Intrinsics.checkNotNullParameter(transportRequests, "transportRequests");
            Intrinsics.checkNotNullParameter(stopId, "stopId");
            return new StartVerificationPickup(primaryButtonBehavior, secondaryButtonBehavior, transportRequests, showPackageCubeOutHelpOption, stopId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartVerificationPickup)) {
                return false;
            }
            StartVerificationPickup startVerificationPickup = (StartVerificationPickup) other;
            return Intrinsics.areEqual(this.primaryButtonBehavior, startVerificationPickup.primaryButtonBehavior) && Intrinsics.areEqual(this.secondaryButtonBehavior, startVerificationPickup.secondaryButtonBehavior) && Intrinsics.areEqual(this.transportRequests, startVerificationPickup.transportRequests) && this.showPackageCubeOutHelpOption == startVerificationPickup.showPackageCubeOutHelpOption && Intrinsics.areEqual(this.stopId, startVerificationPickup.stopId);
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getPrimaryButtonBehavior() {
            return this.primaryButtonBehavior;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public PackageOverviewButtonBehavior getSecondaryButtonBehavior() {
            return this.secondaryButtonBehavior;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public boolean getShowPackageCubeOutHelpOption() {
            return this.showPackageCubeOutHelpOption;
        }

        public final SingleEvent<String> getStopId() {
            return this.stopId;
        }

        @Override // com.amazon.rabbit.android.presentation.pickup.PackageOverviewViewUpdate
        public List<TransportRequest> getTransportRequests() {
            return this.transportRequests;
        }

        public int hashCode() {
            int iHashCode = this.primaryButtonBehavior.hashCode() * 31;
            PackageOverviewButtonBehavior packageOverviewButtonBehavior = this.secondaryButtonBehavior;
            return this.stopId.hashCode() + J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iHashCode + (packageOverviewButtonBehavior == null ? 0 : packageOverviewButtonBehavior.hashCode())) * 31, 31, this.transportRequests), 31, this.showPackageCubeOutHelpOption);
        }

        public String toString() {
            PackageOverviewButtonBehavior packageOverviewButtonBehavior = this.primaryButtonBehavior;
            PackageOverviewButtonBehavior packageOverviewButtonBehavior2 = this.secondaryButtonBehavior;
            List<TransportRequest> list = this.transportRequests;
            boolean z2 = this.showPackageCubeOutHelpOption;
            SingleEvent<String> singleEvent = this.stopId;
            StringBuilder sb = new StringBuilder("StartVerificationPickup(primaryButtonBehavior=");
            sb.append(packageOverviewButtonBehavior);
            sb.append(", secondaryButtonBehavior=");
            sb.append(packageOverviewButtonBehavior2);
            sb.append(", transportRequests=");
            F$$ExternalSyntheticOutline3.m(sb, list, ", showPackageCubeOutHelpOption=", z2, ", stopId=");
            sb.append(singleEvent);
            sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sb.toString();
        }
    }

    private PackageOverviewViewUpdate() {
    }

    public /* synthetic */ PackageOverviewViewUpdate(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract PackageOverviewButtonBehavior getPrimaryButtonBehavior();

    public abstract PackageOverviewButtonBehavior getSecondaryButtonBehavior();

    public abstract boolean getShowPackageCubeOutHelpOption();

    public abstract List<TransportRequest> getTransportRequests();
}
