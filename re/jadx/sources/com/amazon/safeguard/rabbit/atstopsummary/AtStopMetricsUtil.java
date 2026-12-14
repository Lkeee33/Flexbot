package com.amazon.safeguard.rabbit.atstopsummary;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.breaks.perks.PerksBannerProvider;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtStopMetricsLogger.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopMetricsUtil;", "", "<init>", "()V", "Companion", "at-stop_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AtStopMetricsUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean anonymizeEnabled;
    private static final SimpleDateFormat loggingDateFormatter;

    /* JADX INFO: compiled from: AtStopMetricsLogger.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/safeguard/rabbit/atstopsummary/AtStopMetricsUtil$Companion;", "", "<init>", "()V", "loggingDateFormatter", "Ljava/text/SimpleDateFormat;", "anonymizeEnabled", "", "anonymizeEvents", "", "enabled", "anonymizeEventIfNeeded", "metric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "dateFormat", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "at-stop_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void anonymizeEventIfNeeded(RabbitMetric metric) {
            Intrinsics.checkNotNullParameter(metric, "metric");
            if (AtStopMetricsUtil.anonymizeEnabled) {
                metric.addAttribute(EventAttributes.TRANSPORTER_ID, " ");
            }
        }

        public final void anonymizeEvents(boolean enabled) {
            AtStopMetricsUtil.anonymizeEnabled = enabled;
        }

        public final String dateFormat(long timestamp) {
            String str = AtStopMetricsUtil.loggingDateFormatter.format(Long.valueOf(timestamp));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", new Locale(PerksBannerProvider.FALLBACK_LANGUAGE, "US", "POSIX"));
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        loggingDateFormatter = simpleDateFormat;
        anonymizeEnabled = true;
    }
}
