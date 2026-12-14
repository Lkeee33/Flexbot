package com.amazon.geospatial.offline.elcamino;

import com.amazon.geo.client.navigation.HttpCallback;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.google.android.gms.tasks.OnSuccessListener;
import com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow$$ExternalSyntheticLambda43;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ECHttp$$ExternalSyntheticLambda2 implements Response.Listener, OnSuccessListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ECHttp$$ExternalSyntheticLambda2(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.android.volley.Response.Listener
    public void onResponse(Object obj) {
        ECHttp.createRequest$lambda$0((HttpCallback) this.f$0, (NetworkResponse) obj);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((SelfieWorkflow$$ExternalSyntheticLambda43) this.f$0).invoke(obj);
    }
}
