package com.amazon.geospatial.offline.storage;

import android.content.Context;
import com.amazon.geospatial.offline.storage.interfaces.IFileSourceWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.storage.FileSource;

/* JADX INFO: compiled from: FileSourceWrapper.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/geospatial/offline/storage/FileSourceWrapper;", "Lcom/amazon/geospatial/offline/storage/interfaces/IFileSourceWrapper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "fileSource", "Lorg/maplibre/android/storage/FileSource;", "kotlin.jvm.PlatformType", "activateFileSource", "", "deactivate", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FileSourceWrapper implements IFileSourceWrapper {
    private final FileSource fileSource;

    public FileSourceWrapper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.fileSource = FileSource.getInstance(context);
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IFileSourceWrapper
    public void activateFileSource() {
        this.fileSource.activate();
    }

    @Override // com.amazon.geospatial.offline.storage.interfaces.IFileSourceWrapper
    public void deactivate() {
        this.fileSource.deactivate();
    }
}
