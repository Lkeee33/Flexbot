package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPActorManager;
import com.amazon.identity.auth.device.api.MAPError;
import com.amazon.identity.auth.device.api.MAPErrorCallbackHelper;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class n0 implements Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x2 f2106a;

    /* JADX INFO: compiled from: DCP */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f2107a;

        public a(Bundle bundle) {
            this.f2107a = bundle;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Bundle bundle = new Bundle();
            bundle.putInt("result_code", 1);
            bundle.putString(MAPActorManager.KEY_ACTOR_ACCESS_TOKEN, this.f2107a.getString("value_key"));
            n0.this.f2106a.onSuccess(bundle);
        }
    }

    public n0(x2 x2Var) {
        this.f2106a = x2Var;
    }

    @Override // com.amazon.identity.auth.device.api.Callback
    public final void onError(Bundle bundle) {
        o7.a("ActorUpdatePhoneNumberHelper", "Cannot get actor access token before completing update phone number flow");
        this.f2106a.onError(MAPErrorCallbackHelper.getErrorBundleForActorAPI(MAPError.ActorError.GET_ACTOR_ACCESS_TOKEN_FAILED, "Cannot get actor access token before completing update phone number flow", true));
    }

    @Override // com.amazon.identity.auth.device.api.Callback
    public final void onSuccess(Bundle bundle) {
        pc.a(new a(bundle));
    }
}
