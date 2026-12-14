package com.amazon.rabbit.android;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.env.EnvironmentUtils;
import com.amazon.rabbit.android.flavor.MAPEnvironment;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAPEnvironmentImpl.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/MAPEnvironmentImpl;", "Lcom/amazon/rabbit/android/flavor/MAPEnvironment;", "<init>", "()V", "currentEnvironment", "Lcom/amazon/identity/auth/device/env/EnvironmentUtils$Environment;", "getCurrentEnvironment", "()Lcom/amazon/identity/auth/device/env/EnvironmentUtils$Environment;", "toggleEnvironment", "", "flavor", "Lcom/amazon/rabbit/android/RabbitFlavor;", "isWebView", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MAPEnvironmentImpl implements MAPEnvironment {
    public static final int $stable = 0;
    private final EnvironmentUtils.Environment currentEnvironment = EnvironmentUtils.Environment.prod;

    @Inject
    public MAPEnvironmentImpl() {
    }

    @Override // com.amazon.rabbit.android.flavor.MAPEnvironment
    public EnvironmentUtils.Environment getCurrentEnvironment() {
        return this.currentEnvironment;
    }

    @Override // com.amazon.rabbit.android.flavor.MAPEnvironment
    public void toggleEnvironment(RabbitFlavor flavor, boolean isWebView) {
        Intrinsics.checkNotNullParameter(flavor, "flavor");
    }
}
