package com.mrousavy.camera.core.types;

import com.amazon.rabbit.android.communication.iris.media.uploadmedia.UploadMediaInteractor;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.mrousavy.camera.core.InvalidPathError;
import com.mrousavy.camera.core.utils.FileUtils;
import com.mrousavy.camera.core.utils.OutputFile;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TakeSnapshotOptions.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class TakeSnapshotOptions {
    public static final Companion Companion = new Companion(0);
    public final OutputFile file;
    public final int quality;

    /* JADX INFO: compiled from: TakeSnapshotOptions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mrousavy/camera/core/types/TakeSnapshotOptions$Companion;", "", "<init>", "()V", "react-native-vision-camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static TakeSnapshotOptions fromJSValue(ReactApplicationContext context, ReadableMap map) throws InvalidPathError {
            File cacheDir;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(map, "map");
            int i2 = map.hasKey("quality") ? map.getInt("quality") : 100;
            if (map.hasKey(RabbitGeoStudioLaunchContext.PARAM_PATH)) {
                FileUtils.Companion companion = FileUtils.INSTANCE;
                String string = map.getString(RabbitGeoStudioLaunchContext.PARAM_PATH);
                companion.getClass();
                cacheDir = FileUtils.Companion.getDirectory(string);
            } else {
                cacheDir = context.getCacheDir();
            }
            Intrinsics.checkNotNull(cacheDir);
            return new TakeSnapshotOptions(new OutputFile(context, UploadMediaInteractor.IMAGE_UPLOAD_FILE_EXTENSION, cacheDir), i2);
        }
    }

    public TakeSnapshotOptions(OutputFile file, int i2) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.quality = i2;
    }

    public static TakeSnapshotOptions copy$default(TakeSnapshotOptions takeSnapshotOptions, OutputFile file, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            file = takeSnapshotOptions.file;
        }
        if ((i3 & 2) != 0) {
            i2 = takeSnapshotOptions.quality;
        }
        takeSnapshotOptions.getClass();
        Intrinsics.checkNotNullParameter(file, "file");
        return new TakeSnapshotOptions(file, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TakeSnapshotOptions)) {
            return false;
        }
        TakeSnapshotOptions takeSnapshotOptions = (TakeSnapshotOptions) obj;
        return Intrinsics.areEqual(this.file, takeSnapshotOptions.file) && this.quality == takeSnapshotOptions.quality;
    }

    public final int hashCode() {
        return Integer.hashCode(this.quality) + (this.file.hashCode() * 31);
    }

    public final String toString() {
        return "TakeSnapshotOptions(file=" + this.file + ", quality=" + this.quality + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
