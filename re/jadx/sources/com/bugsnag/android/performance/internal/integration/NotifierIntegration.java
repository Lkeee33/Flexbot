package com.bugsnag.android.performance.internal.integration;

import androidx.annotation.RestrictTo;
import com.bugsnag.android.Bugsnag;
import com.bugsnag.android.Event;
import com.bugsnag.android.performance.SpanContext;
import com.bugsnag.android.performance.internal.Attributes;
import com.bugsnag.android.performance.internal.SpanImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotifierIntegration.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/bugsnag/android/performance/internal/integration/NotifierIntegration;", "", "<init>", "()V", "", "<set-?>", "linked", "Z", "getLinked$bugsnag_android_performance_impl_release", "()Z", "Lcom/bugsnag/android/performance/internal/SpanImpl;", "topLevelSpan", "Lcom/bugsnag/android/performance/internal/SpanImpl;", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class NotifierIntegration {
    public static final NotifierIntegration INSTANCE = new NotifierIntegration();
    private static boolean linked;
    private static SpanImpl topLevelSpan;

    private NotifierIntegration() {
    }

    public static void link() {
        try {
            if (Bugsnag.isStarted()) {
                Bugsnag.addOnError(new NotifierIntegration$$ExternalSyntheticLambda0());
                linked = true;
            }
        } catch (NoClassDefFoundError unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean link$lambda$1(Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            INSTANCE.getClass();
            SpanContext.Storage.getClass();
            SpanContext current = SpanContext.Storage.getCurrent();
            if (Intrinsics.areEqual(current, SpanContext.Storage.getInvalid())) {
                current = null;
            }
            if (current == null) {
                current = topLevelSpan;
            }
            if (current == null) {
                return true;
            }
            event.setTraceCorrelation(current.getTraceId(), current.getSpanId());
            return true;
        } catch (NoSuchMethodError unused) {
            return true;
        }
    }

    public static void onSpanEnded(SpanImpl span) {
        Intrinsics.checkNotNullParameter(span, "span");
        if (linked && topLevelSpan == span) {
            topLevelSpan = null;
        }
    }

    public static void onSpanStarted(SpanImpl span) {
        Intrinsics.checkNotNullParameter(span, "span");
        if (linked) {
            Attributes attributes = span.attributes;
            attributes.getClass();
            Intrinsics.checkNotNullParameter("bugsnag.span.first_class", "name");
            if (Intrinsics.areEqual(attributes.content.get("bugsnag.span.first_class"), Boolean.TRUE)) {
                topLevelSpan = span;
            }
        }
    }
}
