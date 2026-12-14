package com.amazon.safeguard.enforcement.config;

import android.app.Application;
import androidx.media3.common.MimeTypes;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeguardResourceProviderImpl.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/safeguard/enforcement/config/SafeguardResourceProviderImpl;", "Lcom/amazon/safeguard/enforcement/config/SafeguardResourceProvider;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "localConfigStoragePath", "", "getLocalConfigStoragePath", "()Ljava/lang/String;", "safeguard-config-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafeguardResourceProviderImpl implements SafeguardResourceProvider {
    private final Application application;

    public SafeguardResourceProviderImpl(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
    }

    @Override // com.amazon.safeguard.enforcement.config.SafeguardResourceProvider
    public String getLocalConfigStoragePath() {
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(this.application.getFilesDir().getAbsolutePath(), "/config.json");
    }
}
