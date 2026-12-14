package com.amazon.switchyard.mads.sdk.downloader;

import android.app.Application;
import android.os.Environment;
import com.amazon.switchyard.logging.javax.inject.Inject;
import java.io.File;

/* JADX INFO: loaded from: classes18.dex */
class FileSystemHelper {
    private final Application mContext;
    private final Payload.Props mProps;

    public static class FileSystemException extends Exception {
        public FileSystemException(String str) {
            super(str);
        }
    }

    @Inject
    public FileSystemHelper(Payload.Props props, Application application) {
        this.mProps = props;
        this.mContext = application;
    }

    private File ensureDirectoryExists(File file) throws FileSystemException {
        if (!file.exists() || !file.isDirectory()) {
            if (file.exists() && !file.delete()) {
                throw new FileSystemException("Unable to delete file: " + file.getAbsolutePath());
            }
            if (!file.mkdirs()) {
                throw new FileSystemException("Unable to create directory: " + file.getAbsolutePath());
            }
        }
        return file;
    }

    public File getAppBaseDirectory() throws FileSystemException {
        return ensureDirectoryExists(new File(getAppBundleBaseDirectory(), this.mProps.getAppName()));
    }

    public File getAppBundleBaseDirectory() throws FileSystemException {
        return ensureDirectoryExists(new File(getSdkBaseDirectory(), this.mProps.getAppBundleName()));
    }

    public File getDownloadDirectory() throws FileSystemException {
        File externalFilesDir = this.mContext.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir != null) {
            return externalFilesDir;
        }
        throw new FileSystemException("Storage not available: null external files dir");
    }

    public File getDownloadFileDestination(DownloadType downloadType) throws FileSystemException {
        return downloadType == DownloadType.PATCH ? getPatchFileDestinationPath() : getFullFileDestinationPath();
    }

    public File getFullFileDestinationPath() throws FileSystemException {
        return new File(getAppBaseDirectory(), "full");
    }

    public File getPatchFileDestinationPath() throws FileSystemException {
        return new File(getAppBaseDirectory(), "patch");
    }

    public File getSdkBaseDirectory() throws FileSystemException {
        return ensureDirectoryExists(new File(getDownloadDirectory(), "com.amazon.mads"));
    }
}
