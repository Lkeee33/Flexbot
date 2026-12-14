package com.amazon.rabbit.android.data.gateway;

import com.amazon.rabbit.android.presentation.account.InstructionWebActivity;
import com.amazon.rabbit.android.presentation.alert.notification.BlockingNotificationFragment;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class HTTPURLConnectionManager$$ExternalSyntheticLambda0 implements Transform, BlockingNotificationFragment.Callbacks {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ HTTPURLConnectionManager$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.amazon.rabbit.android.presentation.alert.notification.BlockingNotificationFragment.Callbacks
    public void onActionResult(int i2) {
        ((InstructionWebActivity) this.f$0).lambda$new$1(i2);
    }

    @Override // com.amazon.rabbit.android.data.gateway.Transform
    public Object transform(HttpURLConnection httpURLConnection, InputStream inputStream) {
        return ((HTTPURLConnectionManager) this.f$0).lambda$executeSimpleRequest$0(httpURLConnection, inputStream);
    }
}
