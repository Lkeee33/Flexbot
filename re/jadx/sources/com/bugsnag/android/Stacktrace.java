package com.bugsnag.android;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: compiled from: Stacktrace.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class Stacktrace implements JsonStream.Streamable {
    public static final Companion Companion = new Companion(0);
    private static final int STACKTRACE_TRIM_LENGTH = 200;
    public final List<Stackframe> trace;

    /* JADX INFO: compiled from: Stacktrace.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bugsnag/android/Stacktrace$Companion;", "", "<init>", "()V", "", "STACKTRACE_TRIM_LENGTH", "I", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static Boolean inProject(String str, Collection collection) {
            Collection collection2 = collection;
            if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str, (String) it.next(), false, 2, null)) {
                        return Boolean.TRUE;
                    }
                }
            }
            return null;
        }
    }

    public Stacktrace(ArrayList arrayList) {
        this.trace = arrayList.size() >= 200 ? arrayList.subList(0, 200) : arrayList;
    }

    public Stacktrace(StackTraceElement[] stackTraceElementArr, Collection<String> collection, Logger logger) {
        Stackframe stackframe;
        int iMin = Math.min(200, stackTraceElementArr.length);
        this.trace = new ArrayList(iMin);
        for (int i2 = 0; i2 < iMin; i2++) {
            Companion companion = Companion;
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            companion.getClass();
            try {
                String className = stackTraceElement.getClassName();
                String methodName = className.length() > 0 ? className + '.' + stackTraceElement.getMethodName() : stackTraceElement.getMethodName();
                String fileName = stackTraceElement.getFileName();
                stackframe = new Stackframe(methodName, fileName == null ? "Unknown" : fileName, Integer.valueOf(stackTraceElement.getLineNumber()), Companion.inProject(className, collection), 48);
            } catch (Exception e2) {
                logger.w("Failed to serialize stacktrace", e2);
                stackframe = null;
            }
            if (stackframe != null) {
                this.trace.add(stackframe);
            }
        }
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws Throwable {
        jsonStream.beginArray();
        Iterator<T> it = this.trace.iterator();
        while (it.hasNext()) {
            jsonStream.value((Stackframe) it.next());
        }
        jsonStream.endArray();
    }
}
