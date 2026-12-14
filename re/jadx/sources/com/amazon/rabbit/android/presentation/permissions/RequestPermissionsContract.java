package com.amazon.rabbit.android.presentation.permissions;

import a.B$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.CompositionImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestPermissionsBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/RequestPermissionsContract;", "", "requiredPermissions", "", "", "missingPermissions", "hasPermanentDenial", "", "<init>", "(Ljava/util/List;Ljava/util/List;Z)V", "getRequiredPermissions", "()Ljava/util/List;", "getMissingPermissions", "getHasPermanentDenial", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RequestPermissionsContract {
    public static final int $stable = 8;
    private final boolean hasPermanentDenial;
    private final List<String> missingPermissions;
    private final List<String> requiredPermissions;

    public RequestPermissionsContract(List<String> requiredPermissions, List<String> missingPermissions, boolean z2) {
        Intrinsics.checkNotNullParameter(requiredPermissions, "requiredPermissions");
        Intrinsics.checkNotNullParameter(missingPermissions, "missingPermissions");
        this.requiredPermissions = requiredPermissions;
        this.missingPermissions = missingPermissions;
        this.hasPermanentDenial = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RequestPermissionsContract copy$default(RequestPermissionsContract requestPermissionsContract, List list, List list2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = requestPermissionsContract.requiredPermissions;
        }
        if ((i2 & 2) != 0) {
            list2 = requestPermissionsContract.missingPermissions;
        }
        if ((i2 & 4) != 0) {
            z2 = requestPermissionsContract.hasPermanentDenial;
        }
        return requestPermissionsContract.copy(list, list2, z2);
    }

    public final List<String> component1() {
        return this.requiredPermissions;
    }

    public final List<String> component2() {
        return this.missingPermissions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasPermanentDenial() {
        return this.hasPermanentDenial;
    }

    public final RequestPermissionsContract copy(List<String> requiredPermissions, List<String> missingPermissions, boolean hasPermanentDenial) {
        Intrinsics.checkNotNullParameter(requiredPermissions, "requiredPermissions");
        Intrinsics.checkNotNullParameter(missingPermissions, "missingPermissions");
        return new RequestPermissionsContract(requiredPermissions, missingPermissions, hasPermanentDenial);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestPermissionsContract)) {
            return false;
        }
        RequestPermissionsContract requestPermissionsContract = (RequestPermissionsContract) other;
        return Intrinsics.areEqual(this.requiredPermissions, requestPermissionsContract.requiredPermissions) && Intrinsics.areEqual(this.missingPermissions, requestPermissionsContract.missingPermissions) && this.hasPermanentDenial == requestPermissionsContract.hasPermanentDenial;
    }

    public final boolean getHasPermanentDenial() {
        return this.hasPermanentDenial;
    }

    public final List<String> getMissingPermissions() {
        return this.missingPermissions;
    }

    public final List<String> getRequiredPermissions() {
        return this.requiredPermissions;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasPermanentDenial) + B$$ExternalSyntheticOutline0.m(this.requiredPermissions.hashCode() * 31, 31, this.missingPermissions);
    }

    public String toString() {
        List<String> list = this.requiredPermissions;
        List<String> list2 = this.missingPermissions;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(CompositionImpl$$ExternalSyntheticOutline0.m("RequestPermissionsContract(requiredPermissions=", ", missingPermissions=", ", hasPermanentDenial=", list, list2), this.hasPermanentDenial, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
