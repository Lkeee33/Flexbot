package com.amazon.majixplatform.log;

import a.F$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.MarqueeAnimationMode$$ExternalSyntheticOutline0;
import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.util.MajixPlatformModule;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.common.callercontext.ContextChain;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: MLog.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\"\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ.\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ.\u0010\u0015\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ.\u0010\u0016\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ.\u0010\u0017\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\"\u0010\u001c\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\"\u0010\u001d\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\"\u0010\u001e\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J,\u0010\u001f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002J\u001c\u0010!\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002J\u0014\u0010\"\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002J\u0006\u0010#\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006%"}, d2 = {"Lcom/amazon/majixplatform/log/MLog;", "", "<init>", "()V", "MAX_LOG_LENGTH", "", "MAX_THREAD_NAME", "logStats", "Lcom/amazon/majixplatform/log/MLog$LogStats;", "configuredLoggingLevel", "getConfiguredLoggingLevel", "()I", "v", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "threadName", "d", ContextChain.TAG_INFRA, "tr", "", "w", "e", "wtf", "recordVerboseLog", "", "recordDebugLog", "recordInfoLog", "recordWarningLog", "recordErrorLog", "recordWtfLog", "logWithoutTruncating", "logLevel", "applyPrefix", "getMessagePrefix", "makeThreadName", "LogStats", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MLog {
    private static final int MAX_LOG_LENGTH = 3990;
    private static final int MAX_THREAD_NAME = 10;
    public static final MLog INSTANCE = new MLog();
    private static final LogStats logStats = new LogStats();

    /* JADX INFO: compiled from: MLog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nB\t\b\u0016¢\u0006\u0004\b\t\u0010\u000bJ\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001fJ\u000e\u0010 \u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b#J\u000e\u0010$\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b%JE\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000f¨\u0006-"}, d2 = {"Lcom/amazon/majixplatform/log/MLog$LogStats;", "", "verbose", "", "debug", "info", "warning", "error", "wtf", "<init>", "(IIIIII)V", "()V", "getVerbose$MajixAndroidPlatform_ProdRelease", "()I", "setVerbose$MajixAndroidPlatform_ProdRelease", "(I)V", "getDebug$MajixAndroidPlatform_ProdRelease", "setDebug$MajixAndroidPlatform_ProdRelease", "getInfo$MajixAndroidPlatform_ProdRelease", "setInfo$MajixAndroidPlatform_ProdRelease", "getWarning$MajixAndroidPlatform_ProdRelease", "setWarning$MajixAndroidPlatform_ProdRelease", "getError$MajixAndroidPlatform_ProdRelease", "setError$MajixAndroidPlatform_ProdRelease", "getWtf$MajixAndroidPlatform_ProdRelease", "setWtf$MajixAndroidPlatform_ProdRelease", "component1", "component1$MajixAndroidPlatform_ProdRelease", "component2", "component2$MajixAndroidPlatform_ProdRelease", "component3", "component3$MajixAndroidPlatform_ProdRelease", "component4", "component4$MajixAndroidPlatform_ProdRelease", "component5", "component5$MajixAndroidPlatform_ProdRelease", "component6", "component6$MajixAndroidPlatform_ProdRelease", "copy", "equals", "", "other", "hashCode", "toString", "", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LogStats {
        private int debug;
        private int error;
        private int info;
        private int verbose;
        private int warning;
        private int wtf;

        public LogStats() {
            this(0, 0, 0, 0, 0, 0);
        }

        public LogStats(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.verbose = i2;
            this.debug = i3;
            this.info = i4;
            this.warning = i5;
            this.error = i6;
            this.wtf = i7;
        }

        public static /* synthetic */ LogStats copy$default(LogStats logStats, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                i2 = logStats.verbose;
            }
            if ((i8 & 2) != 0) {
                i3 = logStats.debug;
            }
            if ((i8 & 4) != 0) {
                i4 = logStats.info;
            }
            if ((i8 & 8) != 0) {
                i5 = logStats.warning;
            }
            if ((i8 & 16) != 0) {
                i6 = logStats.error;
            }
            if ((i8 & 32) != 0) {
                i7 = logStats.wtf;
            }
            int i9 = i6;
            int i10 = i7;
            return logStats.copy(i2, i3, i4, i5, i9, i10);
        }

        /* JADX INFO: renamed from: component1$MajixAndroidPlatform_ProdRelease, reason: from getter */
        public final int getVerbose() {
            return this.verbose;
        }

        /* JADX INFO: renamed from: component2$MajixAndroidPlatform_ProdRelease, reason: from getter */
        public final int getDebug() {
            return this.debug;
        }

        /* JADX INFO: renamed from: component3$MajixAndroidPlatform_ProdRelease, reason: from getter */
        public final int getInfo() {
            return this.info;
        }

        /* JADX INFO: renamed from: component4$MajixAndroidPlatform_ProdRelease, reason: from getter */
        public final int getWarning() {
            return this.warning;
        }

        /* JADX INFO: renamed from: component5$MajixAndroidPlatform_ProdRelease, reason: from getter */
        public final int getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component6$MajixAndroidPlatform_ProdRelease, reason: from getter */
        public final int getWtf() {
            return this.wtf;
        }

        public final LogStats copy(int verbose, int debug, int info, int warning, int error, int wtf) {
            return new LogStats(verbose, debug, info, warning, error, wtf);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogStats)) {
                return false;
            }
            LogStats logStats = (LogStats) other;
            return this.verbose == logStats.verbose && this.debug == logStats.debug && this.info == logStats.info && this.warning == logStats.warning && this.error == logStats.error && this.wtf == logStats.wtf;
        }

        public final int getDebug$MajixAndroidPlatform_ProdRelease() {
            return this.debug;
        }

        public final int getError$MajixAndroidPlatform_ProdRelease() {
            return this.error;
        }

        public final int getInfo$MajixAndroidPlatform_ProdRelease() {
            return this.info;
        }

        public final int getVerbose$MajixAndroidPlatform_ProdRelease() {
            return this.verbose;
        }

        public final int getWarning$MajixAndroidPlatform_ProdRelease() {
            return this.warning;
        }

        public final int getWtf$MajixAndroidPlatform_ProdRelease() {
            return this.wtf;
        }

        public int hashCode() {
            return Integer.hashCode(this.wtf) + F$$ExternalSyntheticOutline0.m(this.error, F$$ExternalSyntheticOutline0.m(this.warning, F$$ExternalSyntheticOutline0.m(this.info, F$$ExternalSyntheticOutline0.m(this.debug, Integer.hashCode(this.verbose) * 31, 31), 31), 31), 31);
        }

        public final void setDebug$MajixAndroidPlatform_ProdRelease(int i2) {
            this.debug = i2;
        }

        public final void setError$MajixAndroidPlatform_ProdRelease(int i2) {
            this.error = i2;
        }

        public final void setInfo$MajixAndroidPlatform_ProdRelease(int i2) {
            this.info = i2;
        }

        public final void setVerbose$MajixAndroidPlatform_ProdRelease(int i2) {
            this.verbose = i2;
        }

        public final void setWarning$MajixAndroidPlatform_ProdRelease(int i2) {
            this.warning = i2;
        }

        public final void setWtf$MajixAndroidPlatform_ProdRelease(int i2) {
            this.wtf = i2;
        }

        public String toString() {
            int i2 = this.verbose;
            int i3 = this.debug;
            int i4 = this.info;
            int i5 = this.warning;
            int i6 = this.error;
            int i7 = this.wtf;
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("LogStats(verbose=", i2, ", debug=", i3, ", info=");
            MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", warning=", ", error=", sbM);
            return BackEventCompat$$ExternalSyntheticOutline3.m(i6, i7, ", wtf=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
        }
    }

    private MLog() {
    }

    private final String applyPrefix(String msg, String threadName) {
        return JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(getMessagePrefix(threadName), msg);
    }

    public static /* synthetic */ String applyPrefix$default(MLog mLog, String str, String str2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return mLog.applyPrefix(str, str2);
    }

    public static /* synthetic */ int d$default(MLog mLog, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        return mLog.d(str, str2, str3);
    }

    public static /* synthetic */ int e$default(MLog mLog, String str, String str2, Throwable th, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            th = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return mLog.e(str, str2, th, str3);
    }

    private final int getConfiguredLoggingLevel() {
        return MajixPlatformModule.INSTANCE.getConfiguredLoggingVerbosityLevel$MajixAndroidPlatform_ProdRelease().getLevel();
    }

    private final String getMessagePrefix(String threadName) {
        if (threadName == null) {
            threadName = makeThreadName();
        }
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Mjx:[", threadName, "] ");
    }

    public static /* synthetic */ String getMessagePrefix$default(MLog mLog, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        return mLog.getMessagePrefix(str);
    }

    public static /* synthetic */ int i$default(MLog mLog, String str, String str2, Throwable th, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            th = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return mLog.i(str, str2, th, str3);
    }

    private final int logWithoutTruncating(String tag, String msg, int logLevel, String threadName) {
        Collection collectionListOf;
        int length = 0;
        if (msg.length() > MAX_LOG_LENGTH) {
            List<String> listChunked = StringsKt___StringsKt.chunked(msg, MAX_LOG_LENGTH);
            collectionListOf = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
            int i2 = 0;
            for (Object obj : listChunked) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                collectionListOf.add(i2 > 0 ? i2 + ". ..." + str : JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str, "..."));
                i2 = i3;
            }
        } else {
            collectionListOf = CollectionsKt__CollectionsJVMKt.listOf(msg);
        }
        Collection<String> collection = collectionListOf;
        for (String str2 : collection) {
            if (logLevel == 2) {
                INSTANCE.applyPrefix(str2, threadName);
            } else if (logLevel != 3) {
                INSTANCE.applyPrefix(str2, threadName);
            } else {
                INSTANCE.applyPrefix(str2, threadName);
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            length += ((String) it.next()).length();
        }
        return length;
    }

    public static /* synthetic */ int logWithoutTruncating$default(MLog mLog, String str, String str2, int i2, String str3, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str3 = null;
        }
        return mLog.logWithoutTruncating(str, str2, i2, str3);
    }

    private final void recordDebugLog(String tag, String msg) {
        LogStats logStats2 = logStats;
        logStats2.setDebug$MajixAndroidPlatform_ProdRelease(logStats2.getDebug$MajixAndroidPlatform_ProdRelease() + 1);
    }

    private final void recordErrorLog(String tag, String msg, Throwable tr) {
        LogStats logStats2 = logStats;
        logStats2.setError$MajixAndroidPlatform_ProdRelease(logStats2.getError$MajixAndroidPlatform_ProdRelease() + 1);
    }

    private final void recordInfoLog(String tag, String msg) {
        LogStats logStats2 = logStats;
        logStats2.setInfo$MajixAndroidPlatform_ProdRelease(logStats2.getInfo$MajixAndroidPlatform_ProdRelease() + 1);
    }

    private final void recordVerboseLog(String tag, String msg) {
        LogStats logStats2 = logStats;
        logStats2.setVerbose$MajixAndroidPlatform_ProdRelease(logStats2.getVerbose$MajixAndroidPlatform_ProdRelease() + 1);
    }

    private final void recordWarningLog(String tag, String msg, Throwable tr) {
        LogStats logStats2 = logStats;
        logStats2.setWarning$MajixAndroidPlatform_ProdRelease(logStats2.getWarning$MajixAndroidPlatform_ProdRelease() + 1);
    }

    private final void recordWtfLog(String tag, String msg, Throwable tr) {
        LogStats logStats2 = logStats;
        logStats2.setWtf$MajixAndroidPlatform_ProdRelease(logStats2.getWtf$MajixAndroidPlatform_ProdRelease() + 1);
    }

    public static /* synthetic */ int v$default(MLog mLog, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        return mLog.v(str, str2, str3);
    }

    public static /* synthetic */ int w$default(MLog mLog, String str, String str2, Throwable th, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            th = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return mLog.w(str, str2, th, str3);
    }

    public static /* synthetic */ int wtf$default(MLog mLog, String str, String str2, Throwable th, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            th = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return mLog.wtf(str, str2, th, str3);
    }

    public final int d(String tag, String msg, String threadName) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getConfiguredLoggingLevel() > 3) {
            return 0;
        }
        recordDebugLog(tag, msg);
        return logWithoutTruncating(tag, msg, 3, threadName);
    }

    public final int e(String tag, String msg, Throwable tr, String threadName) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getConfiguredLoggingLevel() > 6) {
            return 0;
        }
        recordErrorLog(tag, msg, tr);
        return tr == null ? Log.e(tag, applyPrefix(msg, threadName)) : Log.e(tag, applyPrefix(msg, threadName), tr);
    }

    public final int i(String tag, String msg, Throwable tr, String threadName) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getConfiguredLoggingLevel() > 4) {
            return 0;
        }
        recordInfoLog(tag, msg);
        return tr == null ? Log.i(tag, applyPrefix(msg, threadName)) : Log.i(tag, applyPrefix(msg, threadName), tr);
    }

    public final String makeThreadName() {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        if (name.length() <= 10) {
            Intrinsics.checkNotNull(name);
            return name;
        }
        int iIdentityHashCode = System.identityHashCode(threadCurrentThread) & 255;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return DatePickerDefaults$$ExternalSyntheticOutline0.m("%s-%02x", "format(...)", 2, new Object[]{MarqueeAnimationMode$$ExternalSyntheticOutline0.m(0, 7, name, "substring(...)"), Integer.valueOf(iIdentityHashCode)});
    }

    public final int v(String tag, String msg, String threadName) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getConfiguredLoggingLevel() > 2) {
            return 0;
        }
        recordVerboseLog(tag, msg);
        return logWithoutTruncating(tag, msg, 2, threadName);
    }

    public final int w(String tag, String msg, Throwable tr, String threadName) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getConfiguredLoggingLevel() > 5) {
            return 0;
        }
        recordWarningLog(tag, msg, tr);
        return tr == null ? Log.w(tag, applyPrefix(msg, threadName)) : Log.w(tag, applyPrefix(msg, threadName), tr);
    }

    public final int wtf(String tag, String msg, Throwable tr, String threadName) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getConfiguredLoggingLevel() > 7) {
            return 0;
        }
        recordWtfLog(tag, msg, tr);
        return tr == null ? Log.wtf(tag, applyPrefix(msg, threadName)) : Log.wtf(tag, applyPrefix(msg, threadName), tr);
    }
}
