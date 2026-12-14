package com.amazon.driversafety.safetyenforcement.metrics;

import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ISO8601DateFormatter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/metrics/ISO8601DateFormatter;", "Lcom/amazon/driversafety/safetyenforcement/metrics/DateFormatter;", "<init>", "()V", "iso8601DateFormat", "Ljava/text/SimpleDateFormat;", "lock", "", "format", "", InquiryField.DateField.TYPE, "Ljava/util/Date;", "Companion", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ISO8601DateFormatter implements DateFormatter {
    private static final String ISO_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
    private final SimpleDateFormat iso8601DateFormat;
    private final Object lock;

    public ISO8601DateFormatter() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.iso8601DateFormat = simpleDateFormat;
        this.lock = new Object();
    }

    @Override // com.amazon.driversafety.safetyenforcement.metrics.DateFormatter
    public String format(Date date) {
        String str;
        Intrinsics.checkNotNullParameter(date, "date");
        synchronized (this.lock) {
            str = this.iso8601DateFormat.format(date);
        }
        Intrinsics.checkNotNullExpressionValue(str, "synchronized(...)");
        return str;
    }
}
