package com.amazon.rabbit.android.startup;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.startup.base.StartupContract;
import com.amazon.rabbit.android.updater.model.UpdateCheckType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateWorkflowTaskHandler.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/startup/UpdateWorkflowContract;", "Lcom/amazon/rabbit/android/startup/base/StartupContract;", "isLegacy", "", "checkType", "Lcom/amazon/rabbit/android/updater/model/UpdateCheckType;", "<init>", "(ZLcom/amazon/rabbit/android/updater/model/UpdateCheckType;)V", "()Z", "getCheckType", "()Lcom/amazon/rabbit/android/updater/model/UpdateCheckType;", "useLegacy", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UpdateWorkflowContract implements StartupContract {
    public static final int $stable = 0;
    private final UpdateCheckType checkType;
    private final boolean isLegacy;

    public UpdateWorkflowContract(boolean z2, UpdateCheckType checkType) {
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        this.isLegacy = z2;
        this.checkType = checkType;
    }

    public /* synthetic */ UpdateWorkflowContract(boolean z2, UpdateCheckType updateCheckType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2, updateCheckType);
    }

    public final UpdateCheckType getCheckType() {
        return this.checkType;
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
