package org.joda.time.tz;

/* JADX INFO: loaded from: classes21.dex */
public class ZoneInfoLogger {
    static ThreadLocal<Boolean> cVerbose = new ThreadLocal<Boolean>() { // from class: org.joda.time.tz.ZoneInfoLogger.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Boolean initialValue() {
            return Boolean.FALSE;
        }
    };

    public static void set(boolean z2) {
        cVerbose.set(Boolean.valueOf(z2));
    }

    public static boolean verbose() {
        return cVerbose.get().booleanValue();
    }
}
