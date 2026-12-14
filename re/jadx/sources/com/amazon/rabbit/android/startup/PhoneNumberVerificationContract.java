package com.amazon.rabbit.android.startup;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.startup.base.StartupContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PhoneNumberVerificationTaskHandler.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0007\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/startup/PhoneNumberVerificationContract;", "Lcom/amazon/rabbit/android/startup/base/StartupContract;", "isLegacy", "", "<init>", "(Z)V", "()Z", "useLegacy", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhoneNumberVerificationContract implements StartupContract {
    public static final int $stable = 0;
    private final boolean isLegacy;

    public PhoneNumberVerificationContract() {
        this(false, 1, null);
    }

    public PhoneNumberVerificationContract(boolean z2) {
        this.isLegacy = z2;
    }

    public /* synthetic */ PhoneNumberVerificationContract(boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z2);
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
