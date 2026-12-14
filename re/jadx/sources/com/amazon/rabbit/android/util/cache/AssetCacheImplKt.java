package com.amazon.rabbit.android.util.cache;

import androidx.exifinterface.media.ExifInterface;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AssetCacheImpl.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¨\u0006\u0007"}, d2 = {"defaultWriteExifTags", "", "file", "Ljava/io/File;", "exifTags", "", "", "RabbitAndroidCommon_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AssetCacheImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void defaultWriteExifTags(File file, Map<String, String> map) throws Throwable {
        ExifInterface exifInterface = new ExifInterface(file);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            exifInterface.setAttribute(entry.getKey(), entry.getValue());
        }
        exifInterface.saveAttributes();
    }
}
