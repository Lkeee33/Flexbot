package com.amazon.rabbit.android.auth;

import android.content.Context;
import com.amazon.identity.auth.device.api.MAPInit;
import com.amazon.rabbit.android.business.authentication.AuthInitializer;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAPInitializer.kt */
/* JADX INFO: loaded from: classes27.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/auth/MAPInitializer;", "Lcom/amazon/rabbit/android/business/authentication/AuthInitializer;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "initialize", "", "RabbitAndroidAuth_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MAPInitializer implements AuthInitializer {
    private final Context context;

    @Inject
    public MAPInitializer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.amazon.rabbit.android.business.authentication.AuthInitializer
    public void initialize() {
        MAPInit.getInstance(this.context).initialize();
    }
}
