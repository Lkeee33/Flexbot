package com.amazon.switchyard.logging;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.switchyard.logging.util.LogConstants;
import com.google.common.base.Charsets;
import com.google.common.base.Utf8;
import com.google.common.io.Closer;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes18.dex */
@Singleton
class LogcatCollector {
    private static final String TAG = "com.amazon.switchyard.logging.LogcatCollector";
    private File currentLogFile;
    private final LogConfig logConfig;
    private final LogFileManager logFileManager;
    private Process logcatProcess;
    private BufferedWriter writer;
    private final Object logOutputLock = new Object();
    private final Object logCollectionLock = new Object();
    private final Object logcatStartStopLock = new Object();
    private long currentLogFileLength = 0;

    @Inject
    public LogcatCollector(LogConfig logConfig, LogFileManager logFileManager) {
        this.logConfig = logConfig;
        this.logFileManager = logFileManager;
    }

    private int calculateStringLength(String str) {
        return (this.logConfig.getStringBytesLengthEnabled() ? Utf8.encodedLength(str) : str.length()) + 1;
    }

    private String[] getAdbRules() {
        String logExclusionRule = this.logConfig.getLogExclusionRule();
        if (TextUtils.isEmpty(logExclusionRule)) {
            return null;
        }
        return logExclusionRule.split(" ");
    }

    public void collectLogs(CountDownLatch countDownLatch) {
        synchronized (this.logCollectionLock) {
            try {
                Closer closerCreate = Closer.create();
                try {
                    try {
                        try {
                            BufferedReader logcatReader = getLogcatReader();
                            closerCreate.register(logcatReader);
                            countDownLatch.countDown();
                            while (true) {
                                String line = logcatReader.readLine();
                                if (line == null) {
                                    try {
                                        break;
                                    } catch (IOException unused) {
                                    }
                                } else if (!line.contains("isSBSettingEnabled") && !line.contains("System.out") && !line.contains("ViewRootImpl")) {
                                    writeLogLine(line);
                                }
                                throw th;
                            }
                            closerCreate.close();
                            synchronized (this.logOutputLock) {
                                BufferedWriter bufferedWriter = this.writer;
                                if (bufferedWriter != null) {
                                    try {
                                        bufferedWriter.flush();
                                        this.writer.close();
                                    } catch (IOException e2) {
                                        Log.e("TAG", "IOException closing log file", e2);
                                    }
                                }
                                this.writer = null;
                                this.currentLogFile = null;
                                try {
                                    this.logcatProcess.destroy();
                                    this.logcatProcess.waitFor();
                                } catch (Exception unused2) {
                                }
                                this.logcatProcess = null;
                            }
                        } catch (Exception e3) {
                            Log.w(TAG, "Catastrophic error in logging framework.", e3);
                            try {
                                closerCreate.close();
                            } catch (IOException unused3) {
                            }
                            synchronized (this.logOutputLock) {
                                BufferedWriter bufferedWriter2 = this.writer;
                                if (bufferedWriter2 != null) {
                                    try {
                                        bufferedWriter2.flush();
                                        this.writer.close();
                                    } catch (IOException e4) {
                                        Log.e("TAG", "IOException closing log file", e4);
                                    }
                                }
                                this.writer = null;
                                this.currentLogFile = null;
                                try {
                                    this.logcatProcess.destroy();
                                    this.logcatProcess.waitFor();
                                } catch (Exception unused4) {
                                }
                                this.logcatProcess = null;
                            }
                        }
                    } catch (IOException e5) {
                        Log.w(TAG, "Could not read log input stream", e5);
                        try {
                            closerCreate.close();
                        } catch (IOException unused5) {
                        }
                        synchronized (this.logOutputLock) {
                            BufferedWriter bufferedWriter3 = this.writer;
                            if (bufferedWriter3 != null) {
                                try {
                                    bufferedWriter3.flush();
                                    this.writer.close();
                                } catch (IOException e6) {
                                    Log.e("TAG", "IOException closing log file", e6);
                                }
                            }
                            this.writer = null;
                            this.currentLogFile = null;
                            try {
                                this.logcatProcess.destroy();
                                this.logcatProcess.waitFor();
                            } catch (Exception unused6) {
                            }
                            this.logcatProcess = null;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        closerCreate.close();
                    } catch (IOException unused7) {
                    }
                    synchronized (this.logOutputLock) {
                        BufferedWriter bufferedWriter4 = this.writer;
                        if (bufferedWriter4 == null) {
                            this.writer = null;
                            this.currentLogFile = null;
                            this.logcatProcess.destroy();
                            this.logcatProcess.waitFor();
                            this.logcatProcess = null;
                            throw th;
                        }
                        try {
                            bufferedWriter4.flush();
                            this.writer.close();
                        } catch (IOException e7) {
                            Log.e("TAG", "IOException closing log file", e7);
                        }
                        this.writer = null;
                        this.currentLogFile = null;
                        try {
                            this.logcatProcess.destroy();
                            this.logcatProcess.waitFor();
                        } catch (Exception unused8) {
                        }
                        this.logcatProcess = null;
                        throw th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public List<String> configureLogCatCommand() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("logcat");
        if (this.logConfig.getCaptureCurrentProcess()) {
            arrayList.add("--pid");
            arrayList.add(String.valueOf(Process.myPid()));
        }
        String[] adbRules = getAdbRules();
        if (adbRules != null && adbRules.length > 0) {
            Collections.addAll(arrayList, adbRules);
        }
        arrayList.add("-v");
        arrayList.add("threadtime");
        return arrayList;
    }

    public BufferedReader getLogcatReader() throws IOException {
        BufferedReader bufferedReader;
        synchronized (this.logcatStartStopLock) {
            Process processRunLogcatCommand = runLogcatCommand(configureLogCatCommand());
            this.logcatProcess = processRunLogcatCommand;
            bufferedReader = new BufferedReader(new InputStreamReader(processRunLogcatCommand.getInputStream(), Charsets.UTF_8));
        }
        return bufferedReader;
    }

    public void rollFile() throws IOException {
        synchronized (this.logOutputLock) {
            try {
                BufferedWriter bufferedWriter = this.writer;
                if (bufferedWriter != null) {
                    bufferedWriter.flush();
                    this.writer.close();
                }
                File file = this.currentLogFile;
                if (file != null) {
                    this.logFileManager.onLogFileReadyForArchive(file);
                }
                File activeLogFile = this.logFileManager.getActiveLogFile();
                this.currentLogFile = activeLogFile;
                this.currentLogFileLength = activeLogFile.length();
                this.writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.currentLogFile, true), LogConstants.CHARSET_UTF8));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void rollFileIfCollecting() {
        synchronized (this.logOutputLock) {
            if (this.currentLogFile != null) {
                try {
                    rollFile();
                } catch (IOException unused) {
                }
            }
        }
    }

    public Process runLogcatCommand(List<String> list) throws IOException {
        Process processStart;
        synchronized (this.logcatStartStopLock) {
            processStart = new ProcessBuilder(new String[0]).command(list).redirectErrorStream(true).start();
        }
        return processStart;
    }

    public void stopCollectingLogs() {
        synchronized (this.logcatStartStopLock) {
            try {
                this.logcatProcess.destroy();
            } catch (Exception unused) {
            }
        }
    }

    public void writeLogLine(String str) throws IOException {
        if (str.length() > this.logConfig.getRotatedLogFileSize()) {
            Locale locale = Locale.US;
            Log.w(TAG, Transition$$ExternalSyntheticLambda2.m(str.length(), "Dropped log line because it's length:", " bytes was too big to fit in a file."));
            return;
        }
        synchronized (this.logOutputLock) {
            try {
                int iCalculateStringLength = calculateStringLength(str);
                if (this.writer == null || this.currentLogFile == null || this.currentLogFileLength + ((long) iCalculateStringLength) > this.logConfig.getRotatedLogFileSize()) {
                    rollFile();
                }
                this.writer.write(str);
                this.writer.newLine();
                this.currentLogFileLength += (long) iCalculateStringLength;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
