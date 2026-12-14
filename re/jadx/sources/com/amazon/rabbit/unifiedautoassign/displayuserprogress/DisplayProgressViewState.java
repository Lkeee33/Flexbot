package com.amazon.rabbit.unifiedautoassign.displayuserprogress;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayProgressInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressViewState;", "", "<init>", "()V", "Initialize", "UpdateAddress", "Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressViewState$Initialize;", "Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressViewState$UpdateAddress;", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DisplayProgressViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DisplayProgressInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressViewState$Initialize;", "Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressViewState;", "contract", "Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressContract;", "<init>", "(Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressContract;)V", "getContract", "()Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends DisplayProgressViewState {
        public static final int $stable = 0;
        private final DisplayProgressContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialize(DisplayProgressContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Initialize copy$default(Initialize initialize, DisplayProgressContract displayProgressContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                displayProgressContract = initialize.contract;
            }
            return initialize.copy(displayProgressContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DisplayProgressContract getContract() {
            return this.contract;
        }

        public final Initialize copy(DisplayProgressContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Initialize(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initialize) && Intrinsics.areEqual(this.contract, ((Initialize) other).contract);
        }

        public final DisplayProgressContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Initialize(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: DisplayProgressInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressViewState$UpdateAddress;", "Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressViewState;", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "", "<init>", "(Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateAddress extends DisplayProgressViewState {
        public static final int $stable = 0;
        private final String address;

        public UpdateAddress(String str) {
            super(null);
            this.address = str;
        }

        public static /* synthetic */ UpdateAddress copy$default(UpdateAddress updateAddress, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = updateAddress.address;
            }
            return updateAddress.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        public final UpdateAddress copy(String address) {
            return new UpdateAddress(address);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateAddress) && Intrinsics.areEqual(this.address, ((UpdateAddress) other).address);
        }

        public final String getAddress() {
            return this.address;
        }

        public int hashCode() {
            String str = this.address;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("UpdateAddress(address=", this.address, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private DisplayProgressViewState() {
    }

    public /* synthetic */ DisplayProgressViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
