package com.amazon.identity.auth.device;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.api.MAPRegulationConfig;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class h6 extends MAPRegulationConfig {
    public h6(Context context) {
        super(context);
    }

    public final Bundle a() {
        return getRegulationLogicDefinition().a();
    }
}
