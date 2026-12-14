package com.withpersona.sdk2.inquiry.error_reporting;

import android.content.Context;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import com.withpersona.sdk2.inquiry.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: ExceptionLogger.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ExceptionLogger {
    private static final String CRASH_LOG_FOLDER_NAME = "errors";
    public static final Companion Companion = new Companion(0);
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    public final File errDir;

    /* JADX INFO: compiled from: ExceptionLogger.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/withpersona/sdk2/inquiry/error_reporting/ExceptionLogger$Companion;", "", "<init>", "()V", "CRASH_LOG_FOLDER_NAME", "", "UTF_8", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ExceptionLogger(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.errDir = new File(new File(context.getFilesDir(), ".com.withpersona.sdk2.inquiry"), "errors");
    }

    public final String getLastErrorMessage() {
        File file = new File(this.errDir, "last_error.txt");
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    Charset UTF_9 = UTF_8;
                    Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
                    String str = new String(byteArray, UTF_9);
                    CloseableKt.closeFinally(fileInputStream, null);
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        }
    }

    public final void logException(Throwable error) {
        String str;
        Intrinsics.checkNotNullParameter(error, "error");
        File file = this.errDir;
        if (!file.exists()) {
            file.mkdirs();
        } else if (!file.isDirectory()) {
            file.delete();
            file.mkdirs();
        }
        File file2 = new File(file, "last_error.txt");
        if (file2.isDirectory()) {
            file2.delete();
        }
        String canonicalName = error.getClass().getCanonicalName();
        Throwable cause = error;
        loop0: while (true) {
            if (cause == null) {
                str = null;
                break;
            }
            StackTraceElement[] stackTrace = cause.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                if (StringsKt__StringsJVMKt.startsWith$default(className, BuildConfig.LIBRARY_PACKAGE_NAME, false, 2, null)) {
                    str = stackTraceElement.getClassName() + " in " + stackTraceElement.getMethodName() + " at line " + stackTraceElement.getLineNumber();
                    break loop0;
                }
            }
            cause = cause.getCause();
        }
        if (str == null) {
            StackTraceElement[] stackTrace2 = error.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace2, "getStackTrace(...)");
            StackTraceElement stackTraceElement2 = (StackTraceElement) ArraysKt___ArraysKt.firstOrNull(stackTrace2);
            str = stackTraceElement2 != null ? stackTraceElement2.getClassName() + " in " + stackTraceElement2.getMethodName() + " at line " + stackTraceElement2.getLineNumber() : null;
        }
        String strM = Exif$$ExternalSyntheticOutline0.m(canonicalName, " in ", str);
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file2), UTF_8);
        try {
            outputStreamWriter.write(strM);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStreamWriter, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(outputStreamWriter, th);
                throw th2;
            }
        }
    }
}
