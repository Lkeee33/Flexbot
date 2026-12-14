package com.amazon.rabbit.android.googleplayservices;

import com.amazon.rabbit.chat.bric.ChatView$$ExternalSyntheticLambda0;
import com.bugsnag.android.performance.Span;
import com.bugsnag.android.performance.internal.SpanProcessor;
import com.bugsnag.android.performance.internal.instrumentation.AbstractActivityLifecycleInstrumentation;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class UpdateAPKGooglePlayActivity$$ExternalSyntheticLambda1 implements OnSuccessListener, SpanProcessor {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ UpdateAPKGooglePlayActivity$$ExternalSyntheticLambda1(Object obj) {
        this.f$0 = obj;
    }

    @Override // com.bugsnag.android.performance.internal.SpanProcessor
    public void onEnd(Span span) {
        AbstractActivityLifecycleInstrumentation.startViewLoadSpan$lambda$1$lambda$0((AbstractActivityLifecycleInstrumentation) this.f$0, span);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((ChatView$$ExternalSyntheticLambda0) this.f$0).invoke(obj);
    }
}
