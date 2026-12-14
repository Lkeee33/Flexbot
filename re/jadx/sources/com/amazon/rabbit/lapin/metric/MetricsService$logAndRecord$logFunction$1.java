package com.amazon.rabbit.lapin.metric;

import com.amazon.rabbit.android.log.RLog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: MetricsService.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class MetricsService$logAndRecord$logFunction$1 extends FunctionReferenceImpl implements Function3<String, String, Throwable, Integer> {
    public static final MetricsService$logAndRecord$logFunction$1 INSTANCE = new MetricsService$logAndRecord$logFunction$1();

    public MetricsService$logAndRecord$logFunction$1() {
        super(3, RLog.class, "e", "e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Integer invoke(String str, String str2, Throwable th) {
        return Integer.valueOf(RLog.e(str, str2, th));
    }
}
