package com.amazon.switchyard.mads.sdk.downloader;

import android.content.pm.PackageManager;
import com.amazon.switchyard.logging.javax.inject.Inject;
import dodola.lib.dspatch.DSPatch;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes18.dex */
class ApkFilePatcher {
    private final DSPatchWrapper mDsPatchWrapper;
    private final FileSystemHelper mHelper;
    private final PackageManager mPackageManager;
    private final String mPackageName;

    public static class DSPatchWrapper {
        @Inject
        public DSPatchWrapper() {
        }

        public int patchLessMemory(RandomAccessFile randomAccessFile, File file, File file2, int i2) throws IOException {
            return DSPatch.patchLessMemory(randomAccessFile, file, file2, 0);
        }
    }

    public enum FailureReason implements Payload.FailureException.Reason {
        STORAGE_NOT_AVAILABLE,
        ORIGINAL_FILE_NOT_FOUND,
        IO_EXCEPTION_DURING_PATCH,
        NON_SUCCESS_RESULT,
        PACKAGE_NAME_NOT_FOUND
    }

    public static class PatchFailureException extends Payload.FailureException {
        public PatchFailureException(Payload.FailureException.Reason reason, String str) {
            super(Payload.FailureException.Step.PATCH, reason, str);
        }

        public PatchFailureException(Payload.FailureException.Reason reason, Throwable th) {
            super(Payload.FailureException.Step.PATCH, reason, th.getMessage());
        }
    }

    @Inject
    public ApkFilePatcher(FileSystemHelper fileSystemHelper, Payload.Props props, PackageManager packageManager, DSPatchWrapper dSPatchWrapper) {
        this.mHelper = fileSystemHelper;
        this.mPackageName = props.getPackageName();
        this.mPackageManager = packageManager;
        this.mDsPatchWrapper = dSPatchWrapper;
    }

    private int doPatchAndGetResult(RandomAccessFile randomAccessFile, File file, File file2) throws PatchFailureException {
        try {
            return this.mDsPatchWrapper.patchLessMemory(randomAccessFile, file, file2, 0);
        } catch (IOException e2) {
            throw new PatchFailureException(FailureReason.IO_EXCEPTION_DURING_PATCH, e2);
        }
    }

    private RandomAccessFile getOriginalApk() throws PatchFailureException {
        String sourceDir = getSourceDir();
        try {
            return new RandomAccessFile(new File(sourceDir), "r");
        } catch (FileNotFoundException unused) {
            throw new PatchFailureException(FailureReason.ORIGINAL_FILE_NOT_FOUND, sourceDir);
        }
    }

    private String getSourceDir() throws PatchFailureException {
        try {
            return this.mPackageManager.getApplicationInfo(this.mPackageName, 128).sourceDir;
        } catch (PackageManager.NameNotFoundException e2) {
            throw new PatchFailureException(FailureReason.PACKAGE_NAME_NOT_FOUND, e2);
        }
    }

    public File patchApk(File file) throws PatchFailureException {
        RandomAccessFile originalApk = getOriginalApk();
        try {
            File fullFileDestinationPath = this.mHelper.getFullFileDestinationPath();
            int iDoPatchAndGetResult = doPatchAndGetResult(originalApk, fullFileDestinationPath, file);
            if (iDoPatchAndGetResult == 1) {
                return fullFileDestinationPath;
            }
            throw new PatchFailureException(FailureReason.NON_SUCCESS_RESULT, String.valueOf(iDoPatchAndGetResult));
        } catch (FileSystemHelper.FileSystemException e2) {
            throw new PatchFailureException(FailureReason.STORAGE_NOT_AVAILABLE, e2.getMessage());
        }
    }
}
