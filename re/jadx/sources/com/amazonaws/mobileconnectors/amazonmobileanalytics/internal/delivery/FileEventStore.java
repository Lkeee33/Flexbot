package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery;

import android.util.Log;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.AnalyticsContext;
import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.system.FileManager;
import com.amazonaws.util.StringUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class FileEventStore implements EventStore {
    static final double ERROR_LENGTH_THRESHOLD_PERCENTAGE = 1.1d;
    static final String EVENTS_DIRECTORY = "events";
    static final String EVENT_FILE_NAME = "eventsFile";
    static final String KEY_MAX_STORAGE_SIZE = "maxStorageSize";
    static long MAX_STORAGE_SIZE = 5242880;
    private static final String TAG = "FileEventStore";
    private final ReentrantLock accessLock = new ReentrantLock(true);
    private final AnalyticsContext context;
    private File eventsFile;

    public FileEventStore(AnalyticsContext analyticsContext) {
        this.context = analyticsContext;
        tryCreateEventsFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00ce A[EXC_TOP_SPLITTER, PHI: r11 r14
      0x00ce: PHI (r11v5 ??) = (r11v3 ??), (r11v6 ??) binds: [B:60:0x00cc, B:66:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r14v7 java.io.BufferedReader) = (r14v5 java.io.BufferedReader), (r14v8 java.io.BufferedReader) binds: [B:60:0x00cc, B:66:0x00dc] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x010d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0115  */
    /* JADX WARN: Code duplicated, block: B:89:0x0129  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.PrintWriter] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.io.PrintWriter] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.io.PrintWriter] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.io.PrintWriter] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public File deleteReadEvents(int i2) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        ?? r2;
        boolean z2;
        ?? r11;
        ?? r3;
        ?? Exists = "Failed to delete previous events file";
        FileManager fileManager = this.context.getSystem().getFileManager();
        File fileCreateDirectory = fileManager.createDirectory("events");
        try {
            File file = new File(fileCreateDirectory, "eventsFile.tmp");
            if (file.exists() && !file.delete()) {
                Log.e(TAG, "Failed to delete previous temp file");
            }
            File fileCreateFile = fileManager.createFile(file);
            if (fileCreateFile != null && this.eventsFile.exists() && fileCreateFile.exists()) {
                ?? line = 0;
                line = 0;
                line = 0;
                line = 0;
                line = 0;
                ?? r12 = 0;
                try {
                    try {
                        bufferedReader = new BufferedReader(new FileReader(this.eventsFile));
                        try {
                            ?? printWriter = new PrintWriter(new FileWriter(fileCreateFile, true));
                            int i3 = 0;
                            while (true) {
                                try {
                                    line = bufferedReader.readLine();
                                    if (line == 0) {
                                        break;
                                    }
                                    i3++;
                                    if (i3 > i2) {
                                        printWriter.println(line);
                                        printWriter.flush();
                                    }
                                } catch (FileNotFoundException e2) {
                                    e = e2;
                                    line = printWriter;
                                    try {
                                        Log.e(TAG, "The events file count not be found", e);
                                        if (line != 0) {
                                            line.close();
                                        }
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException unused) {
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z2 = true;
                                        r3 = Exists;
                                        r11 = line;
                                        if (r11 != 0) {
                                            r11.close();
                                        }
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                        if (!z2) {
                                            throw th;
                                        }
                                        if (this.eventsFile.delete()) {
                                            Log.e(TAG, r3);
                                            throw th;
                                        }
                                        if (!fileCreateFile.renameTo(this.eventsFile)) {
                                            Log.e(TAG, "Failed to rename temp file to events file");
                                        }
                                        try {
                                            this.eventsFile = fileManager.createFile(new File(fileCreateDirectory, EVENT_FILE_NAME));
                                            throw th;
                                        } catch (IOException e3) {
                                            Log.e(TAG, "An error occurred while attempting to create the eventsFile", e3);
                                            throw th;
                                        }
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    line = printWriter;
                                    Log.e(TAG, "An error occurred while attempting to delete the read events", e);
                                    if (line != 0) {
                                        line.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r12 = printWriter;
                                    r2 = Exists;
                                    z2 = false;
                                    r3 = r2;
                                    r11 = r12;
                                    if (r11 != 0) {
                                        r11.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (!z2) {
                                        throw th;
                                    }
                                    if (this.eventsFile.delete()) {
                                        Log.e(TAG, r3);
                                        throw th;
                                    }
                                    if (!fileCreateFile.renameTo(this.eventsFile)) {
                                        Log.e(TAG, "Failed to rename temp file to events file");
                                    }
                                    this.eventsFile = fileManager.createFile(new File(fileCreateDirectory, EVENT_FILE_NAME));
                                    throw th;
                                }
                            }
                            printWriter.close();
                            try {
                                bufferedReader.close();
                            } catch (IOException unused3) {
                            }
                            if (this.eventsFile.delete()) {
                                if (!fileCreateFile.renameTo(this.eventsFile)) {
                                    Log.e(TAG, "Failed to rename temp file to events file");
                                }
                                try {
                                    this.eventsFile = fileManager.createFile(new File(fileCreateDirectory, EVENT_FILE_NAME));
                                } catch (IOException e5) {
                                    Log.e(TAG, "An error occurred while attempting to create the eventsFile", e5);
                                }
                            } else {
                                Log.e(TAG, "Failed to delete previous events file");
                            }
                        } catch (FileNotFoundException e6) {
                            e = e6;
                        } catch (IOException e7) {
                            e = e7;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r2 = Exists;
                        r12 = line;
                    }
                } catch (FileNotFoundException e8) {
                    e = e8;
                    bufferedReader = null;
                } catch (IOException e9) {
                    e = e9;
                    bufferedReader = null;
                } catch (Throwable th5) {
                    th = th5;
                    bufferedReader = null;
                    r2 = Exists;
                }
                File file2 = new File(fileCreateDirectory, "eventsFile.tmp");
                Exists = file2.exists();
                if (Exists != 0 && !file2.delete()) {
                    Log.e(TAG, "Failed to delete temp file");
                }
            }
            return this.eventsFile;
        } catch (IOException e10) {
            Log.e(TAG, "An error occurred while attempting to create/open the temporary events file", e10);
            return this.eventsFile;
        }
    }

    public static FileEventStore newInstance(AnalyticsContext analyticsContext) {
        return new FileEventStore(analyticsContext);
    }

    private void tryCloseWriter(Writer writer) throws EventStoreException {
        if (writer != null) {
            try {
                writer.close();
            } catch (IOException e2) {
                Log.e(TAG, "Unable to close writer for events file", e2);
            }
        }
    }

    private boolean tryCreateEventsFile() {
        File file = this.eventsFile;
        if (file != null && file.exists()) {
            return true;
        }
        synchronized (this) {
            File file2 = this.eventsFile;
            if (file2 != null && file2.exists()) {
                return true;
            }
            try {
                FileManager fileManager = this.context.getSystem().getFileManager();
                this.eventsFile = fileManager.createFile(new File(fileManager.createDirectory("events"), EVENT_FILE_NAME));
                return true;
            } catch (IOException e2) {
                Log.e(TAG, "Unable to open events file");
                Log.e(TAG, "An error occurred while attempting to create/open the events file", e2);
                return false;
            }
        }
    }

    private BufferedWriter tryInitializeWriter() throws EventStoreException {
        try {
            if (tryCreateEventsFile()) {
                return new BufferedWriter(new OutputStreamWriter(this.context.getSystem().getFileManager().newOutputStream(this.eventsFile, true), StringUtils.UTF8));
            }
            throw new EventStoreException("Unable to create eventsFile");
        } catch (EventStoreException e2) {
            throw e2;
        } catch (FileNotFoundException e3) {
            Log.e(TAG, "Events file not found to persist event to", e3);
            throw new EventStoreException("Unable to open events file writer", e3);
        } catch (Exception e4) {
            Log.e(TAG, "Unexpected exception", e4);
            throw new EventStoreException("Unexpected error while creating eventsFile writer", e4);
        }
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.EventStore
    public EventStore.EventIterator iterator() {
        return new EventStore.EventIterator() { // from class: com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.FileEventStore.1
            int linesRead = 0;
            String nextBuffer = null;
            BufferedReader reader = null;
            boolean isEndOfFile = false;

            private void resetReader() {
                tryCloseReader();
                this.linesRead = 0;
                this.nextBuffer = null;
            }

            private void tryCloseReader() {
                BufferedReader bufferedReader = this.reader;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        Log.e(FileEventStore.TAG, "Unable to close reader for events file", e2);
                    } finally {
                        this.reader = null;
                    }
                }
            }

            private boolean tryOpenReader() {
                InputStreamReader inputStreamReader;
                if (this.reader != null) {
                    return true;
                }
                if (this.isEndOfFile) {
                    return false;
                }
                try {
                    inputStreamReader = new InputStreamReader(FileEventStore.this.context.getSystem().getFileManager().newInputStream(FileEventStore.this.eventsFile), StringUtils.UTF8);
                } catch (FileNotFoundException e2) {
                    Log.e(FileEventStore.TAG, "Could not open the events file", e2);
                    inputStreamReader = null;
                }
                if (inputStreamReader == null) {
                    return false;
                }
                this.reader = new BufferedReader(inputStreamReader);
                return true;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                FileEventStore.this.accessLock.lock();
                try {
                    boolean z2 = true;
                    if (this.nextBuffer == null) {
                        if (!tryOpenReader()) {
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
                    return z2;
                } finally {
                    FileEventStore.this.accessLock.unlock();
                }
            }

            @Override // java.util.Iterator
            public String next() {
                String line;
                FileEventStore.this.accessLock.lock();
                try {
                    String str = this.nextBuffer;
                    if (str != null) {
                        this.linesRead++;
                        this.nextBuffer = null;
                    } else {
                        if (!tryOpenReader()) {
                            FileEventStore.this.accessLock.unlock();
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
                    FileEventStore.this.accessLock.unlock();
                    return str;
                } catch (Throwable th) {
                    FileEventStore.this.accessLock.unlock();
                    throw th;
                }
            }

            @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.EventStore.EventIterator
            public String peek() {
                FileEventStore.this.accessLock.lock();
                try {
                    hasNext();
                    return this.nextBuffer;
                } finally {
                    FileEventStore.this.accessLock.unlock();
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("The remove() operation is not supported for this iterator");
            }

            @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.EventStore.EventIterator
            public void removeReadEvents() {
                FileEventStore.this.accessLock.lock();
                try {
                    FileEventStore.this.deleteReadEvents(this.linesRead);
                    resetReader();
                } finally {
                    FileEventStore.this.accessLock.unlock();
                }
            }
        };
    }

    @Override // com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.delivery.EventStore
    public boolean put(String str) throws EventStoreException {
        this.accessLock.lock();
        boolean z2 = false;
        BufferedWriter bufferedWriterTryInitializeWriter = null;
        try {
            try {
                bufferedWriterTryInitializeWriter = tryInitializeWriter();
                if (bufferedWriterTryInitializeWriter != null) {
                    if (this.eventsFile.length() + ((long) str.length()) <= this.context.getConfiguration().optLong(KEY_MAX_STORAGE_SIZE, Long.valueOf(MAX_STORAGE_SIZE)).longValue()) {
                        bufferedWriterTryInitializeWriter.write(str);
                        bufferedWriterTryInitializeWriter.newLine();
                        bufferedWriterTryInitializeWriter.flush();
                        z2 = true;
                    }
                }
            } catch (IOException e2) {
                Log.e(TAG, "Failed to persist the event", e2);
            }
            return z2;
        } finally {
            tryCloseWriter(bufferedWriterTryInitializeWriter);
            this.accessLock.unlock();
        }
    }
}
