package com.amazon.switchyard.logging;

import com.amazon.switchyard.logging.util.LogConstants;
import com.google.common.base.Charsets;
import com.google.common.io.Closer;
import com.google.common.io.Files;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.bouncycastle.crypto.engines.AESEngine$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes18.dex */
@Singleton
class LogFileManager implements LogUploader.UploadObserver {
    static final String ACTIVE_LOG_NAME = "active-log";
    static final String ARCHIVED_LOG_FORMAT = "log-%s-%04d";
    static final String ISO_8601_DATE_FORMAT = "yyyyMMdd'T'HHmmss.SSS'Z'";
    static final String LOG_FOLDER_NAME = "com.amazon.switchyard.logging";
    private static final String TAG = "com.amazon.switchyard.logging.LogFileManager";
    private final LogCallbacks logCallbacks;
    private final LogConfig logConfig;
    private LogHeader logHeader;
    private final RemoteLoggingSdkEventPublisher remoteLoggingSdkEventPublisher;
    private final LogUploader uploader;
    private final Object filesLock = new Object();
    private final Queue<File> pendingUploads = new LinkedList();
    private File uploadingLogFile = null;
    private final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ISO_8601_DATE_FORMAT, Locale.US);
    private final FilenameFilter archiveLogFileNameFilter = new ArchivedLogFileNameFilter(this, 0);

    public class ArchivedLogFileNameFilter implements FilenameFilter {
        private ArchivedLogFileNameFilter() {
        }

        public /* synthetic */ ArchivedLogFileNameFilter(LogFileManager logFileManager, int i2) {
            this();
        }

        private boolean isArchivedLogFile(String str) {
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length == 3) {
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                String str4 = strArrSplit[2];
                try {
                    LogFileManager.this.simpleDateFormat.parse(str3);
                    if ("log".equals(str2)) {
                        Integer.parseInt(str4);
                        return true;
                    }
                } catch (NumberFormatException | ParseException unused) {
                }
            }
            return false;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            if (isArchivedLogFile(str)) {
                return true;
            }
            if (LogFileManager.ACTIVE_LOG_NAME.equals(str)) {
                return false;
            }
            LogFileManager.this.deleteFileAndRecordWithReason(file, LogConstants.UNKNOWN_FILE);
            return false;
        }
    }

    @Inject
    public LogFileManager(LogConfig logConfig, LogCallbacks logCallbacks, LogUploader logUploader, RemoteLoggingSdkEventPublisher remoteLoggingSdkEventPublisher, LogHeader logHeader) {
        this.logConfig = logConfig;
        this.logCallbacks = logCallbacks;
        this.uploader = logUploader;
        this.remoteLoggingSdkEventPublisher = remoteLoggingSdkEventPublisher;
        this.logHeader = logHeader;
    }

    private void archiveLogFile(File file) {
        File file2;
        String str = this.simpleDateFormat.format(new Date());
        synchronized (this.filesLock) {
            int i2 = 0;
            do {
                file2 = new File(getLogFolder(), String.format(Locale.US, ARCHIVED_LOG_FORMAT, str, Integer.valueOf(i2)));
                i2++;
            } while (file2.exists());
            Files.move(file, file2.getAbsoluteFile());
            this.remoteLoggingSdkEventPublisher.recordLogFileArchivedEvent(file2.getName(), file2.length());
        }
    }

    private void beginNextUpload() {
        synchronized (this.pendingUploads) {
            try {
                File filePoll = this.pendingUploads.poll();
                this.uploadingLogFile = filePoll;
                if (filePoll != null) {
                    this.uploader.uploadLogsAsync(filePoll, this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteFileAndRecordWithReason(File file, String str) {
        this.remoteLoggingSdkEventPublisher.recordLogFileDeletionEvent(str, file.length(), file.getName(), file.delete());
    }

    private void maybeDeleteOldLogs() {
        synchronized (this.pendingUploads) {
            synchronized (this.filesLock) {
                try {
                    ArrayList<File> archivedLogFilesOldestToNewest = getArchivedLogFilesOldestToNewest();
                    int size = archivedLogFilesOldestToNewest.size() - this.logConfig.getMaxRotatedLogCount();
                    int i2 = 0;
                    for (int i3 = 0; i2 < size && i3 < archivedLogFilesOldestToNewest.size(); i3++) {
                        File file = archivedLogFilesOldestToNewest.get(i3);
                        if (!file.equals(this.uploadingLogFile)) {
                            this.pendingUploads.remove(file);
                            deleteFileAndRecordWithReason(file, LogConstants.OLD_FILE);
                            i2++;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void maybeUploadFiles() {
        if (this.logConfig.isUploadOn()) {
            uploadFilesToClearDisk();
        }
    }

    private void rotateActiveLogFileIfHeaderChanged() {
        synchronized (this.filesLock) {
            try {
                File file = new File(getLogFolder(), ACTIVE_LOG_NAME);
                if (file.exists() && !this.logHeader.createHeader().equals(this.logHeader.readMetadata(file))) {
                    archiveLogFile(file);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void writeCustomHeader(FileOutputStream fileOutputStream) throws IOException {
        String strM;
        LogCallbacks logCallbacks = this.logCallbacks;
        if (logCallbacks == null) {
            return;
        }
        try {
            strM = logCallbacks.getCustomHeader();
            if (strM != null && strM.length() > this.logConfig.getRotatedLogFileSize() / 2) {
                Locale locale = Locale.US;
                strM = "Dropped custom header because it's length:" + strM.length() + " bytes was larger than half the file.";
            }
        } catch (Exception e2) {
            strM = AESEngine$$ExternalSyntheticOutline0.m(e2, new StringBuilder("Exception generating custom header:\n"));
        }
        if (strM != null) {
            Charset charset = Charsets.UTF_8;
            fileOutputStream.write("[ApplicationMetaData]\n".getBytes(charset));
            fileOutputStream.write(strM.getBytes(charset));
            fileOutputStream.write("\n".getBytes(charset));
        }
    }

    private void writeHeader(File file) throws Throwable {
        Closer closerCreate = Closer.create();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        closerCreate.register(fileOutputStream);
        try {
            fileOutputStream.write(this.logHeader.createMetadata().getBytes(Charsets.UTF_8));
            writeCustomHeader(fileOutputStream);
        } finally {
            closerCreate.close();
        }
    }

    public File getActiveLogFile() throws IOException {
        File file;
        synchronized (this.filesLock) {
            try {
                rotateActiveLogFileIfHeaderChanged();
                file = new File(getLogFolder(), ACTIVE_LOG_NAME);
                if (!file.exists()) {
                    file.createNewFile();
                    writeHeader(file);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public ArrayList<File> getArchivedLogFilesOldestToNewest() {
        synchronized (this.filesLock) {
            try {
                String[] list = getLogFolder().list(this.archiveLogFileNameFilter);
                if (list == null) {
                    return new ArrayList<>();
                }
                Arrays.sort(list);
                ArrayList<File> arrayList = new ArrayList<>(list.length);
                for (String str : list) {
                    arrayList.add(new File(getLogFolder(), str));
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public File getLogFolder() {
        File file = new File(System.getProperty("java.io.tmpdir"), "com.amazon.switchyard.logging");
        if (!file.exists() || file.isFile()) {
            file.delete();
            if (!file.mkdir()) {
                throw new IllegalStateException("Unable to create folder in temp dir to store log files, folder name:" + file.getAbsolutePath());
            }
        }
        return file;
    }

    public void onLogFileReadyForArchive(File file) {
        archiveLogFile(file);
        maybeUploadFiles();
        maybeDeleteOldLogs();
    }

    @Override // com.amazon.switchyard.logging.LogUploader.UploadObserver
    public void onUploadFailed(File file) {
        synchronized (this.pendingUploads) {
            this.uploadingLogFile = null;
        }
    }

    @Override // com.amazon.switchyard.logging.LogUploader.UploadObserver
    public void onUploadSucceeded(File file) {
        beginNextUpload();
        synchronized (this.filesLock) {
            deleteFileAndRecordWithReason(file, LogConstants.UPLOAD_SUCCESS);
        }
    }

    public void uploadFilesToClearDisk() {
        synchronized (this.pendingUploads) {
            synchronized (this.filesLock) {
                try {
                    for (File file : getArchivedLogFilesOldestToNewest()) {
                        if (!this.pendingUploads.contains(file) && !file.equals(this.uploadingLogFile)) {
                            if (this.uploadingLogFile == null) {
                                this.uploadingLogFile = file;
                                this.uploader.uploadLogsAsync(file, this);
                            } else {
                                this.pendingUploads.offer(file);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
