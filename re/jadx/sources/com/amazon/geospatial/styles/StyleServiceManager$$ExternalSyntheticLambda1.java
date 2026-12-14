package com.amazon.geospatial.styles;

import com.amazon.rabbit.android.accessinformation.api.toastalert.SecureAccessToastAlertCallback;
import com.amazon.rabbit.android.accessinformation.api.toastalert.SecureAccessUnlockToastAlertCallback;
import com.amazon.rabbit.android.accessinformation.toastalert.SecureAccessToastAlertFragment;
import com.android.volley.Response;
import com.android.volley.VolleyError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class StyleServiceManager$$ExternalSyntheticLambda1 implements Response.ErrorListener, SecureAccessToastAlertCallback {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ StyleServiceManager$$ExternalSyntheticLambda1(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.android.volley.Response.ErrorListener
    public void onErrorResponse(VolleyError volleyError) {
        StyleServiceManager.generateRequest$lambda$1((StyleServiceManager.StyleCatalogUpdateListener) this.f$0, volleyError);
    }

    @Override // com.amazon.rabbit.android.accessinformation.api.toastalert.SecureAccessToastAlertCallback
    public void showToastAlert(SecureAccessToastAlertCallback.Data data) {
        SecureAccessToastAlertFragment.createRouter$lambda$1((SecureAccessUnlockToastAlertCallback) this.f$0, data);
    }
}
