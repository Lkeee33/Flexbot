package com.amazon.geostudio.sdk.renderer;

import android.content.Context;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.core.content.FileProvider;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoStudioCaptureFileProvider.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/geostudio/sdk/renderer/GeoStudioCaptureFileProvider;", "Landroidx/core/content/FileProvider;", "<init>", "()V", "Companion", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoStudioCaptureFileProvider extends FileProvider {
    private static final String AUTHORITY_SUFFIX = ".geostudio.capture.fileprovider";
    private static final String CAPTURE_DIR = "geostudio_capture";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "GeoStudioCapture";
    private static volatile File captureDir;

    /* JADX INFO: compiled from: GeoStudioCaptureFileProvider.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/geostudio/sdk/renderer/GeoStudioCaptureFileProvider$Companion;", "", "<init>", "()V", "TAG", "", "AUTHORITY_SUFFIX", "CAPTURE_DIR", "captureDir", "Ljava/io/File;", "authority", "context", "Landroid/content/Context;", "GeoStudioAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String authority(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(context.getPackageName(), GeoStudioCaptureFileProvider.AUTHORITY_SUFFIX);
        }

        public final File captureDir(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            File file = GeoStudioCaptureFileProvider.captureDir;
            if (file == null) {
                synchronized (this) {
                    file = GeoStudioCaptureFileProvider.captureDir;
                    if (file == null) {
                        file = new File(context.getCacheDir(), GeoStudioCaptureFileProvider.CAPTURE_DIR);
                        GeoStudioCaptureFileProvider.captureDir = file;
                    }
                }
            }
            if (!GeoStudioCaptureFileProviderKt.ensureDirectory(file)) {
                MotionLayout$$ExternalSyntheticOutline0.m("Could not create the capture dir; a capture will fail: ", file.getAbsolutePath(), GeoStudioCaptureFileProvider.TAG);
            }
            return file;
        }
    }
}
