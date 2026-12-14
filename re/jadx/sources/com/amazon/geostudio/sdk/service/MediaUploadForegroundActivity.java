package com.amazon.geostudio.sdk.service;

import android.content.Context;
import com.amazon.geostudio.sdk.media.MediaBackgroundActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaUploadForegroundActivity.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/geostudio/sdk/service/MediaUploadForegroundActivity;", "Lcom/amazon/geostudio/sdk/media/MediaBackgroundActivity;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "begin", "", "end", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MediaUploadForegroundActivity implements MediaBackgroundActivity {
    private final Context appContext;

    public MediaUploadForegroundActivity(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.amazon.geostudio.sdk.media.MediaBackgroundActivity
    public void begin() {
        MediaUploadService.INSTANCE.acquire(this.appContext);
    }

    @Override // com.amazon.geostudio.sdk.media.MediaBackgroundActivity
    public void end() {
        MediaUploadService.INSTANCE.release(this.appContext);
    }
}
