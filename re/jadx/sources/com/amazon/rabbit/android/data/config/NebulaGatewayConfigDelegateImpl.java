package com.amazon.rabbit.android.data.config;

import androidx.annotation.NonNull;
import com.amazon.nebulasdk.data.config.NebulaFlavor;
import com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate;
import com.amazon.rabbit.android.RabbitFlavor;
import com.amazon.rabbit.android.flavor.AppFlavor;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class NebulaGatewayConfigDelegateImpl implements NebulaGatewayConfigDelegate {
    private final AppFlavor mAppFlavor;
    private final GatewayConfigManager mGatewayConfigManager;
    private boolean mIsLoaded = false;
    private String mMockedEndpoint;

    /* JADX INFO: renamed from: com.amazon.rabbit.android.data.config.NebulaGatewayConfigDelegateImpl$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$rabbit$android$RabbitFlavor;

        static {
            int[] iArr = new int[RabbitFlavor.values().length];
            $SwitchMap$com$amazon$rabbit$android$RabbitFlavor = iArr;
            try {
                iArr[RabbitFlavor.BETA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$RabbitFlavor[RabbitFlavor.DEVICEFARM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$rabbit$android$RabbitFlavor[RabbitFlavor.GAMMA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Inject
    public NebulaGatewayConfigDelegateImpl(GatewayConfigManager gatewayConfigManager, AppFlavor appFlavor) {
        this.mGatewayConfigManager = gatewayConfigManager;
        this.mAppFlavor = appFlavor;
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    @NonNull
    public String[] getCountryCodes() {
        return this.mGatewayConfigManager.getCountries();
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    @NonNull
    public NebulaFlavor getFlavor() {
        int i2 = AnonymousClass1.$SwitchMap$com$amazon$rabbit$android$RabbitFlavor[this.mAppFlavor.getCurrentFlavor().ordinal()];
        if (i2 != 1) {
            return (i2 == 2 || i2 == 3) ? NebulaFlavor.GAMMA : NebulaFlavor.PROD;
        }
        return NebulaFlavor.BETA;
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public String getMockedEndpoint() {
        return this.mMockedEndpoint;
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public boolean isConfigLoaded() {
        return this.mIsLoaded;
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public void setConfigLoaded(boolean z2) {
        this.mIsLoaded = z2;
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public void setMockedEndpoint(String str) {
        this.mMockedEndpoint = str;
    }
}
