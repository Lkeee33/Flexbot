package com.amazon.rabbit.android.flavor;

import com.amazon.identity.auth.device.env.EnvironmentUtils;
import com.amazon.rabbit.android.RabbitFlavor;
import kotlin.Metadata;

/* JADX INFO: compiled from: MAPEnvironment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/flavor/MAPEnvironment;", "", "currentEnvironment", "Lcom/amazon/identity/auth/device/env/EnvironmentUtils$Environment;", "getCurrentEnvironment", "()Lcom/amazon/identity/auth/device/env/EnvironmentUtils$Environment;", "toggleEnvironment", "", "flavor", "Lcom/amazon/rabbit/android/RabbitFlavor;", "isWebView", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MAPEnvironment {

    /* JADX INFO: compiled from: MAPEnvironment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void toggleEnvironment$default(MAPEnvironment mAPEnvironment, RabbitFlavor rabbitFlavor, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toggleEnvironment");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        mAPEnvironment.toggleEnvironment(rabbitFlavor, z2);
    }

    EnvironmentUtils.Environment getCurrentEnvironment();

    void toggleEnvironment(RabbitFlavor flavor, boolean isWebView);
}
