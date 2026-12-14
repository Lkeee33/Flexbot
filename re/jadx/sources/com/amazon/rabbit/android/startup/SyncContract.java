package com.amazon.rabbit.android.startup;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.startup.base.StartupContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncTaskHandler.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/startup/SyncContract;", "Lcom/amazon/rabbit/android/startup/base/StartupContract;", "isLegacy", "", "operation", "Lcom/amazon/rabbit/android/startup/SyncOperationFacade;", "retryOnFail", "retainInstance", "<init>", "(ZLcom/amazon/rabbit/android/startup/SyncOperationFacade;ZZ)V", "()Z", "getOperation", "()Lcom/amazon/rabbit/android/startup/SyncOperationFacade;", "getRetryOnFail", "getRetainInstance", "useLegacy", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SyncContract implements StartupContract {
    public static final int $stable = 0;
    private final boolean isLegacy;
    private final SyncOperationFacade operation;
    private final boolean retainInstance;
    private final boolean retryOnFail;

    public SyncContract(boolean z2, SyncOperationFacade operation, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.isLegacy = z2;
        this.operation = operation;
        this.retryOnFail = z3;
        this.retainInstance = z4;
    }

    public /* synthetic */ SyncContract(boolean z2, SyncOperationFacade syncOperationFacade, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2, syncOperationFacade, z3, z4);
    }

    public final SyncOperationFacade getOperation() {
        return this.operation;
    }

    public final boolean getRetainInstance() {
        return this.retainInstance;
    }

    public final boolean getRetryOnFail() {
        return this.retryOnFail;
    }

    /* JADX INFO: renamed from: isLegacy, reason: from getter */
    public final boolean getIsLegacy() {
        return this.isLegacy;
    }

    @Override // com.amazon.rabbit.android.startup.base.StartupContract
    /* JADX INFO: renamed from: useLegacy */
    public boolean getIsLegacy() {
        return this.isLegacy;
    }
}
