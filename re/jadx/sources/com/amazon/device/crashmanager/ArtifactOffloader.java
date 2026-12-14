package com.amazon.device.crashmanager;

import a.C0742g$$ExternalSyntheticOutline0;
import android.os.Environment;
import com.amazon.client.metrics.common.MetricEvent;
import com.amazon.device.crashmanager.metrics.MetricsConstants;
import com.amazon.device.crashmanager.source.ArtifactSource;
import com.amazon.device.utils.det.MediaScannerHelper;
import com.amazon.device.utils.det.StatusNotifier;
import com.amazon.dp.logger.DPLogger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes23.dex */
class ArtifactOffloader {
    private static final String LOG_FILE_PREFIX = "crashes_";
    private static final String LOG_FILE_SUFFIX = ".zip";
    private final List<ArtifactSource> mArtifactSources;
    private final String mDeviceSerialNumber;
    private final MediaScannerHelper mMediaScannerHelper;
    private final StatusNotifier mStatusNotifier;
    private static final DPLogger log = new DPLogger("CrashManager.ArtifactOffloader");
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd.hhmmss.SSS", Locale.US);
    private static final File LOGS_DIR = new File(Environment.getExternalStorageDirectory(), "KindleLogs");
    private static final File TEMP_LOGS_DIR = new File(Environment.getExternalStorageDirectory(), "tmp/crashes");

    public ArtifactOffloader(List<ArtifactSource> list, StatusNotifier statusNotifier, MediaScannerHelper mediaScannerHelper, String str) {
        if (list == null) {
            throw new IllegalArgumentException("Artifact sources must not be null.");
        }
        if (statusNotifier == null) {
            throw new IllegalArgumentException("StatusNotifier must not be null.");
        }
        if (mediaScannerHelper == null) {
            throw new IllegalArgumentException("MediaScannerHelper must not be null.");
        }
        this.mArtifactSources = list;
        this.mStatusNotifier = statusNotifier;
        this.mMediaScannerHelper = mediaScannerHelper;
        this.mDeviceSerialNumber = (str == null || str.trim().isEmpty()) ? "UNKNOWN_DSN" : str;
    }

    private File createTempFile() {
        File file = new File(TEMP_LOGS_DIR, LOG_FILE_PREFIX + this.mDeviceSerialNumber + "_" + DATE_FORMAT.format(new Date()) + LOG_FILE_SUFFIX);
        log.debug("createTempFile", "Creating temp file", file.getAbsolutePath());
        file.getParentFile().mkdirs();
        return file;
    }

    private ZipOutputStream getZipStream(File file) throws IOException {
        log.debug("getNextZipStream", "Creating stream for", file.getAbsolutePath());
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
        zipOutputStream.setLevel(9);
        zipOutputStream.setMethod(8);
        return zipOutputStream;
    }

    private boolean renameFile(File file) {
        File file2 = new File(LOGS_DIR, LOG_FILE_PREFIX + this.mDeviceSerialNumber + "_" + DATE_FORMAT.format(new Date()) + LOG_FILE_SUFFIX);
        file2.getParentFile().mkdirs();
        boolean zRenameTo = file.renameTo(file2);
        if (!zRenameTo) {
            log.info("RenameLogFile", "Unable to rename logfile", "OldFile", file.getAbsolutePath(), "NewFile", file2.getAbsolutePath());
        }
        return zRenameTo;
    }

    public String generateOffloadFileName(String str, long j2) {
        Date date = new Date(j2);
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, "_");
        sbM.append(DATE_FORMAT.format(date));
        return sbM.toString();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x011f  */
    public int offloadArtifacts(MetricEvent metricEvent, int i2) throws Throwable {
        File fileCreateTempFile;
        int i3;
        Iterator<ArtifactSource> it;
        int i4;
        byte[] bArr = new byte[10000];
        int i5 = 0;
        log.info("offloadArtifacts", "Offloading artifacts.", new Object[0]);
        this.mStatusNotifier.fireNotification("Offloading Crashes", i2);
        ZipOutputStream zipStream = null;
        try {
            Iterator<ArtifactSource> it2 = this.mArtifactSources.iterator();
            fileCreateTempFile = null;
            i3 = 0;
            while (it2.hasNext()) {
                try {
                    try {
                        ArtifactSource next = it2.next();
                        try {
                            log.debug("offloadArtifacts", "Offloading Artifacts for source: " + next.getClass().getSimpleName(), new Object[i5]);
                            while (true) {
                                try {
                                    Artifact nextArtifact = next.getNextArtifact(metricEvent, CrashManagerActions.ARTIFACT_OFFLOAD);
                                    if (nextArtifact == null) {
                                        break;
                                    }
                                    if (zipStream == null) {
                                        try {
                                            fileCreateTempFile = createTempFile();
                                            zipStream = getZipStream(fileCreateTempFile);
                                        } catch (IOException e2) {
                                            throw new IllegalStateException("Failed to create zip output stream.", e2);
                                        }
                                    }
                                    it = it2;
                                    try {
                                        zipStream.putNextEntry(new ZipEntry(generateOffloadFileName(nextArtifact.getTag(), nextArtifact.getCreationTimeUTCMillis())));
                                        InputStream inputStream = nextArtifact.getInputStream();
                                        while (inputStream.available() > 0 && (i4 = inputStream.read(bArr)) != -1) {
                                            try {
                                                zipStream.write(bArr, 0, i4);
                                            } catch (Throwable th) {
                                                inputStream.close();
                                                throw th;
                                            }
                                        }
                                        inputStream.close();
                                        zipStream.closeEntry();
                                        i3++;
                                        this.mStatusNotifier.updateFilesCount(i3);
                                        it2 = it;
                                    } catch (IOException e3) {
                                        e = e3;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    it = it2;
                                }
                                log.error(MetricsConstants.SOURCE_NAME_OFFLOAD_CRASH, "IOException while offloading crashes.", e);
                                it2 = it;
                                i5 = 0;
                            }
                            it = it2;
                        } catch (IOException e5) {
                            e = e5;
                        }
                        it2 = it;
                        i5 = 0;
                    } catch (Exception e6) {
                        e = e6;
                        log.error("createOffloaderAndOffload", "Exception thrown while offloading crashes.", e);
                        this.mMediaScannerHelper.scanDirectory(LOGS_DIR);
                        if (zipStream != null) {
                        }
                        this.mStatusNotifier.fireNotification("Finished offloading Crashes", i2);
                        log.debug(MetricsConstants.SOURCE_NAME_OFFLOAD_CRASH, "Done offloading crashes", new Object[0]);
                        return i3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.mMediaScannerHelper.scanDirectory(LOGS_DIR);
                    if (zipStream != null) {
                        zipStream.close();
                        renameFile(fileCreateTempFile);
                    }
                    this.mStatusNotifier.fireNotification("Finished offloading Crashes", i2);
                    throw th;
                }
            }
            this.mMediaScannerHelper.scanDirectory(LOGS_DIR);
            if (zipStream != null) {
                zipStream.close();
                renameFile(fileCreateTempFile);
            }
        } catch (Exception e7) {
            e = e7;
            fileCreateTempFile = null;
            i3 = 0;
        } catch (Throwable th3) {
            th = th3;
            fileCreateTempFile = null;
            this.mMediaScannerHelper.scanDirectory(LOGS_DIR);
            if (zipStream != null) {
                zipStream.close();
                renameFile(fileCreateTempFile);
            }
            this.mStatusNotifier.fireNotification("Finished offloading Crashes", i2);
            throw th;
        }
        this.mStatusNotifier.fireNotification("Finished offloading Crashes", i2);
        log.debug(MetricsConstants.SOURCE_NAME_OFFLOAD_CRASH, "Done offloading crashes", new Object[0]);
        return i3;
    }
}
