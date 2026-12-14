package com.amazon.lastmile.mobile.time;

import com.amplifyframework.api.aws.auth.ApiRequestDecoratorFactory;
import com.amplifyframework.api.aws.auth.TokenRequestDecorator;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class TrustedTimeSource$$ExternalSyntheticLambda2 implements OnSuccessListener, TokenRequestDecorator.TokenSupplier {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TrustedTimeSource$$ExternalSyntheticLambda2(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.amplifyframework.api.aws.auth.TokenRequestDecorator.TokenSupplier
    public String get() {
        return ApiRequestDecoratorFactory.lambda$forAuthType$1((String) this.f$0);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((TrustedTimeSource$$ExternalSyntheticLambda1) this.f$0).invoke(obj);
    }
}
