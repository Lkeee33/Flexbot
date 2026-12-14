package com.amazon.rabbit.android.app.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.flavor.AppFlavor;
import com.amazon.rabbit.android.location.LocationAttributes;
import dagger.Module;
import kotlin.Metadata;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: HttpServicesDaggerModule.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/app/platform/HttpServicesDaggerModule;", "", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, injects = {LocationAttributes.class, AppFlavor.class, OkHttpClient.class}, library = true)
public final class HttpServicesDaggerModule {
    public static final int $stable = 0;
}
