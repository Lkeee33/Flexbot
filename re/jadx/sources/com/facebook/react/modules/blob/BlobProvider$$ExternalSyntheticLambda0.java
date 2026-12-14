package com.facebook.react.modules.blob;

import android.os.ParcelFileDescriptor;
import com.amazon.rabbit.android.webview.bric.RabbitWebViewView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class BlobProvider$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ BlobProvider$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BlobProvider.openFile$lambda$2((ParcelFileDescriptor) this.f$0, (byte[]) this.f$1);
                break;
            default:
                RabbitWebViewView.SdsBridge.onReady$lambda$0((RabbitWebViewView) this.f$0, (RabbitWebViewView.SdsBridge) this.f$1);
                break;
        }
    }
}
