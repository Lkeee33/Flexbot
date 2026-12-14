package com.amazon.driversafety.rabbit.enforcement.sensordatastorage;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.BufferedWriter;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/sensordatastorage/SensorDataContext;", "", "file", "Ljava/io/File;", "fileWriter", "Ljava/io/BufferedWriter;", "<init>", "(Ljava/io/File;Ljava/io/BufferedWriter;)V", "getFile", "()Ljava/io/File;", "setFile", "(Ljava/io/File;)V", "getFileWriter", "()Ljava/io/BufferedWriter;", "setFileWriter", "(Ljava/io/BufferedWriter;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SensorDataContext {
    private File file;
    private BufferedWriter fileWriter;

    public SensorDataContext(File file, BufferedWriter fileWriter) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(fileWriter, "fileWriter");
        this.file = file;
        this.fileWriter = fileWriter;
    }

    public static /* synthetic */ SensorDataContext copy$default(SensorDataContext sensorDataContext, File file, BufferedWriter bufferedWriter, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            file = sensorDataContext.file;
        }
        if ((i2 & 2) != 0) {
            bufferedWriter = sensorDataContext.fileWriter;
        }
        return sensorDataContext.copy(file, bufferedWriter);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BufferedWriter getFileWriter() {
        return this.fileWriter;
    }

    public final SensorDataContext copy(File file, BufferedWriter fileWriter) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(fileWriter, "fileWriter");
        return new SensorDataContext(file, fileWriter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SensorDataContext)) {
            return false;
        }
        SensorDataContext sensorDataContext = (SensorDataContext) other;
        return Intrinsics.areEqual(this.file, sensorDataContext.file) && Intrinsics.areEqual(this.fileWriter, sensorDataContext.fileWriter);
    }

    public final File getFile() {
        return this.file;
    }

    public final BufferedWriter getFileWriter() {
        return this.fileWriter;
    }

    public int hashCode() {
        return this.fileWriter.hashCode() + (this.file.hashCode() * 31);
    }

    public final void setFile(File file) {
        Intrinsics.checkNotNullParameter(file, "<set-?>");
        this.file = file;
    }

    public final void setFileWriter(BufferedWriter bufferedWriter) {
        Intrinsics.checkNotNullParameter(bufferedWriter, "<set-?>");
        this.fileWriter = bufferedWriter;
    }

    public String toString() {
        return "SensorDataContext(file=" + this.file + ", fileWriter=" + this.fileWriter + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
