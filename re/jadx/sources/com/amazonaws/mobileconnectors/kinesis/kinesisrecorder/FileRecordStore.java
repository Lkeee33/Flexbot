package com.amazonaws.mobileconnectors.kinesis.kinesisrecorder;

import a.G$$ExternalSyntheticOutline0;
import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.util.StringUtils;
import com.facebook.cache.disk.DefaultDiskStorage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes18.dex */
class FileRecordStore {
    private static final Log LOGGER = LogFactory.getLog((Class<?>) FileRecordStore.class);
    private final ReentrantLock accessLock = new ReentrantLock(true);
    private final FileManager fileManager;
    private final long maxStorageSize;
    private File recordFile;
    private final String recordFileName;

    public class RecordIterator implements Iterator<String> {
        int linesRead = 0;
        String nextBuffer = null;
        BufferedReader reader = null;
        boolean isEndOfFile = false;

        public RecordIterator() {
        }

        private void resetReader() throws IOException {
            tryCloseReader();
            this.linesRead = 0;
            this.nextBuffer = null;
            this.isEndOfFile = false;
        }

        private void tryCloseReader() throws IOException {
            BufferedReader bufferedReader = this.reader;
            if (bufferedReader != null) {
                bufferedReader.close();
                this.reader = null;
            }
        }

        private boolean tryOpenReader() throws FileNotFoundException {
            if (this.reader != null) {
                return true;
            }
            if (this.isEndOfFile) {
                return false;
            }
            this.reader = new BufferedReader(new InputStreamReader(FileRecordStore.this.fileManager.newInputStream(FileRecordStore.this.recordFile), StringUtils.UTF8));
            return true;
        }

        public void close() throws IOException {
            tryCloseReader();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            FileRecordStore.this.accessLock.lock();
            try {
                try {
                    boolean z2 = true;
                    if (this.nextBuffer == null) {
                        if (!tryOpenReader()) {
                            FileRecordStore.this.accessLock.unlock();
                            return false;
                        }
                        try {
                            this.nextBuffer = this.reader.readLine();
                        } catch (IOException unused) {
                            this.nextBuffer = null;
                        }
                        if (this.nextBuffer == null) {
                            this.isEndOfFile = true;
                            tryCloseReader();
                            z2 = false;
                        }
                    }
                    FileRecordStore.this.accessLock.unlock();
                    return z2;
                } catch (Throwable th) {
                    FileRecordStore.this.accessLock.unlock();
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                throw new AmazonClientException("Cannot find records file", e2);
            } catch (IOException e3) {
                throw new AmazonClientException("IO Error", e3);
            }
        }

        @Override // java.util.Iterator
        public String next() {
            String line;
            FileRecordStore.this.accessLock.lock();
            try {
                try {
                    String str = this.nextBuffer;
                    if (str != null) {
                        this.linesRead++;
                        this.nextBuffer = null;
                    } else {
                        if (!tryOpenReader()) {
                            FileRecordStore.this.accessLock.unlock();
                            return null;
                        }
                        boolean z2 = false;
                        loop0: while (true) {
                            line = null;
                            while (!z2) {
                                try {
                                    line = this.reader.readLine();
                                    z2 = true;
                                } catch (IOException unused) {
                                    z2 = true;
                                }
                            }
                            break loop0;
                        }
                        if (line != null) {
                            this.linesRead++;
                        } else {
                            this.isEndOfFile = true;
                            tryCloseReader();
                        }
                        str = line;
                    }
                    FileRecordStore.this.accessLock.unlock();
                    return str;
                } catch (FileNotFoundException e2) {
                    throw new AmazonClientException("Cannot find records file", e2);
                } catch (IOException e3) {
                    throw new AmazonClientException("IO Error", e3);
                }
            } catch (Throwable th) {
                FileRecordStore.this.accessLock.unlock();
                throw th;
            }
        }

        public String peek() {
            FileRecordStore.this.accessLock.lock();
            try {
                hasNext();
                return this.nextBuffer;
            } finally {
                FileRecordStore.this.accessLock.unlock();
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("The remove() operation is not supported for this iterator");
        }

        public void removeAllRecords() throws IOException {
            FileRecordStore.this.accessLock.lock();
            try {
                FileRecordStore.this.deleteAllRecords();
                resetReader();
            } finally {
                FileRecordStore.this.accessLock.unlock();
            }
        }

        public void removeReadRecords() throws IOException {
            FileRecordStore.this.accessLock.lock();
            try {
                FileRecordStore.this.deleteReadRecords(this.linesRead);
                resetReader();
            } finally {
                FileRecordStore.this.accessLock.unlock();
            }
        }
    }

    public FileRecordStore(File file, String str, long j2) {
        this.fileManager = new FileManager(file);
        this.recordFileName = str;
        this.maxStorageSize = j2;
        try {
            tryCreateRecordsFile();
        } catch (IOException e2) {
            throw new AmazonClientException("Failed to create file store", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File deleteAllRecords() throws IOException {
        File fileCreateDirectory = this.fileManager.createDirectory(Constants.RECORDS_DIRECTORY);
        this.recordFile.delete();
        File fileCreateFile = this.fileManager.createFile(new File(fileCreateDirectory, this.recordFileName));
        this.recordFile = fileCreateFile;
        return fileCreateFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File deleteReadRecords(int i2) throws Throwable {
        BufferedReader bufferedReader;
        File file = new File(this.fileManager.createDirectory(Constants.RECORDS_DIRECTORY), G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.recordFileName, DefaultDiskStorage.FileType.TEMP));
        if (file.exists() && !file.delete()) {
            throw new IOException("Failed to delete previous temp file");
        }
        File fileCreateFile = this.fileManager.createFile(file);
        if (fileCreateFile != null && this.recordFile.exists() && fileCreateFile.exists()) {
            PrintWriter printWriter = null;
            try {
                FileInputStream fileInputStream = new FileInputStream(this.recordFile);
                Charset charset = StringUtils.UTF8;
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, charset));
                try {
                    PrintWriter printWriter2 = new PrintWriter(new OutputStreamWriter(new FileOutputStream(fileCreateFile, true), charset));
                    int i3 = 0;
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            i3++;
                            if (i3 > i2) {
                                printWriter2.println(line);
                                printWriter2.flush();
                            }
                        } catch (Throwable th) {
                            th = th;
                            printWriter = printWriter2;
                            if (printWriter != null) {
                                printWriter.close();
                            }
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e2) {
                                    LOGGER.error("failed to close reader", e2);
                                }
                            }
                            if (this.recordFile.delete() && fileCreateFile.renameTo(this.recordFile)) {
                                throw th;
                            }
                            throw new IOException("Failed to delete read records and persist unread records");
                        }
                    }
                    printWriter2.close();
                    try {
                        bufferedReader.close();
                    } catch (IOException e3) {
                        LOGGER.error("failed to close reader", e3);
                    }
                    if (!this.recordFile.delete() || !fileCreateFile.renameTo(this.recordFile)) {
                        throw new IOException("Failed to delete read records and persist unread records");
                    }
                    if (file.exists() && !file.delete()) {
                        LOGGER.error("Failed to delete temp file");
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        }
        return this.recordFile;
    }

    private void tryCreateRecordsFile() throws IOException {
        File file = this.recordFile;
        if (file == null || !file.exists()) {
            synchronized (this) {
                try {
                    File file2 = this.recordFile;
                    if (file2 == null || !file2.exists()) {
                        this.recordFile = this.fileManager.createFile(new File(this.fileManager.createDirectory(Constants.RECORDS_DIRECTORY), this.recordFileName));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private BufferedWriter tryInitializeWriter() throws IOException {
        tryCreateRecordsFile();
        return new BufferedWriter(new OutputStreamWriter(this.fileManager.newOutputStream(this.recordFile, true), StringUtils.UTF8));
    }

    public long getFileSize() {
        File file = this.recordFile;
        if (file == null) {
            return 0L;
        }
        return file.length();
    }

    public RecordIterator iterator() {
        return new RecordIterator();
    }

    public boolean put(String str) throws Throwable {
        BufferedWriter bufferedWriterTryInitializeWriter;
        boolean z2;
        this.accessLock.lock();
        try {
            bufferedWriterTryInitializeWriter = tryInitializeWriter();
            try {
                if (this.recordFile.length() + ((long) str.getBytes(StringUtils.UTF8).length) <= this.maxStorageSize) {
                    bufferedWriterTryInitializeWriter.write(str);
                    bufferedWriterTryInitializeWriter.newLine();
                    bufferedWriterTryInitializeWriter.flush();
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (bufferedWriterTryInitializeWriter != null) {
                    bufferedWriterTryInitializeWriter.close();
                }
                this.accessLock.unlock();
                return z2;
            } catch (Throwable th) {
                th = th;
                if (bufferedWriterTryInitializeWriter != null) {
                    bufferedWriterTryInitializeWriter.close();
                }
                this.accessLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedWriterTryInitializeWriter = null;
        }
    }
}
