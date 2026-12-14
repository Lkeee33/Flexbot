package com.bugsnag.android;

import java.util.List;

/* JADX INFO: compiled from: ErrorInternal.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ErrorInternal implements JsonStream.Streamable {
    public static final Companion Companion = new Companion(0);
    public String errorClass;
    public String errorMessage;
    public final List<Stackframe> stacktrace;
    public ErrorType type;

    /* JADX INFO: compiled from: ErrorInternal.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/ErrorInternal$Companion;", "", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public ErrorInternal(String str, String str2, Stacktrace stacktrace, ErrorType errorType) {
        this.errorClass = str;
        this.errorMessage = str2;
        this.type = errorType;
        this.stacktrace = stacktrace.trace;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws Throwable {
        jsonStream.beginObject();
        jsonStream.name("errorClass");
        jsonStream.value(this.errorClass);
        jsonStream.name("message");
        jsonStream.value(this.errorMessage);
        jsonStream.name("type");
        jsonStream.value(this.type.getDesc());
        jsonStream.name("stacktrace");
        jsonStream.value(this.stacktrace);
        jsonStream.endObject();
    }
}
