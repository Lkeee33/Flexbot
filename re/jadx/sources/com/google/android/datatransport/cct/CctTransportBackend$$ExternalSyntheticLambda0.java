package com.google.android.datatransport.cct;

import com.amazon.rabbit.chat.talktosupport.bric.TalkToSupportRouter;
import com.amazon.rabbit.chat.talktosupport.sds.SDSWebView;
import com.google.android.datatransport.runtime.retries.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class CctTransportBackend$$ExternalSyntheticLambda0 implements SDSWebView.DslpSessionIdListener, Function {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ CctTransportBackend$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.amazon.rabbit.chat.talktosupport.sds.SDSWebView.DslpSessionIdListener
    public void onDslpSessionIdReceived(String str) {
        TalkToSupportRouter.showBottomSheetInternal$lambda$2((TalkToSupportRouter) this.f$0, str);
    }
}
