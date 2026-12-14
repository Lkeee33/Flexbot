package com.amazon.driversafety.telematics;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.breaks.perks.PerksBannerProvider;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0005\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001aD\u0010\u001d\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0017*\b\u0012\u0004\u0012\u00028\u00000\u00182\"\u0010\u001c\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0019H\u0086@¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010\u001f\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u001f\u0010\u0002\u001a\u0019\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0011\u0010#\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b#\u0010\u0002\u001a\u0011\u0010$\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b$\u0010\u0002\u001a\u0019\u0010&\u001a\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00000%¢\u0006\u0004\b&\u0010'\"\u0014\u0010(\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"", "convertMS2toGs", "(D)D", "", "convertHzToMicroseconds", "(D)I", "", "convertMillisecondsToSeconds", "(J)D", "convertSecondsToMilliseconds", "(D)J", "Ljava/util/Date;", "Ljava/text/SimpleDateFormat;", "dateFormatter", "", "format", "(Ljava/util/Date;Ljava/text/SimpleDateFormat;)Ljava/lang/String;", "E", "Lkotlinx/coroutines/channels/ProducerScope;", "element", "", "sendBlockingSafe", "(Lkotlinx/coroutines/channels/ProducerScope;Ljava/lang/Object;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "process", "collectSafe", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "truncateToHundredths", "numberOfDecimalPlaces", "rounded", "(DI)D", "convertMPStoMPH", "convertMPHtoMPS", "", "median", "(Ljava/util/List;)Ljava/lang/Double;", "GRAVITY_IN_METERS_PER_SECOND", "D", "DriverSafetyTelemetryAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ExtensionsKt {
    public static final double GRAVITY_IN_METERS_PER_SECOND = 9.80665d;

    /* JADX INFO: renamed from: com.amazon.driversafety.telematics.ExtensionsKt$collectSafe$2, reason: invalid class name */
    /* JADX INFO: compiled from: Extensions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class AnonymousClass2<T> implements FlowCollector {
        final /* synthetic */ Function2<T, Continuation<? super Unit>, Object> $process;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
            this.$process = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(T t2, Continuation<? super Unit> continuation) {
            ExtensionsKt$collectSafe$2$emit$1 extensionsKt$collectSafe$2$emit$1;
            if (continuation instanceof ExtensionsKt$collectSafe$2$emit$1) {
                extensionsKt$collectSafe$2$emit$1 = (ExtensionsKt$collectSafe$2$emit$1) continuation;
                int i2 = extensionsKt$collectSafe$2$emit$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    extensionsKt$collectSafe$2$emit$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    extensionsKt$collectSafe$2$emit$1 = new ExtensionsKt$collectSafe$2$emit$1(this, continuation);
                }
            } else {
                extensionsKt$collectSafe$2$emit$1 = new ExtensionsKt$collectSafe$2$emit$1(this, continuation);
            }
            Object obj = extensionsKt$collectSafe$2$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = extensionsKt$collectSafe$2$emit$1.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2<T, Continuation<? super Unit>, Object> function2 = this.$process;
                    extensionsKt$collectSafe$2$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(t2);
                    extensionsKt$collectSafe$2$emit$1.label = 1;
                    if (function2.invoke(t2, extensionsKt$collectSafe$2$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (CancellationException unused) {
            }
            return Unit.INSTANCE;
        }
    }

    public static final <T> Object collectSafe(Flow<? extends T> flow, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objCollect = flow.collect(new AnonymousClass2(function2), continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final int convertHzToMicroseconds(double d2) {
        return (int) ((1.0d / d2) * 1000000.0d);
    }

    public static final double convertMPHtoMPS(double d2) {
        return d2 * 0.44704d;
    }

    public static final double convertMPStoMPH(double d2) {
        return d2 * 2.237d;
    }

    public static final double convertMS2toGs(double d2) {
        return d2 / 9.80665d;
    }

    public static final double convertMillisecondsToSeconds(long j2) {
        return j2 / ((double) 1000);
    }

    public static final long convertSecondsToMilliseconds(double d2) {
        return (long) (d2 * ((double) 1000));
    }

    public static final String format(Date date, SimpleDateFormat dateFormatter) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(dateFormatter, "dateFormatter");
        String str = dateFormatter.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String format$default(Date date, SimpleDateFormat simpleDateFormat, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", new Locale(PerksBannerProvider.FALLBACK_LANGUAGE, "US", "POSIX"));
        }
        return format(date, simpleDateFormat);
    }

    public static final Double median(List<Double> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        List listSorted = CollectionsKt___CollectionsKt.sorted(list);
        if (list.size() % 2 != 0) {
            return (Double) listSorted.get((list.size() - 1) / 2);
        }
        return Double.valueOf((((Number) listSorted.get(list.size() / 2)).doubleValue() * 0.5d) + (((Number) listSorted.get((list.size() / 2) - 1)).doubleValue() * 0.5d));
    }

    public static final double rounded(double d2, int i2) {
        double dPow = Math.pow(10.0d, i2);
        return ((double) MathKt__MathJVMKt.roundToInt(d2 * dPow)) / dPow;
    }

    public static final <E> void sendBlockingSafe(ProducerScope<? super E> producerScope, E e2) {
        Intrinsics.checkNotNullParameter(producerScope, "<this>");
        if (producerScope.isClosedForSend()) {
            return;
        }
        try {
            ChannelsKt.trySendBlocking(producerScope, e2);
        } catch (CancellationException unused) {
        }
    }

    public static final double truncateToHundredths(double d2) {
        return MathKt__MathJVMKt.truncate(d2 * 100.0d) * 0.01d;
    }
}
