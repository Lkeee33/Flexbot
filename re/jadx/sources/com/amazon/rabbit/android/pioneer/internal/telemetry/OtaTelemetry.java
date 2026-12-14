package com.amazon.rabbit.android.pioneer.internal.telemetry;

import com.bugsnag.android.performance.Span;
import kotlin.Metadata;

/* JADX INFO: compiled from: OtaTelemetry.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005H&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/internal/telemetry/OtaTelemetry;", "", "startCheck", "Lcom/bugsnag/android/performance/Span;", "runtime", "", "endCheck", "", "span", "outcome", "localVersion", "errorMessage", "startChild", "name", "parent", "recordOtaFailure", "cause", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OtaTelemetry {

    /* JADX INFO: compiled from: OtaTelemetry.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void endCheck$default(OtaTelemetry otaTelemetry, Span span, String str, String str2, String str3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: endCheck");
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        otaTelemetry.endCheck(span, str, str2, str3);
    }

    void endCheck(Span span, String outcome, String localVersion, String errorMessage);

    void recordOtaFailure(Throwable cause);

    Span startCheck(String runtime);

    Span startChild(String name, Span parent);
}
