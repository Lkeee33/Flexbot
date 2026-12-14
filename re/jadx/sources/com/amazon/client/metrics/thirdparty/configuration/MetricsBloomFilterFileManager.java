package com.amazon.client.metrics.thirdparty.configuration;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.dp.logger.DPLogger;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes23.dex */
public class MetricsBloomFilterFileManager {
    protected static final String ARCUS_CONFIG_EXTENSION = ".json";
    protected static final String BLOOM_FILTER_EXTENSION = ".bin";
    protected static final String TEMP_ARCUS_DOWNLOAD = "unconfirmed_arcus_json";
    protected static final String TEMP_DOWNLOAD_NAME = "unconfirmed_filter";
    private static final DPLogger log = new DPLogger((Class<?>) MetricsBloomFilterFileManager.class);
    private File mFilterDir;
    private MessageDigest mMD5MessageDigest;

    public MetricsBloomFilterFileManager(File file) {
        this.mFilterDir = file;
        try {
            this.mMD5MessageDigest = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
            this.mMD5MessageDigest = null;
            log.error("MetricsBloomFilterManager", "ERROR - MD5 algorithm does not exist! Allowlist disabled!", new Object[0]);
        }
    }

    private void cleanupOldFilters(final String str) {
        File[] fileArrListFiles = this.mFilterDir.listFiles(new FileFilter() { // from class: com.amazon.client.metrics.thirdparty.configuration.MetricsBloomFilterFileManager.2
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return !file.getName().startsWith(str);
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                DPLogger dPLogger = log;
                dPLogger.info("cleanupOldFilters", "Deleting file " + file.getName(), new Object[0]);
                if (!file.delete()) {
                    dPLogger.warn("cleanupOldFilters", "Failed to delete file! Filename: " + file.getName(), new Object[0]);
                }
            }
        }
    }

    private File createTemporaryDownloadFile(String str) {
        File file = new File(this.mFilterDir, str);
        if (file.exists()) {
            DPLogger dPLogger = log;
            dPLogger.info("createTemporaryDownloadFile", "Non-fully formed file detected, deleting and recreating", new Object[0]);
            if (!file.delete()) {
                dPLogger.error("createTemporaryDownloadFile", "Failed to delete existing temporary file, aborting! Allowlist will not be populated", new Object[0]);
                return null;
            }
        }
        try {
            if (file.createNewFile()) {
                return file;
            }
            log.error("createTemporaryDownloadFile", "Failed to create temporary download file, aborting! Allowlist will not be populated", new Object[0]);
            return null;
        } catch (IOException e2) {
            log.error("createTemporaryDownloadFile", "IOException when creating temporary download file. Aborting!", e2);
            return null;
        }
    }

    private boolean doesFileExistOnDisk(String str) {
        return new File(this.mFilterDir, str).isFile();
    }

    private boolean writeFileToDisk(String str, String str2, byte[] bArr) {
        File fileCreateTemporaryDownloadFile = createTemporaryDownloadFile(str2);
        if (fileCreateTemporaryDownloadFile != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTemporaryDownloadFile);
                try {
                    fileOutputStream.write(bArr);
                    if (fileCreateTemporaryDownloadFile.renameTo(new File(this.mFilterDir, str))) {
                        fileOutputStream.close();
                        return true;
                    }
                    log.error("pullFilterFromS3", "Failed to rename temporary download file to etag, aborting! Allowlist will not be popuated", new Object[0]);
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                log.error("writeArcusConfigToDisk", "Writing bytes to file failed!", e2);
            }
            log.error("writeArcusConfigToDisk", "Writing bytes to file failed!", e2);
        }
        return false;
    }

    public boolean doesArcusConfigExistOnDisk(String str) {
        log.debug("doesArcusConfigExistOnDisk", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Checking against eTag = ", str), new Object[0]);
        return doesFileExistOnDisk(str + ".json");
    }

    public boolean doesBloomFilterExistOnDisk(String str) {
        log.debug("doesBloomFilterExistOnDisk", TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Checking against eTag = ", str), new Object[0]);
        return doesFileExistOnDisk(str + BLOOM_FILTER_EXTENSION);
    }

    public String findEtagForValidComboOnDisk() {
        for (File file : this.mFilterDir.listFiles(new FileFilter() { // from class: com.amazon.client.metrics.thirdparty.configuration.MetricsBloomFilterFileManager.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.getName().endsWith(".json");
            }
        })) {
            String name = file.getName();
            if (!name.isEmpty()) {
                String str = name.split("\\.")[0];
                if (doesFileExistOnDisk(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, BLOOM_FILTER_EXTENSION))) {
                    return str;
                }
            }
        }
        return null;
    }

    public byte[] loadBloomFilterFile(String str, String str2) {
        File file = new File(this.mFilterDir, JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, BLOOM_FILTER_EXTENSION));
        if (!file.exists()) {
            log.error("read bloom filter file from disk to memory", "file doesn't exist on disk " + file.getAbsolutePath(), new Object[0]);
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                int i2 = 0;
                while (i2 < length) {
                    int i3 = fileInputStream.read(bArr, i2, length - i2);
                    if (i3 == -1) {
                        break;
                    }
                    i2 += i3;
                }
                if (i2 < length) {
                    log.error("readBloomFilterFile", "Could not completely read the file " + file.getName(), new Object[0]);
                } else if (validateMd5(bArr, str2)) {
                    fileInputStream.close();
                    return bArr;
                }
                fileInputStream.close();
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException e2) {
            log.error("read bloom filter file from disk to memory", "read file fail", e2);
            return null;
        }
    }

    public JSONObject readArcusFile(String str) {
        File file = new File(this.mFilterDir, JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, ".json"));
        StringBuilder sb = new StringBuilder();
        try {
            FileReader fileReader = new FileReader(file);
            try {
                try {
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        }
                        throw th;
                    }
                    String string = sb.toString();
                    if (string.isEmpty()) {
                        bufferedReader.close();
                        fileReader.close();
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject(string);
                    bufferedReader.close();
                    fileReader.close();
                    return jSONObject;
                } catch (Throwable th4) {
                    throw th4;
                }
                throw th4;
            } catch (Throwable th5) {
                try {
                    fileReader.close();
                } catch (Throwable th6) {
                    th4.addSuppressed(th6);
                }
                throw th5;
            }
        } catch (FileNotFoundException unused) {
            log.warn("readArcusFile", "Arcus file not found! Make sure you're checking it exists first", new Object[0]);
            return null;
        } catch (IOException e2) {
            log.warn("readArcusFile", "Unexpected error occurred while reading file", e2);
            return null;
        } catch (JSONException unused2) {
            log.warn("readArcusFile", "Exception encountered while trying to read Arcus file, seems like file may be malformed", new Object[0]);
            return null;
        }
    }

    public boolean validateMd5(byte[] bArr, String str) {
        if (this.mMD5MessageDigest == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (byte b2 : this.mMD5MessageDigest.digest(bArr)) {
            sb.append(String.format("%02x", Byte.valueOf(b2)));
        }
        String string = sb.toString();
        log.debug("validateMd5", Camera2CameraImpl$$ExternalSyntheticOutline1.m("Expected md5 is ", str, ", calculated md5 is ", string), new Object[0]);
        return str.equals(string);
    }

    public boolean writeNewAllowlistConfigurationToDisk(MetricsAllowlistConfiguration metricsAllowlistConfiguration, byte[] bArr, JSONObject jSONObject) {
        String eTag = metricsAllowlistConfiguration.getETag();
        if (!doesBloomFilterExistOnDisk(eTag) && !writeFileToDisk(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(eTag, BLOOM_FILTER_EXTENSION), TEMP_DOWNLOAD_NAME, bArr)) {
            log.error("writeNewAllowlistConfigurationToDisk", "Bloom filter write failed!", new Object[0]);
            return false;
        }
        if (writeNewArcusConfigToDisk(metricsAllowlistConfiguration, jSONObject)) {
            cleanupOldFilters(eTag);
            return true;
        }
        log.error("writeNewAllowlistConfigurationToDisk", "Arcus json file write failed!", new Object[0]);
        return false;
    }

    public boolean writeNewArcusConfigToDisk(MetricsAllowlistConfiguration metricsAllowlistConfiguration, JSONObject jSONObject) {
        String eTag = metricsAllowlistConfiguration.getETag();
        if (doesArcusConfigExistOnDisk(eTag)) {
            return true;
        }
        return writeFileToDisk(JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(eTag, ".json"), TEMP_ARCUS_DOWNLOAD, jSONObject.toString().getBytes(StandardCharsets.UTF_8));
    }
}
