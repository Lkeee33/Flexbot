package com.amazon.rabbit.android.bunny.integ;

import android.content.Context;
import android.content.SharedPreferences;
import com.amazon.bivis.middleware.utils.Logger;
import com.amazon.lastmile.mobile.workflow.ToolbarKt$$ExternalSyntheticLambda0;
import java.lang.invoke.MethodHandles;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import v.f$$ExternalSyntheticLambda6;
import v.h$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: BootNumberRepository.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \"2\u00020\u0001:\u0001\"B-\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\nJ\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR$\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001c¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/bunny/integ/BootNumberRepositoryImpl;", "Lcom/amazon/rabbit/android/bunny/integ/BootNumberRepository;", "context", "Landroid/content/Context;", "systemCurrentTimeMillis", "Lkotlin/Function0;", "", "systemClockElapsedRealtime", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "(Landroid/content/Context;)V", "sharedPrefs", "Landroid/content/SharedPreferences;", "getSharedPrefs", "()Landroid/content/SharedPreferences;", "sharedPrefs$delegate", "Lkotlin/Lazy;", "lock", "", "started", "", "start", "", "value", "persistedBootNumber", "getPersistedBootNumber", "()J", "setPersistedBootNumber", "(J)V", BootNumberRepositoryImpl.BOOT_NUMBER, "getBootNumber", "persistedBootTime", "getPersistedBootTime", "setPersistedBootTime", "Companion", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BootNumberRepositoryImpl implements BootNumberRepository {
    private static final String BOOT_NUMBER = "bootNumber";
    private static final String LAST_BOOT_TIME = "lastBootTime";
    private static final String TAG = "BootNumberRepositoryImpl";
    private static final long TOLERANCE_MS = 2000;
    private final Object lock;

    /* JADX INFO: renamed from: sharedPrefs$delegate, reason: from kotlin metadata */
    private final Lazy sharedPrefs;
    private boolean started;
    private final Function0<Long> systemClockElapsedRealtime;
    private final Function0<Long> systemCurrentTimeMillis;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Inject
    public BootNumberRepositoryImpl(Context context) {
        this(context, new f$$ExternalSyntheticLambda6(5), new ToolbarKt$$ExternalSyntheticLambda0(4));
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public BootNumberRepositoryImpl(Context context, Function0<Long> systemCurrentTimeMillis, Function0<Long> systemClockElapsedRealtime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(systemCurrentTimeMillis, "systemCurrentTimeMillis");
        Intrinsics.checkNotNullParameter(systemClockElapsedRealtime, "systemClockElapsedRealtime");
        this.systemCurrentTimeMillis = systemCurrentTimeMillis;
        this.systemClockElapsedRealtime = systemClockElapsedRealtime;
        this.sharedPrefs = LazyKt.lazy(new h$$ExternalSyntheticLambda0(context, 6));
        this.lock = new Object();
    }

    private final long getPersistedBootNumber() {
        return getSharedPrefs().getLong(BOOT_NUMBER, 0L);
    }

    private final long getPersistedBootTime() {
        return getSharedPrefs().getLong(LAST_BOOT_TIME, 0L);
    }

    private final SharedPreferences getSharedPrefs() {
        Object value = this.sharedPrefs.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    private final void setPersistedBootNumber(long j2) {
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        editorEdit.putLong(BOOT_NUMBER, j2);
        editorEdit.apply();
    }

    private final void setPersistedBootTime(long j2) {
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        editorEdit.putLong(LAST_BOOT_TIME, j2);
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences sharedPrefs_delegate$lambda$0(Context context) {
        return context.getSharedPreferences(TAG, 0);
    }

    @Override // com.amazon.rabbit.android.bunny.integ.BootNumberRepository
    public long getBootNumber() {
        return getPersistedBootNumber();
    }

    @Override // com.amazon.rabbit.android.bunny.integ.BootNumberRepository
    public void start() {
        synchronized (this.lock) {
            try {
                if (this.started) {
                    return;
                }
                this.started = true;
                Logger logger = Logger.INSTANCE;
                if (logger.getDEBUG()) {
                    logger.getTAG();
                    Class<?> clsLookupClass = MethodHandles.lookup().lookupClass();
                    Intrinsics.checkNotNullExpressionValue(clsLookupClass, "lookupClass(...)");
                    logger.format(clsLookupClass, "Starting");
                }
                long jLongValue = this.systemCurrentTimeMillis.invoke().longValue() - this.systemClockElapsedRealtime.invoke().longValue();
                if (jLongValue - getPersistedBootTime() > 2000) {
                    setPersistedBootNumber(getBootNumber() + 1);
                    String str = "Reboot detected. New boot number is " + getBootNumber();
                    if (logger.getDEBUG()) {
                        logger.getTAG();
                        Class<?> clsLookupClass2 = MethodHandles.lookup().lookupClass();
                        Intrinsics.checkNotNullExpressionValue(clsLookupClass2, "lookupClass(...)");
                        logger.format(clsLookupClass2, str);
                    }
                } else {
                    String str2 = "No reboot detected. Boot number remains " + getBootNumber();
                    if (logger.getDEBUG()) {
                        logger.getTAG();
                        Class<?> clsLookupClass3 = MethodHandles.lookup().lookupClass();
                        Intrinsics.checkNotNullExpressionValue(clsLookupClass3, "lookupClass(...)");
                        logger.format(clsLookupClass3, str2);
                    }
                }
                setPersistedBootTime(jLongValue);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
