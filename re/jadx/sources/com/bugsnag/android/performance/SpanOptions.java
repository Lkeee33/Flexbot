package com.bugsnag.android.performance;

import a.J$$ExternalSyntheticOutline0;
import android.os.SystemClock;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: SpanOptions.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class SpanOptions {
    public static final Companion Companion = new Companion(0);
    public static final SpanOptions DEFAULTS = new SpanOptions(0, 0, null, true, false, null);
    private static final int OPT_IS_FIRST_CLASS = 8;
    private static final int OPT_MAKE_CONTEXT = 4;
    private static final int OPT_METRICS = 16;
    private static final int OPT_NONE = 0;
    private static final int OPT_PARENT_CONTEXT = 2;
    private static final int OPT_START_TIME = 1;
    public final boolean _isFirstClass;
    public final SpanContext _parentContext;
    public final SpanMetrics _spanMetrics;
    public final long _startTime;
    public final boolean makeContext;
    public final int optionsSet;

    /* JADX INFO: compiled from: SpanOptions.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/bugsnag/android/performance/SpanOptions$Companion;", "", "<init>", "()V", "Lcom/bugsnag/android/performance/SpanOptions;", "DEFAULTS", "Lcom/bugsnag/android/performance/SpanOptions;", "", "OPT_IS_FIRST_CLASS", "I", "OPT_MAKE_CONTEXT", "OPT_METRICS", "OPT_NONE", "OPT_PARENT_CONTEXT", "OPT_START_TIME", "bugsnag-android-performance-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static SpanOptions createWithMetrics$default(Companion companion, SpanMetrics spanMetrics, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                Boolean bool = Boolean.TRUE;
                spanMetrics = new SpanMetrics(bool, bool, bool);
            }
            companion.getClass();
            return SpanOptions.DEFAULTS.withMetrics(spanMetrics);
        }
    }

    public SpanOptions(int i2, long j2, SpanContext spanContext, boolean z2, boolean z3, SpanMetrics spanMetrics) {
        this.optionsSet = i2;
        this.makeContext = z2;
        this._startTime = j2;
        this._isFirstClass = z3;
        this._parentContext = spanContext;
        this._spanMetrics = spanMetrics;
    }

    @JvmStatic
    public static final SpanOptions createAsCurrentContext(boolean z2) {
        Companion.getClass();
        return DEFAULTS.makeCurrentContext(z2);
    }

    @JvmStatic
    public static final SpanOptions createFirstClass(boolean z2) {
        Companion.getClass();
        return DEFAULTS.setFirstClass(z2);
    }

    @JvmStatic
    public static final SpanOptions createWithMetrics() {
        Companion companion = Companion;
        companion.getClass();
        return Companion.createWithMetrics$default(companion, null, 1, null);
    }

    @JvmStatic
    public static final SpanOptions createWithMetrics(SpanMetrics spanMetrics) {
        Companion.getClass();
        return DEFAULTS.withMetrics(spanMetrics);
    }

    @JvmStatic
    public static final SpanOptions createWithRenderingMetrics(boolean z2) {
        Companion.getClass();
        SpanOptions spanOptions = DEFAULTS;
        SpanMetrics spanMetrics = spanOptions._spanMetrics;
        return spanMetrics != null ? spanOptions.withMetrics(new SpanMetrics(Boolean.valueOf(z2), spanMetrics.cpu, spanMetrics.memory)) : spanOptions.withMetrics(new SpanMetrics(6, Boolean.valueOf(z2)));
    }

    @JvmStatic
    public static final SpanOptions createWithStartTime(long j2) {
        Companion.getClass();
        return DEFAULTS.startTime(j2);
    }

    @JvmStatic
    public static final SpanOptions createWithin(SpanContext spanContext) {
        Companion.getClass();
        return DEFAULTS.within(spanContext);
    }

    public static /* synthetic */ SpanOptions withMetrics$default(SpanOptions spanOptions, SpanMetrics spanMetrics, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            Boolean bool = Boolean.TRUE;
            spanMetrics = new SpanMetrics(bool, bool, bool);
        }
        return spanOptions.withMetrics(spanMetrics);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpanOptions)) {
            return false;
        }
        if (isOptionSet(1) || ((SpanOptions) obj).isOptionSet(1)) {
            if (this._startTime != ((SpanOptions) obj)._startTime) {
                return false;
            }
        }
        if ((isOptionSet(2) || ((SpanOptions) obj).isOptionSet(2)) && !Intrinsics.areEqual(getParentContext(), ((SpanOptions) obj).getParentContext())) {
            return false;
        }
        if (isOptionSet(4) || ((SpanOptions) obj).isOptionSet(4)) {
            if (this.makeContext != ((SpanOptions) obj).makeContext) {
                return false;
            }
        }
        if ((isOptionSet(8) || ((SpanOptions) obj).isOptionSet(8)) && !Intrinsics.areEqual(isFirstClass(), ((SpanOptions) obj).isFirstClass())) {
            return false;
        }
        if (isOptionSet(16) || ((SpanOptions) obj).isOptionSet(16)) {
            if (!Intrinsics.areEqual(this._spanMetrics, ((SpanOptions) obj)._spanMetrics)) {
                return false;
            }
        }
        return true;
    }

    public final SpanContext getParentContext() {
        if (isOptionSet(2)) {
            return this._parentContext;
        }
        SpanContext.Storage.getClass();
        return SpanContext.Storage.getCurrent();
    }

    public final long getStartTime() {
        return isOptionSet(1) ? this._startTime : SystemClock.elapsedRealtimeNanos();
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this._startTime) * 961;
        SpanContext parentContext = getParentContext();
        return Boolean.hashCode(this._isFirstClass) + J$$ExternalSyntheticOutline0.m((iHashCode + (parentContext != null ? parentContext.hashCode() : 0)) * 31, 31, this.makeContext);
    }

    public final Boolean isFirstClass() {
        Boolean boolValueOf = Boolean.valueOf(this._isFirstClass);
        if (isOptionSet(8)) {
            return boolValueOf;
        }
        return null;
    }

    public final boolean isOptionSet(int i2) {
        return (this.optionsSet & i2) != 0;
    }

    public final SpanOptions makeCurrentContext(boolean z2) {
        return new SpanOptions(this.optionsSet | 4, this._startTime, this._parentContext, z2, this._isFirstClass, this._spanMetrics);
    }

    public final SpanOptions setFirstClass(boolean z2) {
        return new SpanOptions(this.optionsSet | 8, this._startTime, this._parentContext, this.makeContext, z2, this._spanMetrics);
    }

    public final SpanOptions startTime(long j2) {
        return new SpanOptions(this.optionsSet | 1, j2, this._parentContext, this.makeContext, this._isFirstClass, this._spanMetrics);
    }

    public final String toString() {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m("SpanOptions[");
        if (this.optionsSet == 0) {
            sbM.append(AbstractJsonLexerKt.END_LIST);
        } else {
            if (isOptionSet(1)) {
                sbM.append("startTime=");
                sbM.append(this._startTime);
                sbM.append(AbstractJsonLexerKt.COMMA);
            }
            if (isOptionSet(2)) {
                sbM.append("parentContext=");
                sbM.append(getParentContext());
                sbM.append(AbstractJsonLexerKt.COMMA);
            }
            if (isOptionSet(4)) {
                sbM.append("makeCurrentContext=");
                sbM.append(this.makeContext);
                sbM.append(AbstractJsonLexerKt.COMMA);
            }
            if (isOptionSet(8)) {
                sbM.append("isFirstClass=");
                sbM.append(this._isFirstClass);
                sbM.append(AbstractJsonLexerKt.COMMA);
            }
            if (isOptionSet(16)) {
                sbM.append("metrics=");
                sbM.append(this._spanMetrics);
                sbM.append(AbstractJsonLexerKt.COMMA);
            }
            sbM.setCharAt(StringsKt__StringsKt.getLastIndex(sbM), AbstractJsonLexerKt.END_LIST);
        }
        String string = sbM.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final SpanOptions withMetrics(SpanMetrics spanMetrics) {
        return new SpanOptions(this.optionsSet | 16, this._startTime, this._parentContext, this.makeContext, this._isFirstClass, spanMetrics);
    }

    public final SpanOptions within(SpanContext spanContext) {
        return new SpanOptions(this.optionsSet | 2, this._startTime, spanContext, this.makeContext, this._isFirstClass, this._spanMetrics);
    }
}
