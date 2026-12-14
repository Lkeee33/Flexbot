package com.scandit.datacapture.core.internal.sdk.localization;

import android.content.Context;
import android.content.res.Resources;
import com.scandit.datacapture.core.internal.sdk.AppAndroidEnvironment;
import com.scandit.datacapture.core.internal.sdk.utils.ResourceResolver;
import com.scandit.internal.sdk.bar.Localizer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class AndroidLocalizer extends Localizer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f7067a;

    public AndroidLocalizer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7067a = context.getResources();
    }

    @Override // com.scandit.internal.sdk.bar.Localizer
    public final String getLocalizedString(String name, String defaultLocalizer) {
        Intrinsics.checkNotNullParameter(name, "key");
        Intrinsics.checkNotNullParameter(defaultLocalizer, "defaultLocalizer");
        ResourceResolver.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter("string", "type");
        AppAndroidEnvironment.INSTANCE.getClass();
        int identifier = AppAndroidEnvironment.getApplicationContext().getResources().getIdentifier(name, "string", AppAndroidEnvironment.getApplicationContext().getPackageName());
        if (identifier == 0) {
            return defaultLocalizer;
        }
        String string = this.f7067a.getString(identifier);
        Intrinsics.checkNotNull(string);
        return string;
    }
}
