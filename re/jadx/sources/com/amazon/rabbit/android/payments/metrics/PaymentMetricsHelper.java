package com.amazon.rabbit.android.payments.metrics;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.payments.common.PaymentConstants;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: PaymentMetricsHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\fJ/\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00102\u0006\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/payments/metrics/PaymentMetricsHelper;", "", "<init>", "()V", "durationMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "getDurationMetric$RabbitPaymentsSDK_release", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "setDurationMetric$RabbitPaymentsSDK_release", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;)V", "startDurationTimer", "resetTimer", "", "pauseDurationTimer", "resumeDurationTimer", "parseCurrencyString", "Lkotlin/Pair;", "", "Ljava/math/BigDecimal;", "currencyString", "locale", "Ljava/util/Locale;", "parseCurrencyString$RabbitPaymentsSDK_release", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PaymentMetricsHelper {
    private RabbitMetric durationMetric;

    @Inject
    public PaymentMetricsHelper() {
    }

    public static /* synthetic */ Pair parseCurrencyString$RabbitPaymentsSDK_release$default(PaymentMetricsHelper paymentMetricsHelper, String str, Locale locale, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseCurrencyString");
        }
        if ((i2 & 2) != 0) {
            locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        }
        return paymentMetricsHelper.parseCurrencyString$RabbitPaymentsSDK_release(str, locale);
    }

    /* JADX INFO: renamed from: getDurationMetric$RabbitPaymentsSDK_release, reason: from getter */
    public final RabbitMetric getDurationMetric() {
        return this.durationMetric;
    }

    public final Pair<String, BigDecimal> parseCurrencyString$RabbitPaymentsSDK_release(String currencyString, Locale locale) {
        Intrinsics.checkNotNullParameter(currencyString, "currencyString");
        Intrinsics.checkNotNullParameter(locale, "locale");
        BigDecimal bigDecimal = null;
        if (StringsKt__StringsJVMKt.equals(StringsKt__StringsKt.trim((CharSequence) currencyString).toString(), PaymentConstants.INVALID_AMOUNT, true)) {
            RLog.w("PaymentMetricsHelper", "Invalid currency string received.", (Throwable) null);
            return TuplesKt.to(null, null);
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(currencyString, " ", "", false, 4, (Object) null);
        DecimalFormatSymbols decimalFormatSymbols = DecimalFormatSymbols.getInstance(locale);
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        decimalFormat.setParseBigDecimal(true);
        String string = StringsKt__StringsKt.trim((CharSequence) new Regex("[0-9.,]").replace(strReplace$default, "")).toString();
        String string2 = StringsKt__StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(strReplace$default, string, "", false, 4, (Object) null)).toString();
        try {
            if (!StringsKt__StringsKt.isBlank(string2)) {
                Number number = decimalFormat.parse(string2);
                Intrinsics.checkNotNull(number, "null cannot be cast to non-null type java.math.BigDecimal");
                bigDecimal = (BigDecimal) number;
            }
        } catch (ParseException unused) {
            RLog.w("PaymentMetricsHelper", Camera2CameraImpl$$ExternalSyntheticOutline1.m("Unable to parse amount from '", string2, "' using locale ", locale.toLanguageTag()), (Throwable) null);
        }
        return TuplesKt.to(string, bigDecimal);
    }

    public final void pauseDurationTimer() {
        RabbitMetric rabbitMetric;
        RabbitMetric rabbitMetric2 = this.durationMetric;
        if (rabbitMetric2 != null) {
            EventMetrics eventMetrics = EventMetrics.DURATION;
            if (!rabbitMetric2.isTimerRunning(eventMetrics) || (rabbitMetric = this.durationMetric) == null) {
                return;
            }
            rabbitMetric.stopTimer(eventMetrics);
        }
    }

    public final void resetTimer() {
        RabbitMetric rabbitMetric = this.durationMetric;
        if (rabbitMetric != null) {
            EventMetrics eventMetrics = EventMetrics.DURATION;
            if (rabbitMetric.isTimerRunning(eventMetrics)) {
                rabbitMetric.stopTimer(eventMetrics);
            }
            this.durationMetric = null;
        }
    }

    public final void resumeDurationTimer() {
        RabbitMetric rabbitMetric = this.durationMetric;
        if (rabbitMetric != null) {
            rabbitMetric.resumeTimer(EventMetrics.DURATION);
        }
    }

    public final void setDurationMetric$RabbitPaymentsSDK_release(RabbitMetric rabbitMetric) {
        this.durationMetric = rabbitMetric;
    }

    public final RabbitMetric startDurationTimer() {
        RabbitMetric rabbitMetric = this.durationMetric;
        if (rabbitMetric != null) {
            return rabbitMetric;
        }
        RabbitMetric rabbitMetric2 = new RabbitMetric(EventNames.USER_COMPLETED_WORKFLOW);
        rabbitMetric2.startTimer(EventMetrics.DURATION);
        this.durationMetric = rabbitMetric2;
        return rabbitMetric2;
    }
}
