package com.amazon.rabbit.android.telemetry;

import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.datetime.Instant;

/* JADX INFO: compiled from: SpanManager.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\tH&J2\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\tH&J$\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/telemetry/SpanManager;", "", "startSpan", "", "name", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Lkotlinx/datetime/Instant;", MessageBusConstant.ATTRIBUTES, "", "endSpan", "RabbitAndroidTelemetry_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SpanManager {

    /* JADX INFO: compiled from: SpanManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void endSpan$default(SpanManager spanManager, String str, Instant instant, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: endSpan");
        }
        if ((i2 & 2) != 0) {
            instant = null;
        }
        if ((i2 & 4) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        spanManager.endSpan(str, instant, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void startSpan$default(SpanManager spanManager, String str, Instant instant, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startSpan");
        }
        if ((i2 & 2) != 0) {
            instant = null;
        }
        if ((i2 & 4) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        spanManager.startSpan(str, instant, map);
    }

    void attributes(String name, Map<String, ? extends Object> attributes);

    void endSpan(String name, Instant timestamp, Map<String, ? extends Object> attributes);

    void startSpan(String name, Instant timestamp, Map<String, ? extends Object> attributes);
}
