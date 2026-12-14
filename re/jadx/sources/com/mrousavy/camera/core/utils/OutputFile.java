package com.mrousavy.camera.core.utils;

import a.G$$ExternalSyntheticOutline0;
import android.content.Context;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: OutputFile.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class OutputFile {
    public final Context context;
    public final File directory;
    public final String extension;
    public final File file;

    public OutputFile(Context context, String extension, File directory) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(extension, "extension");
        this.context = context;
        this.directory = directory;
        this.extension = extension;
        File fileCreateTempFile = File.createTempFile("mrousavy", extension, directory);
        this.file = fileCreateTempFile;
        String absolutePath = directory.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String absolutePath2 = context.getCacheDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) absolutePath, (CharSequence) absolutePath2, false, 2, (Object) null)) {
            fileCreateTempFile.deleteOnExit();
        }
    }

    public static OutputFile copy$default(OutputFile outputFile, Context context, File directory, String extension, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            context = outputFile.context;
        }
        if ((i2 & 2) != 0) {
            directory = outputFile.directory;
        }
        if ((i2 & 4) != 0) {
            extension = outputFile.extension;
        }
        outputFile.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(extension, "extension");
        return new OutputFile(context, extension, directory);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OutputFile)) {
            return false;
        }
        OutputFile outputFile = (OutputFile) obj;
        return Intrinsics.areEqual(this.context, outputFile.context) && Intrinsics.areEqual(this.directory, outputFile.directory) && Intrinsics.areEqual(this.extension, outputFile.extension);
    }

    public final int hashCode() {
        return this.extension.hashCode() + ((this.directory.hashCode() + (this.context.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputFile(context=");
        sb.append(this.context);
        sb.append(", directory=");
        sb.append(this.directory);
        sb.append(", extension=");
        return G$$ExternalSyntheticOutline0.m(sb, this.extension, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
