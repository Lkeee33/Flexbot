package com.amazon.nebulasdk.core.dummy;

import com.amazon.nebulasdk.data.config.NebulaFlavor;
import com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate;
import kotlin.Metadata;

/* JADX INFO: compiled from: DummyGatewayConfigDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016R(\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/amazon/nebulasdk/core/dummy/DummyGatewayConfigDelegate;", "Lcom/amazon/nebulasdk/data/config/NebulaGatewayConfigDelegate;", "<init>", "()V", "getFlavor", "Lcom/amazon/nebulasdk/data/config/NebulaFlavor;", "getCountryCodes", "", "", "()[Ljava/lang/String;", "isConfigLoaded", "", "setConfigLoaded", "", "loaded", "value", "mockedEndpoint", "getMockedEndpoint", "()Ljava/lang/String;", "setMockedEndpoint", "(Ljava/lang/String;)V", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DummyGatewayConfigDelegate implements NebulaGatewayConfigDelegate {
    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public String[] getCountryCodes() {
        return new String[]{"us"};
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public NebulaFlavor getFlavor() {
        return NebulaFlavor.PROD;
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public String getMockedEndpoint() {
        return null;
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public boolean isConfigLoaded() {
        return true;
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public void setConfigLoaded(boolean loaded) {
    }

    @Override // com.amazon.nebulasdk.data.config.NebulaGatewayConfigDelegate
    public void setMockedEndpoint(String str) {
    }
}
