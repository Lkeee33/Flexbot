package com.amazon.majixplatform.external;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapsPathHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/majixplatform/external/MapsPathHelper;", "", "getDataDirectoryPath", "", "context", "Landroid/content/Context;", "getRendererResourcesPath", "getLegacyDataDirectoryPath", "getLegacyRendererResourcesPath", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MapsPathHelper {
    String getDataDirectoryPath(Context context);

    String getLegacyDataDirectoryPath(Context context);

    String getLegacyRendererResourcesPath(Context context);

    String getRendererResourcesPath(Context context);
}
