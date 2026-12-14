package com.bugsnag.android;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: ThreadInternal.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ThreadInternal implements JsonStream.Streamable {
    public final String id;
    public boolean isErrorReportingThread;
    public final String name;
    public final List<Stackframe> stacktrace;
    public final String state;
    public final ErrorType type;

    public ThreadInternal(String str, String str2, ErrorType errorType, boolean z2, String str3, Stacktrace stacktrace) {
        this.id = str;
        this.name = str2;
        this.type = errorType;
        this.isErrorReportingThread = z2;
        this.state = str3;
        this.stacktrace = CollectionsKt___CollectionsKt.toMutableList((Collection) stacktrace.trace);
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws Throwable {
        jsonStream.beginObject();
        jsonStream.name("id");
        jsonStream.value(this.id);
        jsonStream.name("name");
        jsonStream.value(this.name);
        jsonStream.name("type");
        jsonStream.value(this.type.getDesc());
        jsonStream.name("state");
        jsonStream.value(this.state);
        jsonStream.name("stacktrace");
        jsonStream.beginArray();
        Iterator<T> it = this.stacktrace.iterator();
        while (it.hasNext()) {
            jsonStream.value((Stackframe) it.next());
        }
        jsonStream.endArray();
        if (this.isErrorReportingThread) {
            jsonStream.name("errorReportingThread");
            jsonStream.value(true);
        }
        jsonStream.endObject();
    }
}
