package org.koin.core;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.MonotonicTimeSource;
import kotlin.time.TimeSource;
import org.koin.core.logger.EmptyLogger;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;
import org.koin.core.logger.PrintLogger;
import org.koin.core.module.Module;
import org.koin.core.time.DurationExtKt;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: KoinApplication.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lorg/koin/core/KoinApplication;", "", "<init>", "()V", "Companion", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KoinApplication {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final boolean allowOverride;
    public final Koin koin;

    /* JADX INFO: compiled from: KoinApplication.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lorg/koin/core/KoinApplication$Companion;", "", "<init>", "()V", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    private KoinApplication() {
        this.koin = new Koin();
        this.allowOverride = true;
    }

    public /* synthetic */ KoinApplication(int i2) {
        this();
    }

    public static KoinApplication printLogger$default(KoinApplication koinApplication, Level level, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            level = Level.INFO;
        }
        koinApplication.getClass();
        Intrinsics.checkNotNullParameter(level, "level");
        Koin koin = koinApplication.koin;
        KoinPlatformTools.INSTANCE.getClass();
        Intrinsics.checkNotNullParameter(level, "level");
        PrintLogger logger = new PrintLogger(level);
        koin.getClass();
        Intrinsics.checkNotNullParameter(logger, "logger");
        if (koin.logger instanceof EmptyLogger) {
            koin.logger = logger;
            return koinApplication;
        }
        throw new IllegalStateException(("Trying to register Koin logger '" + logger + "' but " + koin.logger + " is already registered!").toString());
    }

    public final void modules(Module... modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        List<Module> modules2 = ArraysKt___ArraysKt.toList(modules);
        Intrinsics.checkNotNullParameter(modules2, "modules");
        Koin koin = this.koin;
        Logger logger = koin.logger;
        Level level = Level.INFO;
        int iCompareTo = logger.level.compareTo(level);
        boolean z2 = this.allowOverride;
        if (iCompareTo > 0) {
            koin.loadModules(modules2, z2, false);
            return;
        }
        TimeSource.Monotonic.INSTANCE.getClass();
        long jM22854markNowz9LOYto = MonotonicTimeSource.INSTANCE.m22854markNowz9LOYto();
        koin.loadModules(modules2, z2, false);
        long jM22861elapsedNowUwyO8pc = TimeSource.Monotonic.ValueTimeMark.m22861elapsedNowUwyO8pc(jM22854markNowz9LOYto);
        int size = koin.instanceRegistry._instances.size();
        Logger logger2 = koin.logger;
        StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(size, "Started ", " definitions in ");
        sbM.append(DurationExtKt.m23224getInMsLRDsOJo(jM22861elapsedNowUwyO8pc));
        sbM.append(" ms");
        logger2.display(level, sbM.toString());
    }
}
