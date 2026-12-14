package com.amazon.geospatial.offline.elcamino;

import androidx.activity.result.ActivityResultCallback;
import com.amazon.geo.client.navigation.HttpCallback;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class ECHttp$$ExternalSyntheticLambda3 implements ActivityResultCallback, Response.ErrorListener {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ECHttp$$ExternalSyntheticLambda3(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        ((Function1) this.f$0).invoke(obj);
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        ECHttp.createRequest$lambda$1((HttpCallback) this.f$0, volleyError);
    }
}
