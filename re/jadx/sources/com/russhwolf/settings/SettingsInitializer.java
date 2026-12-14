package com.russhwolf.settings;

import android.content.Context;
import androidx.startup.Initializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoArg.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/russhwolf/settings/SettingsInitializer;", "Landroidx/startup/Initializer;", "Landroid/content/Context;", "<init>", "()V", "multiplatform-settings-no-arg_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SettingsInitializer implements Initializer<Context> {
    @Override // androidx.startup.Initializer
    public final Context create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        NoArgKt.appContext = applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "also(...)");
        return applicationContext;
    }

    @Override // androidx.startup.Initializer
    public final List<Class<? extends Initializer<?>>> dependencies() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
