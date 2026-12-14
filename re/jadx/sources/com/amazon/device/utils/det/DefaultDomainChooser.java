package com.amazon.device.utils.det;

import android.os.Build;

/* JADX INFO: loaded from: classes23.dex */
public class DefaultDomainChooser implements DomainChooser {
    @Override // com.amazon.device.utils.det.DomainChooser
    public Domain chooseDomain() {
        String str = Build.TYPE;
        return (str.equals("user") || str.equals("userdebug")) ? Domain.PROD : Domain.BETA;
    }
}
