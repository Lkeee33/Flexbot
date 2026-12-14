package com.amazon.lastmile.mobile.telemetry;

import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.datetime.Instant;

/* JADX INFO: compiled from: Span.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bH&J\u001c\u0010\u0007\u001a\u00020\t2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bH&J2\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J&\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bH&J&\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\bH&J\u0014\u0010\u0010\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/telemetry/Span;", "", "addSpan", "name", "", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "Lkotlinx/datetime/Instant;", MessageBusConstant.ATTRIBUTES, "", "", "addEvent", "error", "exception", "", "addLink", "span", "end", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Span {

    /* JADX INFO: compiled from: Span.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void addEvent$default(Span span, String str, Map map, Instant instant, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEvent");
        }
        if ((i2 & 2) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        if ((i2 & 4) != 0) {
            instant = null;
        }
        span.addEvent(str, map, instant);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void addLink$default(Span span, Span span2, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addLink");
        }
        if ((i2 & 2) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        span.addLink(span2, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Span addSpan$default(Span span, String str, Instant instant, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSpan");
        }
        if ((i2 & 2) != 0) {
            instant = null;
        }
        if ((i2 & 4) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        return span.addSpan(str, instant, map);
    }

    static /* synthetic */ void end$default(Span span, Instant instant, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: end");
        }
        if ((i2 & 1) != 0) {
            instant = null;
        }
        span.end(instant);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void error$default(Span span, Throwable th, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
        }
        if ((i2 & 2) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        span.error(th, map);
    }

    void addEvent(String name, Map<String, ? extends Object> attributes, Instant timestamp);

    void addLink(Span span, Map<String, ? extends Object> attributes);

    Span addSpan(String name, Instant timestamp, Map<String, ? extends Object> attributes);

    void attributes(Map<String, ? extends Object> attributes);

    void end(Instant timestamp);

    void error(Throwable exception, Map<String, ? extends Object> attributes);
}
