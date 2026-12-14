package com.amazon.geospatial.offline.elcamino;

import com.amazon.geo.client.navigation.HttpCallback;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ECHttp$$ExternalSyntheticLambda0 implements Response.Listener, OnCompleteListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ECHttp$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((ScheduledFuture) this.f$0).cancel(false);
    }

    @Override // com.android.volley.Response.Listener
    public void onResponse(Object obj) {
        ECHttp.createRequest$lambda$2((HttpCallback) this.f$0, (NetworkResponse) obj);
    }
}
