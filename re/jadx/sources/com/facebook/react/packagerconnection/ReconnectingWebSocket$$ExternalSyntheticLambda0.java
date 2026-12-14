package com.facebook.react.packagerconnection;

import com.scandit.datacapture.id.internal.module.isomdl.IsoMdlBleBackend$listener$1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ReconnectingWebSocket$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ReconnectingWebSocket$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((ReconnectingWebSocket) obj).delayedReconnect();
                break;
            default:
                IsoMdlBleBackend$listener$1.onConnected$lambda$2((IsoMdlBleBackend$listener$1) obj);
                break;
        }
    }
}
