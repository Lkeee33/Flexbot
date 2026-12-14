package com.amazon.rabbit.android.performance;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.system.Os;
import android.system.OsConstants;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.encoder.EncoderImpl$$ExternalSyntheticLambda8;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.GravityCompat;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfiguration;
import com.amazon.rabbit.android.presentation.core.OptionsDialog$$ExternalSyntheticLambda2;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.citibox.devices.domain.models.BleState;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import qrcode.color.Colors;

/* JADX INFO: compiled from: PerformanceOverlay.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002OPB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010$\u001a\u0004\u0018\u00010 H\u0002J\b\u0010:\u001a\u00020*H\u0007J\u0010\u0010;\u001a\u0002062\u0006\u0010<\u001a\u00020'H\u0007J\b\u0010=\u001a\u000206H\u0007J4\u0010?\u001a\u0002062\u0006\u0010@\u001a\u00020A2\"\b\u0002\u0010B\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020105\u0012\u0004\u0012\u000206\u0018\u000104H\u0007J\b\u0010C\u001a\u000206H\u0002J\u0010\u0010D\u001a\u0002062\u0006\u0010<\u001a\u00020'H\u0002J\u0010\u0010E\u001a\u0002062\u0006\u0010<\u001a\u00020'H\u0002J \u0010H\u001a\u0002062\u0006\u0010I\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u0007H\u0002J\u0010\u0010L\u001a\u0002062\u0006\u0010M\u001a\u00020NH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R(\u00103\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020105\u0012\u0004\u0012\u000206\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00107\u001a\u0004\u0018\u00010'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u000e\u0010>\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/amazon/rabbit/android/performance/PerformanceOverlay;", "", "<init>", "()V", "UPDATE_INTERVAL_MS", "", "WARNING_THRESHOLD_CPU", "", "WARNING_THRESHOLD_RAM_PCT", "SNAPSHOT_DEBOUNCE_MS", "SETTLE_DURATION_MS", "SAMPLE_DURATION_MS", "OVERLAY_ALPHA", "", "SNAP_BTN_ALPHA", "COLOR_CHANNEL_MAX", "HORIZONTAL_PADDING_DP", "", "VERTICAL_PADDING_DP", "SNAP_BTN_PADDING_DP", "LABEL_TEXT_SIZE_SP", "SNAP_BTN_TEXT_SIZE_SP", "PERCENT_MULTIPLIER", "BYTES_PER_KB", "BYTES_PER_MB", "overlayView", "Landroid/widget/LinearLayout;", "cpuText", "Landroid/widget/TextView;", "ramText", "snapBtn", "handler", "Landroid/os/Handler;", "metricsThread", "Landroid/os/HandlerThread;", "metricsHandler", "ensureMetricsHandler", "activeActivityRef", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "lastSnapshotTime", "isOverlayEnabled", "", "generation", "screenLandTime", "sampleBuffer", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Pair;", "screenCpu", "", "screenRam", "snapshotRecorder", "Lkotlin/Function1;", "", "", "activeActivity", "getActiveActivity", "()Landroid/app/Activity;", "isVisible", "show", "activity", "hideOverlay", BleState.INITIALIZED, "init", RabbitGeoStudioLaunchContext.PARAM_APP, "Landroid/app/Application;", "recorder", "stop", "showOverlay", "hideFromActivity", "updateRunnable", "Ljava/lang/Runnable;", "displayMetrics", "cpu", "usedMB", "ramPct", "captureSnapshot", "context", "Landroid/content/Context;", "MetricsReader", "ViewHelper", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
public final class PerformanceOverlay {
    private static final double BYTES_PER_KB = 1024.0d;
    private static final double BYTES_PER_MB = 1048576.0d;
    private static final int COLOR_CHANNEL_MAX = 255;
    private static final float HORIZONTAL_PADDING_DP = 12.0f;
    private static final float LABEL_TEXT_SIZE_SP = 11.0f;
    private static final int OVERLAY_ALPHA = 180;
    private static final double PERCENT_MULTIPLIER = 100.0d;
    private static final long SAMPLE_DURATION_MS = 6000;
    private static final long SETTLE_DURATION_MS = 3000;
    private static final long SNAPSHOT_DEBOUNCE_MS = 2000;
    private static final int SNAP_BTN_ALPHA = 120;
    private static final float SNAP_BTN_PADDING_DP = 6.0f;
    private static final float SNAP_BTN_TEXT_SIZE_SP = 13.0f;
    private static final long UPDATE_INTERVAL_MS = 1000;
    private static final float VERTICAL_PADDING_DP = 2.0f;
    private static final double WARNING_THRESHOLD_CPU = 80.0d;
    private static final double WARNING_THRESHOLD_RAM_PCT = 85.0d;
    private static volatile WeakReference<Activity> activeActivityRef;
    private static TextView cpuText;
    private static volatile long generation;
    private static volatile boolean initialized;
    private static volatile long lastSnapshotTime;
    private static volatile Handler metricsHandler;
    private static volatile HandlerThread metricsThread;
    private static volatile LinearLayout overlayView;
    private static TextView ramText;
    private static volatile long screenLandTime;
    private static TextView snapBtn;
    private static volatile Function1<? super Map<String, String>, Unit> snapshotRecorder;
    public static final PerformanceOverlay INSTANCE = new PerformanceOverlay();
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static volatile boolean isOverlayEnabled = true;
    private static final CopyOnWriteArrayList<Pair<Double, Double>> sampleBuffer = new CopyOnWriteArrayList<>();
    private static volatile String screenCpu = "...";
    private static volatile String screenRam = "...";
    private static final Runnable updateRunnable = new PerformanceOverlay$updateRunnable$1();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PerformanceOverlay.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\bH\u0002J\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/performance/PerformanceOverlay$MetricsReader;", "", "<init>", "()V", "CPU_STAT_UTIME_INDEX", "", "CPU_STAT_STIME_INDEX", "DEFAULT_CLK_TCK", "", "MS_PER_SECOND", "prevCpuTime", "prevWallTime", "getCpuUsage", "", "sysconf", "getMemoryUsageMB", "Lkotlin/Pair;", "context", "Landroid/content/Context;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MetricsReader {
        private static final int CPU_STAT_STIME_INDEX = 12;
        private static final int CPU_STAT_UTIME_INDEX = 11;
        private static final long DEFAULT_CLK_TCK = 100;
        private static final long MS_PER_SECOND = 1000;
        public static final MetricsReader INSTANCE = new MetricsReader();
        private static volatile long prevCpuTime = -1;
        private static volatile long prevWallTime = -1;

        private MetricsReader() {
        }

        private final long sysconf() {
            try {
                return Os.sysconf(OsConstants._SC_CLK_TCK);
            } catch (Exception unused) {
                return 100L;
            }
        }

        public final double getCpuUsage() {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile("/proc/" + Process.myPid() + "/stat", "r");
                try {
                    String line = randomAccessFile.readLine();
                    CloseableKt.closeFinally(randomAccessFile, null);
                    Intrinsics.checkNotNull(line);
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.substringAfter$default(line, ") ", (String) null, 2, (Object) null), new String[]{" "}, false, 0, 6, (Object) null);
                    long j2 = Long.parseLong((String) listSplit$default.get(11)) + Long.parseLong((String) listSplit$default.get(12));
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (prevCpuTime < 0) {
                        prevCpuTime = j2;
                        prevWallTime = jUptimeMillis;
                        return -1.0d;
                    }
                    long j3 = j2 - prevCpuTime;
                    long j4 = jUptimeMillis - prevWallTime;
                    prevCpuTime = j2;
                    prevWallTime = jUptimeMillis;
                    if (j4 <= 0) {
                        return -1.0d;
                    }
                    return RangesKt___RangesKt.coerceIn(((((j3 * 1000) / sysconf()) / j4) * 100.0d) / ((double) Runtime.getRuntime().availableProcessors()), 0.0d, 100.0d);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(randomAccessFile, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
                return -1.0d;
            }
        }

        public final Pair<Double, Double> getMemoryUsageMB(Context context) {
            ActivityManager activityManager = (ActivityManager) SuggestionsAdapter$$ExternalSyntheticOutline0.m(context, "context", "activity", "null cannot be cast to non-null type android.app.ActivityManager");
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            double totalPss = ((double) memoryInfo.getTotalPss()) / PerformanceOverlay.BYTES_PER_KB;
            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo2);
            return new Pair<>(Double.valueOf(totalPss), Double.valueOf(memoryInfo2.totalMem / 1048576.0d));
        }
    }

    /* JADX INFO: compiled from: PerformanceOverlay.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/performance/PerformanceOverlay$ViewHelper;", "", "<init>", "()V", "makeLabel", "Landroid/widget/TextView;", "activity", "Landroid/app/Activity;", "dpToPx", "", "dp", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewHelper {
        public static final ViewHelper INSTANCE = new ViewHelper();

        private ViewHelper() {
        }

        public final int dpToPx(Activity activity, float dp) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return (int) TypedValue.applyDimension(1, dp, activity.getResources().getDisplayMetrics());
        }

        public final TextView makeLabel(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            TextView textView = new TextView(activity);
            textView.setTextColor(Colors.LIME);
            textView.setTextSize(2, 11.0f);
            return textView;
        }
    }

    /* JADX INFO: renamed from: com.amazon.rabbit.android.performance.PerformanceOverlay$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: PerformanceOverlay.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"com/amazon/rabbit/android/performance/PerformanceOverlay$init$1", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onActivityResumed", "", "activity", "Landroid/app/Activity;", "onActivityPaused", "onActivityCreated", "a", "b", "Landroid/os/Bundle;", "onActivityStarted", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        /* JADX INFO: Access modifiers changed from: private */
        public static final void onActivityResumed$lambda$0(Context context, Activity activity) {
            PerformanceOverlay.handler.post(new OptionsDialog$$ExternalSyntheticLambda2(1, context.getSharedPreferences("remote_feature_overrides", 0).getBoolean("PERFORMANCE_OVERLAY_ENABLED", false), activity));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onActivityResumed$lambda$0$0(Activity activity, boolean z2) {
            WeakReference weakReference = PerformanceOverlay.activeActivityRef;
            if ((weakReference != null ? (Activity) weakReference.get() : null) != activity) {
                return;
            }
            if (PerformanceOverlay.isOverlayEnabled && z2) {
                PerformanceOverlay.INSTANCE.showOverlay(activity);
            } else {
                if (z2) {
                    return;
                }
                PerformanceOverlay.INSTANCE.hideFromActivity(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity a2, Bundle b2) {
            Intrinsics.checkNotNullParameter(a2, "a");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity a2) {
            Intrinsics.checkNotNullParameter(a2, "a");
            WeakReference weakReference = PerformanceOverlay.activeActivityRef;
            if ((weakReference != null ? (Activity) weakReference.get() : null) == a2) {
                PerformanceOverlay.INSTANCE.hideFromActivity(a2);
                PerformanceOverlay.activeActivityRef = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            WeakReference weakReference = PerformanceOverlay.activeActivityRef;
            if ((weakReference != null ? (Activity) weakReference.get() : null) == activity) {
                PerformanceOverlay.INSTANCE.hideFromActivity(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(final Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            PerformanceOverlay performanceOverlay = PerformanceOverlay.INSTANCE;
            PerformanceOverlay.activeActivityRef = new WeakReference(activity);
            PerformanceOverlay.screenLandTime = SystemClock.uptimeMillis();
            PerformanceOverlay.sampleBuffer.clear();
            PerformanceOverlay.screenCpu = "...";
            PerformanceOverlay.screenRam = "...";
            final Context applicationContext = activity.getApplicationContext();
            Handler handlerEnsureMetricsHandler = PerformanceOverlay.INSTANCE.ensureMetricsHandler();
            if (handlerEnsureMetricsHandler != null) {
                handlerEnsureMetricsHandler.post(new Runnable() { // from class: com.amazon.rabbit.android.performance.PerformanceOverlay$init$1$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PerformanceOverlay.AnonymousClass1.onActivityResumed$lambda$0(applicationContext, activity);
                    }
                });
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity a2, Bundle b2) {
            Intrinsics.checkNotNullParameter(a2, "a");
            Intrinsics.checkNotNullParameter(b2, "b");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity a2) {
            Intrinsics.checkNotNullParameter(a2, "a");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity a2) {
            Intrinsics.checkNotNullParameter(a2, "a");
        }
    }

    private PerformanceOverlay() {
    }

    private final void captureSnapshot(Context context) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - lastSnapshotTime < 2000) {
            return;
        }
        if (Intrinsics.areEqual(screenCpu, "...")) {
            Toast.makeText(context, "⏳ Wait for Memory to Settle", 0).show();
            return;
        }
        lastSnapshotTime = jUptimeMillis;
        Context applicationContext = context.getApplicationContext();
        Handler handlerEnsureMetricsHandler = ensureMetricsHandler();
        if (handlerEnsureMetricsHandler != null) {
            handlerEnsureMetricsHandler.post(new EncoderImpl$$ExternalSyntheticLambda8(applicationContext, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureSnapshot$lambda$0(Context context) {
        MetricsReader metricsReader = MetricsReader.INSTANCE;
        Intrinsics.checkNotNull(context);
        Pair<Double, Double> memoryUsageMB = metricsReader.getMemoryUsageMB(context);
        double dDoubleValue = memoryUsageMB.first.doubleValue();
        final double dDoubleValue2 = memoryUsageMB.second.doubleValue();
        final double d2 = dDoubleValue2 > 0.0d ? 100.0d * (dDoubleValue / dDoubleValue2) : 0.0d;
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        String strValueOf = "unknown";
        final String str = string == null ? "unknown" : string;
        try {
            Object systemService = context.getSystemService("batterymanager");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
            strValueOf = String.valueOf(((BatteryManager) systemService).getIntProperty(4));
        } catch (Exception unused) {
        }
        final String str2 = strValueOf;
        handler.post(new Runnable() { // from class: com.amazon.rabbit.android.performance.PerformanceOverlay$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PerformanceOverlay.captureSnapshot$lambda$0$0(dDoubleValue2, d2, str2, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureSnapshot$lambda$0$0(double d2, double d3, String str, String str2) {
        Activity activeActivity;
        String string;
        if (overlayView == null || (activeActivity = INSTANCE.getActiveActivity()) == null) {
            return;
        }
        Pair pair = TuplesKt.to("cpu_usage", screenCpu);
        Pair pair2 = TuplesKt.to("memory_average", screenRam);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        Pair pair3 = TuplesKt.to("max_heap_size_mb", UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{Double.valueOf(d2)}, 1, locale, "%.0f", "format(...)"));
        Pair pair4 = TuplesKt.to(MetricsConstants.DESCRIPTION, UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{Double.valueOf(d3)}, 1, locale, "%.1f%%", "format(...)"));
        Pair pair5 = TuplesKt.to(MetricsConfiguration.HARDWARE, Build.MODEL);
        Pair pair6 = TuplesKt.to("version", Build.VERSION.RELEASE);
        Pair pair7 = TuplesKt.to("source_activity", activeActivity.getClass().getSimpleName());
        CharSequence title = activeActivity.getTitle();
        if (title == null || (string = title.toString()) == null) {
            string = "unknown";
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to("view_controller", string), TuplesKt.to("battery_level", str), TuplesKt.to("device_id", str2));
        Function1<? super Map<String, String>, Unit> function1 = snapshotRecorder;
        if (function1 != null) {
            function1.invoke(mapMapOf);
        }
        Toast.makeText(activeActivity, "📸 Snapshot saved", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void displayMetrics(double cpu, double usedMB, double ramPct) {
        String strM;
        CopyOnWriteArrayList<Pair<Double, Double>> copyOnWriteArrayList = sampleBuffer;
        if (!copyOnWriteArrayList.isEmpty() && Intrinsics.areEqual(screenCpu, "...")) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList, 10));
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((Number) ((Pair) it.next()).first).doubleValue()));
            }
            List listSorted = CollectionsKt___CollectionsKt.sorted(arrayList);
            CopyOnWriteArrayList<Pair<Double, Double>> copyOnWriteArrayList2 = sampleBuffer;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList2, 10));
            Iterator<T> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Double.valueOf(((Number) ((Pair) it2.next()).second).doubleValue()));
            }
            List listSorted2 = CollectionsKt___CollectionsKt.sorted(arrayList2);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.US;
            screenCpu = UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{listSorted.get(listSorted.size() / 2)}, 1, locale, "%.1f", "format(...)");
            screenRam = UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{listSorted2.get(listSorted2.size() / 2)}, 1, locale, "%.0f", "format(...)");
        }
        int i2 = Colors.LIME;
        int i3 = cpu >= WARNING_THRESHOLD_CPU ? -65536 : -16711936;
        if (ramPct >= WARNING_THRESHOLD_RAM_PCT) {
            i2 = -65536;
        }
        if (cpu < 0.0d) {
            strM = "...";
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            strM = UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{Double.valueOf(cpu)}, 1, Locale.US, "%.1f", "format(...)");
        }
        String strM2 = !Intrinsics.areEqual(screenCpu, "...") ? GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m(" s:", screenCpu, "%") : "";
        TextView textView = cpuText;
        if (textView != null) {
            textView.setText("CPU:" + strM + "%" + strM2);
            textView.setTextColor(i3);
        }
        String strM3 = Intrinsics.areEqual(screenRam, "...") ? "" : TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(" s:", screenRam);
        TextView textView2 = ramText;
        if (textView2 != null) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            textView2.setText("RAM:" + UArraysKt___UArraysJvmKt$$ExternalSyntheticOutline2.m(new Object[]{Double.valueOf(usedMB)}, 1, Locale.US, "%.0f", "format(...)") + "MB" + strM3);
            textView2.setTextColor(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler ensureMetricsHandler() {
        if (metricsThread == null) {
            HandlerThread handlerThread = new HandlerThread("PerfOverlayMetrics");
            handlerThread.start();
            metricsThread = handlerThread;
            metricsHandler = new Handler(handlerThread.getLooper());
        }
        return metricsHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Activity getActiveActivity() {
        WeakReference<Activity> weakReference = activeActivityRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideFromActivity(Activity activity) {
        generation++;
        handler.removeCallbacks(updateRunnable);
        Handler handler2 = metricsHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        LinearLayout linearLayout = overlayView;
        if (linearLayout != null) {
            try {
                Object systemService = activity.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                ((WindowManager) systemService).removeViewImmediate(linearLayout);
            } catch (Exception unused) {
            }
        }
        overlayView = null;
        cpuText = null;
        ramText = null;
        snapBtn = null;
    }

    @JvmStatic
    public static final void hideOverlay() {
        isOverlayEnabled = false;
        PerformanceOverlay performanceOverlay = INSTANCE;
        Activity activeActivity = performanceOverlay.getActiveActivity();
        if (activeActivity != null) {
            performanceOverlay.hideFromActivity(activeActivity);
        }
    }

    @JvmStatic
    public static final void init(Application app2, Function1<? super Map<String, String>, Unit> recorder) {
        Intrinsics.checkNotNullParameter(app2, "app");
        if (initialized) {
            return;
        }
        initialized = true;
        snapshotRecorder = recorder;
        app2.registerActivityLifecycleCallbacks(new AnonymousClass1());
        app2.registerComponentCallbacks(new ComponentCallbacks2() { // from class: com.amazon.rabbit.android.performance.PerformanceOverlay.init.2
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
                PerformanceOverlay.INSTANCE.stop();
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int level) {
                if (level >= 20) {
                    PerformanceOverlay.INSTANCE.stop();
                }
            }
        });
    }

    public static /* synthetic */ void init$default(Application application, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        init(application, function1);
    }

    @JvmStatic
    public static final boolean isVisible() {
        return overlayView != null;
    }

    @JvmStatic
    public static final void show(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        isOverlayEnabled = true;
        INSTANCE.showOverlay(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOverlay(Activity activity) {
        if (overlayView != null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        Object systemService = activity.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(Color.argb(180, 0, 0, 0));
        ViewHelper viewHelper = ViewHelper.INSTANCE;
        int iDpToPx = viewHelper.dpToPx(activity, 12.0f);
        int iDpToPx2 = viewHelper.dpToPx(activity, 2.0f);
        linearLayout.setPadding(iDpToPx, iDpToPx2, iDpToPx, iDpToPx2);
        linearLayout.setGravity(16);
        TextView textViewMakeLabel = viewHelper.makeLabel(activity);
        textViewMakeLabel.setContentDescription("perfMonitorCPULabel");
        cpuText = textViewMakeLabel;
        TextView textViewMakeLabel2 = viewHelper.makeLabel(activity);
        textViewMakeLabel2.setGravity(GravityCompat.END);
        textViewMakeLabel2.setContentDescription("perfMonitorRAMLabel");
        ramText = textViewMakeLabel2;
        TextView textView = new TextView(activity);
        textView.setText("📸");
        textView.setContentDescription("perfMonitorSnapshotButton");
        textView.setTextSize(2, 13.0f);
        textView.setBackgroundColor(Color.argb(120, 255, 255, 255));
        int iDpToPx3 = viewHelper.dpToPx(activity, 6.0f);
        textView.setPadding(iDpToPx3, 0, iDpToPx3, 0);
        textView.setOnClickListener(new PerformanceOverlay$$ExternalSyntheticLambda2());
        snapBtn = textView;
        linearLayout.addView(cpuText, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(ramText, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(snapBtn, new LinearLayout.LayoutParams(-2, -2));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2, 8, -3);
        layoutParams.gravity = 8388659;
        try {
            windowManager.addView(linearLayout, layoutParams);
            overlayView = linearLayout;
            handler.post(updateRunnable);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOverlay$lambda$3$0(View view) {
        PerformanceOverlay performanceOverlay = INSTANCE;
        Activity activeActivity = performanceOverlay.getActiveActivity();
        if (activeActivity != null) {
            performanceOverlay.captureSnapshot(activeActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stop() {
        handler.removeCallbacksAndMessages(null);
        Handler handler2 = metricsHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = metricsThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        metricsThread = null;
        metricsHandler = null;
        Activity activeActivity = getActiveActivity();
        if (activeActivity != null) {
            INSTANCE.hideFromActivity(activeActivity);
        }
        activeActivityRef = null;
        overlayView = null;
        cpuText = null;
        ramText = null;
        snapBtn = null;
    }
}
