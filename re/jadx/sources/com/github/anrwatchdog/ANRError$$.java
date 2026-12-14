package com.github.anrwatchdog;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ANRError$$ implements Serializable {
    public final String _name;
    public final StackTraceElement[] _stackTrace;

    public class _Thread extends Throwable {
        public _Thread(_Thread _thread) {
            super(ANRError$$.this._name, _thread);
        }

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            setStackTrace(ANRError$$.this._stackTrace);
            return this;
        }
    }

    public ANRError$$(StackTraceElement[] stackTraceElementArr, String str) {
        this._name = str;
        this._stackTrace = stackTraceElementArr;
    }
}
