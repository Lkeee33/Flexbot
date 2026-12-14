package com.amazon.majixplatform.internal.mapbox;

import android.content.Context;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.external.MapsPathHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PathHelper.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/majixplatform/internal/mapbox/PathHelper;", "Lcom/amazon/majixplatform/external/MapsPathHelper;", "<init>", "()V", "ATLAS_PATH_OFFLINE_DIR", "", "GRAN_TORINO_LEGACY_DIR", "ATLAS_PATH", "getDataDirectoryPath", "context", "Landroid/content/Context;", "getRendererResourcesPath", "getLegacyDataDirectoryPath", "getLegacyRendererResourcesPath", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PathHelper implements MapsPathHelper {
    private static final String ATLAS_PATH = "/atlas";
    private static final String ATLAS_PATH_OFFLINE_DIR = "/.atlas/";
    private static final String GRAN_TORINO_LEGACY_DIR = "/.grantorino/";
    public static final PathHelper INSTANCE = new PathHelper();

    private PathHelper() {
    }

    @Override // com.amazon.majixplatform.external.MapsPathHelper
    public String getDataDirectoryPath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(context.getFilesDir().getAbsolutePath(), ATLAS_PATH_OFFLINE_DIR);
    }

    @Override // com.amazon.majixplatform.external.MapsPathHelper
    public String getLegacyDataDirectoryPath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(context.getFilesDir().getAbsolutePath(), GRAN_TORINO_LEGACY_DIR);
    }

    @Override // com.amazon.majixplatform.external.MapsPathHelper
    public String getLegacyRendererResourcesPath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String absolutePath = context.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // com.amazon.majixplatform.external.MapsPathHelper
    public String getRendererResourcesPath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(context.getFilesDir().getAbsolutePath(), ATLAS_PATH);
    }
}
