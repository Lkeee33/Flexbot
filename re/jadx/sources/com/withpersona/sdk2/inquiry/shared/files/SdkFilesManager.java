package com.withpersona.sdk2.inquiry.shared.files;

import android.content.ContextWrapper;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkFilesManager.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SdkFilesManager {
    public final boolean collectionModeEnabled;
    public final File sdkCacheDir;
    public final File sessionCacheDir;
    public final File sessionDir;

    public SdkFilesManager(ContextWrapper context, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.collectionModeEnabled = z2;
        File file = new File(context.getCacheDir(), ".com.withpersona.sdk2.inquiry");
        this.sdkCacheDir = file;
        this.sessionDir = new File(new File(context.getFilesDir(), ".com.withpersona.sdk2.inquiry"), "sess");
        this.sessionCacheDir = new File(file, "sess");
    }

    public static void ensureFolder(File file) {
        if (file.exists()) {
            if (!file.isFile()) {
                return;
            } else {
                file.delete();
            }
        }
        file.mkdirs();
    }

    public final File newRandomSdkCacheFile(String extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        File file = this.sdkCacheDir;
        ensureFolder(file);
        return new File(file, UUID.randomUUID() + InstructionFileId.DOT + extension);
    }

    public final File newRandomSessionCacheFile(String extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        File file = this.sessionCacheDir;
        ensureFolder(file);
        return new File(file, UUID.randomUUID() + InstructionFileId.DOT + extension);
    }

    public final File newRandomSessionFile(String extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        if (this.collectionModeEnabled) {
            return newRandomSdkCacheFile(extension);
        }
        File file = this.sessionDir;
        ensureFolder(file);
        return new File(file, UUID.randomUUID() + InstructionFileId.DOT + extension);
    }
}
