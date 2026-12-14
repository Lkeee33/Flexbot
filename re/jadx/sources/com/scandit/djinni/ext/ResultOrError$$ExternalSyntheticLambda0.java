package com.scandit.djinni.ext;

import android.os.Bundle;
import androidx.fragment.app.FragmentResultListener;
import com.withpersona.sdk2.inquiry.nfc.impl.NfcReaderActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ResultOrError$$ExternalSyntheticLambda0 implements ResultOrError.ResultHandler, FragmentResultListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ResultOrError$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.scandit.djinni.ext.ResultOrError.ResultHandler
    public Object apply(Object obj) {
        return ResultOrError.lambda$equals$0((ResultOrError) this.f$0, obj);
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public void onFragmentResult(String str, Bundle bundle) {
        NfcReaderActivity.onCreate$lambda$2((NfcReaderActivity) this.f$0, str, bundle);
    }
}
