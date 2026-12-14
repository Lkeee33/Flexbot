package com.withpersona.sdk2.inquiry.logger;

import android.content.Context;
import com.amazonaws.services.s3.model.InstructionFileId;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/withpersona/sdk2/inquiry/logger/Logger;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Companion", "logger_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Logger {
    private static final String FILENAME_PREFIX = "persona_log_";
    private static final String FILENAME_SUFFIX = ".csv";
    public final CoroutineScope coroutineScope;
    public final SimpleDateFormat dateFormat;
    public final File errorLogsDir;
    public final CoroutineDispatcher loggerContext;

    @Inject
    public Logger(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)));
        this.loggerContext = CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), 1, null, 2, null);
        this.errorLogsDir = new File(context.getCacheDir(), "error_logs");
    }

    public static final Object access$_log(Logger logger, String str, LogLevel logLevel, String str2, String str3, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(logger.loggerContext, new Logger$_log$2(logger, str, logLevel, str2, str3, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static final File access$getLogFile(Logger logger, String str) {
        logger.getClass();
        String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(str, InstructionFileId.DOT, (String) null, 2, (Object) null);
        File file = logger.errorLogsDir;
        if (!file.exists()) {
            file.mkdirs();
        } else if (file.isFile()) {
            file.delete();
            file.mkdirs();
        }
        return new File(file, GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(FILENAME_PREFIX, strSubstringAfterLast$default, FILENAME_SUFFIX));
    }
}
