package com.amazon.rabbit.profiler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Debug;
import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.amazon.rabbit.android.log.RLog;
import com.citibox.devices.domain.models.BleState;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Profiler.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u00044567B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\rH\u0007J\b\u0010\u001d\u001a\u00020\u0019H\u0007J\b\u0010\u001e\u001a\u00020\u0019H\u0007J-\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H 0$H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010%J-\u0010&\u001a\u0002H \"\u0004\b\u0000\u0010 2\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H 0$H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010%J/\u0010'\u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020\"2\u0016\u0010(\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010)\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010*J/\u0010+\u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020\"2\u0016\u0010(\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010)\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010*J\u0012\u0010,\u001a\u00020\u00192\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010.\u001a\u00020\u00192\b\u0010-\u001a\u0004\u0018\u00010\u0006H\u0007J)\u0010/\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010)\"\u00020\u0001H\u0007¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u000203H\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\u0010R&\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00068"}, d2 = {"Lcom/amazon/rabbit/profiler/Profiler;", "", "<init>", "()V", "TRACES", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/amazon/rabbit/profiler/TraceKey;", "Lcom/amazon/rabbit/profiler/Trace;", "PROFILER_SWITCH_FILTER", "Landroid/content/IntentFilter;", "PROFILER_START_FILTER", "PROFILER_STOP_FILTER", "value", "", "isEnabled", "isEnabled$annotations", "()Z", "isStarted", "isStarted$annotations", BleState.INITIALIZED, "reporter", "Lcom/amazon/rabbit/profiler/FileReporter;", "memoryProfilerExecutor", "Ljava/util/concurrent/ScheduledExecutorService;", "initialize", "", "context", "Landroid/content/Context;", "enabled", "start", "stop", "profile", "R", "name", "", "block", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "profileWithData", "beginTrace", "nameArgs", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/amazon/rabbit/profiler/TraceKey;", "beginDataTrace", "endTrace", "key", "discardTrace", "marker", "(Ljava/lang/String;[Ljava/lang/Object;)V", "memoryMarker", "usedMemory", "", "ProfilerStart", "ProfilerStop", "ProfilerSwitch", "MemoryProfiler", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Profiler {
    private static boolean initialized;
    private static boolean isStarted;
    private static ScheduledExecutorService memoryProfilerExecutor;
    private static FileReporter reporter;
    public static final Profiler INSTANCE = new Profiler();
    private static final ConcurrentHashMap<TraceKey, Trace> TRACES = new ConcurrentHashMap<>(512);
    private static final IntentFilter PROFILER_SWITCH_FILTER = new IntentFilter("com.amazon.rabbit.profiler.TOGGLE");
    private static final IntentFilter PROFILER_START_FILTER = new IntentFilter("com.amazon.rabbit.profiler.START");
    private static final IntentFilter PROFILER_STOP_FILTER = new IntentFilter("com.amazon.rabbit.profiler.STOP");
    private static boolean isEnabled = true;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Profiler.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/profiler/Profiler$MemoryProfiler;", "Ljava/lang/Runnable;", "<init>", "()V", "memoryInfo", "Landroid/os/Debug$MemoryInfo;", "run", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MemoryProfiler implements Runnable {
        public static final int $stable = 8;
        private final Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();

        @Override // java.lang.Runnable
        public void run() {
            if (Profiler.isStarted()) {
                Debug.getMemoryInfo(this.memoryInfo);
                Profiler.memoryMarker(this.memoryInfo.getTotalPss());
            }
        }
    }

    /* JADX INFO: compiled from: Profiler.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/profiler/Profiler$ProfilerStart;", "Lcom/amazon/rabbit/profiler/Profiler$ProfilerSwitch;", "<init>", "()V", "processAction", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ProfilerStart extends ProfilerSwitch {
        public static final int $stable = 8;

        @Override // com.amazon.rabbit.profiler.Profiler.ProfilerSwitch
        public void processAction() {
            if (Profiler.isStarted()) {
                RLog.i(ProfilerStart.class.getSimpleName(), "Profiler already started; ignoring start request", (Throwable) null);
            } else {
                Profiler.start();
            }
        }
    }

    /* JADX INFO: compiled from: Profiler.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/profiler/Profiler$ProfilerStop;", "Lcom/amazon/rabbit/profiler/Profiler$ProfilerSwitch;", "<init>", "()V", "processAction", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ProfilerStop extends ProfilerSwitch {
        public static final int $stable = 8;

        @Override // com.amazon.rabbit.profiler.Profiler.ProfilerSwitch
        public void processAction() {
            if (Profiler.isStarted()) {
                Profiler.stop();
            } else {
                RLog.i(ProfilerStop.class.getSimpleName(), "Profiler is not running; ignoring stop request", (Throwable) null);
            }
        }
    }

    /* JADX INFO: compiled from: Profiler.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/profiler/Profiler$ProfilerSwitch;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "processAction", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static class ProfilerSwitch extends BroadcastReceiver {
        public static final int $stable = 8;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (!Profiler.isEnabled()) {
                RLog.w(ProfilerSwitch.class.getSimpleName(), "This build does not support profiling. Use a debug build.", (Throwable) null);
            } else if (Profiler.initialized) {
                processAction();
            } else {
                RLog.w(ProfilerSwitch.class.getSimpleName(), "Profiler not initialized; ignoring switch", (Throwable) null);
            }
        }

        public void processAction() {
            if (Profiler.isStarted()) {
                Profiler.stop();
            } else {
                Profiler.start();
            }
        }
    }

    private Profiler() {
    }

    @JvmStatic
    public static final TraceKey beginDataTrace(String name, Object... nameArgs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameArgs, "nameArgs");
        FileReporter fileReporter = null;
        if (!isEnabled || !isStarted) {
            return null;
        }
        if (!initialized) {
            throw new IllegalStateException("Profiler not initialized");
        }
        TraceKey traceKey = new TraceKey(name, nameArgs);
        Trace trace = new Trace(traceKey, true);
        trace.begin();
        TRACES.put(traceKey, trace);
        FileReporter fileReporter2 = reporter;
        if (fileReporter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reporter");
        } else {
            fileReporter = fileReporter2;
        }
        fileReporter.onTraceBegin(trace);
        return traceKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final TraceKey beginTrace(String name, Object... nameArgs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameArgs, "nameArgs");
        FileReporter fileReporter = null;
        Object[] objArr = 0;
        if (!isEnabled || !isStarted) {
            return null;
        }
        if (!initialized) {
            throw new IllegalStateException("Profiler not initialized");
        }
        TraceKey traceKey = new TraceKey(name, nameArgs);
        Trace trace = new Trace(traceKey, false, 2, objArr == true ? 1 : 0);
        trace.begin();
        TRACES.put(traceKey, trace);
        FileReporter fileReporter2 = reporter;
        if (fileReporter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reporter");
        } else {
            fileReporter = fileReporter2;
        }
        fileReporter.onTraceBegin(trace);
        return traceKey;
    }

    @JvmStatic
    public static final void discardTrace(TraceKey key) {
        if (isEnabled && isStarted) {
            if (!initialized) {
                throw new IllegalStateException("Profiler not initialized");
            }
            if (key != null) {
                TRACES.remove(key);
            }
        }
    }

    @JvmStatic
    public static final void endTrace(TraceKey key) {
        Trace traceRemove;
        if (isEnabled && isStarted) {
            if (!initialized) {
                throw new IllegalStateException("Profiler not initialized");
            }
            if (key == null || (traceRemove = TRACES.remove(key)) == null || key.getThreadId() != Thread.currentThread().getId()) {
                return;
            }
            traceRemove.end();
            FileReporter fileReporter = reporter;
            if (fileReporter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reporter");
                fileReporter = null;
            }
            fileReporter.onTraceEnd(traceRemove);
        }
    }

    @JvmStatic
    public static final synchronized void initialize(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (initialized) {
            return;
        }
        isEnabled = enabled;
        initialized = true;
        if (enabled) {
            ContextCompat.registerReceiver(context, new ProfilerSwitch(), PROFILER_SWITCH_FILTER, 4);
            ContextCompat.registerReceiver(context, new ProfilerStart(), PROFILER_START_FILTER, 4);
            ContextCompat.registerReceiver(context, new ProfilerStop(), PROFILER_STOP_FILTER, 4);
            reporter = new FileReporter();
        }
    }

    public static final boolean isEnabled() {
        return isEnabled;
    }

    @JvmStatic
    public static /* synthetic */ void isEnabled$annotations() {
    }

    public static final boolean isStarted() {
        return isStarted;
    }

    @JvmStatic
    public static /* synthetic */ void isStarted$annotations() {
    }

    @JvmStatic
    public static final void marker(String name, Object... nameArgs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameArgs, "nameArgs");
        if (isEnabled && isStarted) {
            if (!initialized) {
                throw new IllegalStateException("Profiler not initialized");
            }
            FileReporter fileReporter = reporter;
            if (fileReporter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reporter");
                fileReporter = null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArrCopyOf = Arrays.copyOf(nameArgs, nameArgs.length);
            fileReporter.onMarker(new Marker(DatePickerDefaults$$ExternalSyntheticOutline0.m(name, "format(...)", objArrCopyOf.length, objArrCopyOf), TimeUnit.NANOSECONDS.toMillis(System.nanoTime())));
        }
    }

    @JvmStatic
    public static final void memoryMarker(int usedMemory) {
        if (isEnabled && isStarted) {
            if (!initialized) {
                throw new IllegalStateException("Profiler not initialized");
            }
            FileReporter fileReporter = reporter;
            if (fileReporter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reporter");
                fileReporter = null;
            }
            fileReporter.onMemoryMarker(usedMemory, TimeUnit.NANOSECONDS.toMillis(System.nanoTime()));
        }
    }

    @JvmStatic
    public static final synchronized void start() {
        ScheduledExecutorService scheduledExecutorService;
        try {
            if (isEnabled && !isStarted) {
                if (!initialized) {
                    throw new IllegalStateException("Profiler not initialized");
                }
                isStarted = true;
                FileReporter fileReporter = reporter;
                if (fileReporter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reporter");
                    fileReporter = null;
                }
                fileReporter.onProfilerStart();
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
                Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
                memoryProfilerExecutor = scheduledExecutorServiceNewScheduledThreadPool;
                if (scheduledExecutorServiceNewScheduledThreadPool == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("memoryProfilerExecutor");
                    scheduledExecutorService = null;
                } else {
                    scheduledExecutorService = scheduledExecutorServiceNewScheduledThreadPool;
                }
                scheduledExecutorService.scheduleAtFixedRate(new MemoryProfiler(), 0L, 100L, TimeUnit.MILLISECONDS);
                RLog.i("Profiler", "profiler started", (Throwable) null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @JvmStatic
    public static final synchronized void stop() {
        try {
            if (isEnabled && isStarted) {
                if (!initialized) {
                    throw new IllegalStateException("Profiler not initialized");
                }
                isStarted = false;
                TRACES.clear();
                ScheduledExecutorService scheduledExecutorService = memoryProfilerExecutor;
                if (scheduledExecutorService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("memoryProfilerExecutor");
                    scheduledExecutorService = null;
                }
                scheduledExecutorService.shutdown();
                FileReporter fileReporter = reporter;
                if (fileReporter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("reporter");
                    fileReporter = null;
                }
                fileReporter.onProfilerStop();
                RLog.i("Profiler", "profiler stopped", (Throwable) null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final <R> R profile(String name, Function0<? extends R> block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            InlineMarker.finallyEnd(1);
        }
    }

    public final <R> R profileWithData(String name, Function0<? extends R> block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        beginDataTrace(name, new Object[0]);
        try {
            return block.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            InlineMarker.finallyEnd(1);
        }
    }
}
