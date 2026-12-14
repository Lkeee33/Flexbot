package com.amazon.rabbit.android.presentation.permissions.taskhandler;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestPermissionsTaskHandlerBuilder.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/permissions/taskhandler/RequestPermissionsTaskHandlerContract;", "", "requiredPermissions", "", "", "missingPermissions", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getRequiredPermissions", "()Ljava/util/List;", "getMissingPermissions", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RequestPermissionsTaskHandlerContract {
    public static final int $stable = 8;
    private final List<String> missingPermissions;
    private final List<String> requiredPermissions;

    public RequestPermissionsTaskHandlerContract(List<String> requiredPermissions, List<String> missingPermissions) {
        Intrinsics.checkNotNullParameter(requiredPermissions, "requiredPermissions");
        Intrinsics.checkNotNullParameter(missingPermissions, "missingPermissions");
        this.requiredPermissions = requiredPermissions;
        this.missingPermissions = missingPermissions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RequestPermissionsTaskHandlerContract copy$default(RequestPermissionsTaskHandlerContract requestPermissionsTaskHandlerContract, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = requestPermissionsTaskHandlerContract.requiredPermissions;
        }
        if ((i2 & 2) != 0) {
            list2 = requestPermissionsTaskHandlerContract.missingPermissions;
        }
        return requestPermissionsTaskHandlerContract.copy(list, list2);
    }

    public final List<String> component1() {
        return this.requiredPermissions;
    }

    public final List<String> component2() {
        return this.missingPermissions;
    }

    public final RequestPermissionsTaskHandlerContract copy(List<String> requiredPermissions, List<String> missingPermissions) {
        Intrinsics.checkNotNullParameter(requiredPermissions, "requiredPermissions");
        Intrinsics.checkNotNullParameter(missingPermissions, "missingPermissions");
        return new RequestPermissionsTaskHandlerContract(requiredPermissions, missingPermissions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RequestPermissionsTaskHandlerContract)) {
            return false;
        }
        RequestPermissionsTaskHandlerContract requestPermissionsTaskHandlerContract = (RequestPermissionsTaskHandlerContract) other;
        return Intrinsics.areEqual(this.requiredPermissions, requestPermissionsTaskHandlerContract.requiredPermissions) && Intrinsics.areEqual(this.missingPermissions, requestPermissionsTaskHandlerContract.missingPermissions);
    }

    public final List<String> getMissingPermissions() {
        return this.missingPermissions;
    }

    public final List<String> getRequiredPermissions() {
        return this.requiredPermissions;
    }

    public int hashCode() {
        return this.missingPermissions.hashCode() + (this.requiredPermissions.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("RequestPermissionsTaskHandlerContract(requiredPermissions=", ", missingPermissions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.requiredPermissions, this.missingPermissions);
    }
}
