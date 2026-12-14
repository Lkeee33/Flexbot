package com.amazon.rabbit.android.dagger;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.presentation.support.SDSWebViewSupportHandlerImpl;
import com.amazon.rabbit.android.shared.callsupport.SDSWebViewSupportHandler;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallSupportModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/dagger/CallSupportModule;", "", "<init>", "()V", "provideWebViewSupportHandler", "Lcom/amazon/rabbit/android/shared/callsupport/SDSWebViewSupportHandler;", "impl", "Lcom/amazon/rabbit/android/presentation/support/SDSWebViewSupportHandlerImpl;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(complete = false, library = true)
public final class CallSupportModule {
    public static final int $stable = 0;

    @Provides
    @Singleton
    public final SDSWebViewSupportHandler provideWebViewSupportHandler(SDSWebViewSupportHandlerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
