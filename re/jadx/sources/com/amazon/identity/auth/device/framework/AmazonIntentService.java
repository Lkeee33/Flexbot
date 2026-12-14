package com.amazon.identity.auth.device.framework;

import android.app.IntentService;
import android.content.Intent;
import com.amazon.identity.auth.device.o7;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class AmazonIntentService extends IntentService {
    public AmazonIntentService(String str) {
        super(str);
    }

    public abstract void a();

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        if (intent == null) {
            o7.d("AmazonIntentService", "Ignore: Received (null) Intent");
            return;
        }
        try {
            o7.b("AmazonIntentService", "Service Received: " + intent);
            a();
        } catch (Error e2) {
            stopSelf();
            throw e2;
        } catch (RuntimeException e3) {
            stopSelf();
            throw e3;
        }
    }
}
