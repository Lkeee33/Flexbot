package com.google.firebase.messaging;

import android.content.Intent;
import com.amazon.rabbit.android.data.gateway.HTTPURLConnectionManager;
import com.amazon.rabbit.android.data.gateway.Transform;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.internal.StaticLayoutBuilderConfigurer;
import com.nimbusds.jose.shaded.gson.internal.ConstructorConstructor;
import com.nimbusds.jose.shaded.gson.internal.ObjectConstructor;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class WakeLockHolder$$ExternalSyntheticLambda0 implements Transform, StaticLayoutBuilderConfigurer, OnCompleteListener, ObjectConstructor {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ WakeLockHolder$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.nimbusds.jose.shaded.gson.internal.ObjectConstructor
    public Object construct() {
        return ConstructorConstructor.lambda$get$2((String) this.f$0);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        WakeLockHolder.completeWakefulIntent((Intent) this.f$0);
    }

    @Override // com.amazon.rabbit.android.data.gateway.Transform
    public Object transform(HttpURLConnection httpURLConnection, InputStream inputStream) {
        return ((HTTPURLConnectionManager) this.f$0).lambda$executeSimpleRequest$1(httpURLConnection, inputStream);
    }
}
