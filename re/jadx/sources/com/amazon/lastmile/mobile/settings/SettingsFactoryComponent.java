package com.amazon.lastmile.mobile.settings;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

/* JADX INFO: compiled from: SettingsFactoryComponent.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/settings/SettingsFactoryComponent;", "", "providesSettingsFactory", "Lcom/amazon/lastmile/mobile/settings/SettingsFactory;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "integration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SettingsFactoryComponent {

    /* JADX INFO: compiled from: SettingsFactoryComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static SettingsFactory providesSettingsFactory(SettingsFactoryComponent settingsFactoryComponent, Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            return SettingsFactoryComponent.super.providesSettingsFactory(application);
        }
    }

    default SettingsFactory providesSettingsFactory(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return new SettingsFactoryImpl(Path.Companion.get$default(Path.Companion, JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(application.getFilesDir().getAbsolutePath(), "/settings"), false, 1, (Object) null));
    }
}
