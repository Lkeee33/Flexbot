package com.withpersona.sdk2.inquiry.internal;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import androidx.fragment.app.FragmentActivity;
import coil3.ImageLoader;
import coil3.request.ImageRequestsKt;
import dagger.Module;
import dagger.Provides;
import java.util.Locale;
import javax.inject.Singleton;
import kotlin.LazyKt__LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InquiryActivityModule.kt */
/* JADX INFO: loaded from: classes19.dex */
@Module
public final class InquiryActivityModule {
    public final Application application;
    public final CoroutineScope lifecycleCoroutineScope;
    public final Context localeOverrideContext;

    public InquiryActivityModule(FragmentActivity activity, String str, CoroutineScope lifecycleCoroutineScope) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "lifecycleCoroutineScope");
        this.lifecycleCoroutineScope = lifecycleCoroutineScope;
        Application application = activity.getApplication();
        this.application = application;
        Context contextCreateConfigurationContext = null;
        if (str != null) {
            String str2 = !StringsKt__StringsKt.isBlank(str) ? str : null;
            if (str2 != null) {
                Configuration configuration = new Configuration(application.getResources().getConfiguration());
                configuration.setLocale(Locale.forLanguageTag(StringsKt__StringsJVMKt.replace$default(str2, "_", "-", false, 4, (Object) null)));
                contextCreateConfigurationContext = application.createConfigurationContext(configuration);
            }
        }
        this.localeOverrideContext = contextCreateConfigurationContext;
    }

    @Provides
    public final Application application() {
        Application application = this.application;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        return application;
    }

    @Provides
    public final Context context() {
        Context context = this.localeOverrideContext;
        if (context != null) {
            return context;
        }
        Context applicationContext = this.application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Provides
    @Singleton
    public final ImageLoader imageLoader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageLoader.Builder builderCrossfade = ImageRequestsKt.crossfade(new ImageLoader.Builder(context), true);
        builderCrossfade.getClass();
        builderCrossfade.diskCacheLazy = LazyKt__LazyKt.lazyOf(null);
        return builderCrossfade.build();
    }

    @Provides
    public final CoroutineScope lifecycleCoroutineScope() {
        return this.lifecycleCoroutineScope;
    }
}
