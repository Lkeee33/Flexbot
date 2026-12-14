package com.amazon.rabbit.android.presentation.unabletodeliver;

import android.content.Intent;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.extras.OnRoadExtras;
import com.amazon.rabbit.android.presentation.itinerary.injection.RouteInjectionReconnectSyncTrigger;
import com.amazon.rabbit.android.presentation.onetimepassword.LaunchOnDemandOTPWorkflowStateMachineActivity;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UtdReturnsExternalActivityResult.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \t2\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult;", "", "<init>", "()V", "Pond", "Otp", "BusinessHours", "AccessCodes", "ItemSelection", "Companion", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$AccessCodes;", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$BusinessHours;", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$ItemSelection;", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$Otp;", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$Pond;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UtdReturnsExternalActivityResult {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: UtdReturnsExternalActivityResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$AccessCodes;", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult;", "completed", "", "<init>", "(Z)V", "getCompleted", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AccessCodes extends UtdReturnsExternalActivityResult {
        public static final int $stable = 0;
        private final boolean completed;

        public AccessCodes(boolean z2) {
            super(null);
            this.completed = z2;
        }

        public static /* synthetic */ AccessCodes copy$default(AccessCodes accessCodes, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = accessCodes.completed;
            }
            return accessCodes.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getCompleted() {
            return this.completed;
        }

        public final AccessCodes copy(boolean completed) {
            return new AccessCodes(completed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AccessCodes) && this.completed == ((AccessCodes) other).completed;
        }

        public final boolean getCompleted() {
            return this.completed;
        }

        public int hashCode() {
            return Boolean.hashCode(this.completed);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("AccessCodes(completed=", CrashDetailKeys.CLOSED_PARENTHESIS, this.completed);
        }
    }

    /* JADX INFO: compiled from: UtdReturnsExternalActivityResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$BusinessHours;", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult;", "completed", "", "<init>", "(Z)V", "getCompleted", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BusinessHours extends UtdReturnsExternalActivityResult {
        public static final int $stable = 0;
        private final boolean completed;

        public BusinessHours(boolean z2) {
            super(null);
            this.completed = z2;
        }

        public static /* synthetic */ BusinessHours copy$default(BusinessHours businessHours, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = businessHours.completed;
            }
            return businessHours.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getCompleted() {
            return this.completed;
        }

        public final BusinessHours copy(boolean completed) {
            return new BusinessHours(completed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BusinessHours) && this.completed == ((BusinessHours) other).completed;
        }

        public final boolean getCompleted() {
            return this.completed;
        }

        public int hashCode() {
            return Boolean.hashCode(this.completed);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("BusinessHours(completed=", CrashDetailKeys.CLOSED_PARENTHESIS, this.completed);
        }
    }

    /* JADX INFO: compiled from: UtdReturnsExternalActivityResult.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$Companion;", "", "<init>", "()V", "pondFrom", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$Pond;", "ok", "", "data", "Landroid/content/Intent;", "otpFrom", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$Otp;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Otp otpFrom(boolean ok, Intent data) {
            return new Otp(ok && Intrinsics.areEqual(data != null ? data.getStringExtra(LaunchOnDemandOTPWorkflowStateMachineActivity.ON_DEMAND_OTP_WORKFLOW) : null, "PASSWORD_VALIDATION_SUCCEEDED"));
        }

        public final Pond pondFrom(boolean ok, Intent data) {
            return (!ok || data == null) ? new Pond(null, null, ok) : new Pond(data.getStringExtra(OnRoadExtras.PHOTO_ID), data.getStringExtra(OnRoadExtras.PHOTO_METADATA_ID), true);
        }
    }

    /* JADX INFO: compiled from: UtdReturnsExternalActivityResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$ItemSelection;", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult;", "completed", "", "<init>", "(Z)V", "getCompleted", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ItemSelection extends UtdReturnsExternalActivityResult {
        public static final int $stable = 0;
        private final boolean completed;

        public ItemSelection(boolean z2) {
            super(null);
            this.completed = z2;
        }

        public static /* synthetic */ ItemSelection copy$default(ItemSelection itemSelection, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = itemSelection.completed;
            }
            return itemSelection.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getCompleted() {
            return this.completed;
        }

        public final ItemSelection copy(boolean completed) {
            return new ItemSelection(completed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ItemSelection) && this.completed == ((ItemSelection) other).completed;
        }

        public final boolean getCompleted() {
            return this.completed;
        }

        public int hashCode() {
            return Boolean.hashCode(this.completed);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ItemSelection(completed=", CrashDetailKeys.CLOSED_PARENTHESIS, this.completed);
        }
    }

    /* JADX INFO: compiled from: UtdReturnsExternalActivityResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$Otp;", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult;", RouteInjectionReconnectSyncTrigger.RECONNECT_SUCCEEDED, "", "<init>", "(Z)V", "getSucceeded", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Otp extends UtdReturnsExternalActivityResult {
        public static final int $stable = 0;
        private final boolean succeeded;

        public Otp(boolean z2) {
            super(null);
            this.succeeded = z2;
        }

        public static /* synthetic */ Otp copy$default(Otp otp, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = otp.succeeded;
            }
            return otp.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSucceeded() {
            return this.succeeded;
        }

        public final Otp copy(boolean succeeded) {
            return new Otp(succeeded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Otp) && this.succeeded == ((Otp) other).succeeded;
        }

        public final boolean getSucceeded() {
            return this.succeeded;
        }

        public int hashCode() {
            return Boolean.hashCode(this.succeeded);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("Otp(succeeded=", CrashDetailKeys.CLOSED_PARENTHESIS, this.succeeded);
        }
    }

    /* JADX INFO: compiled from: UtdReturnsExternalActivityResult.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult$Pond;", "Lcom/amazon/rabbit/android/presentation/unabletodeliver/UtdReturnsExternalActivityResult;", "photoId", "", "photoMetadataId", "ok", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getPhotoId", "()Ljava/lang/String;", "getPhotoMetadataId", "getOk", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Pond extends UtdReturnsExternalActivityResult {
        public static final int $stable = 0;
        private final boolean ok;
        private final String photoId;
        private final String photoMetadataId;

        public Pond(String str, String str2, boolean z2) {
            super(null);
            this.photoId = str;
            this.photoMetadataId = str2;
            this.ok = z2;
        }

        public static /* synthetic */ Pond copy$default(Pond pond, String str, String str2, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pond.photoId;
            }
            if ((i2 & 2) != 0) {
                str2 = pond.photoMetadataId;
            }
            if ((i2 & 4) != 0) {
                z2 = pond.ok;
            }
            return pond.copy(str, str2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPhotoId() {
            return this.photoId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPhotoMetadataId() {
            return this.photoMetadataId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        public final Pond copy(String photoId, String photoMetadataId, boolean ok) {
            return new Pond(photoId, photoMetadataId, ok);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pond)) {
                return false;
            }
            Pond pond = (Pond) other;
            return Intrinsics.areEqual(this.photoId, pond.photoId) && Intrinsics.areEqual(this.photoMetadataId, pond.photoMetadataId) && this.ok == pond.ok;
        }

        public final boolean getOk() {
            return this.ok;
        }

        public final String getPhotoId() {
            return this.photoId;
        }

        public final String getPhotoMetadataId() {
            return this.photoMetadataId;
        }

        public int hashCode() {
            String str = this.photoId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.photoMetadataId;
            return Boolean.hashCode(this.ok) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public String toString() {
            String str = this.photoId;
            String str2 = this.photoMetadataId;
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Pond(photoId=", str, ", photoMetadataId=", str2, ", ok="), this.ok, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private UtdReturnsExternalActivityResult() {
    }

    public /* synthetic */ UtdReturnsExternalActivityResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
