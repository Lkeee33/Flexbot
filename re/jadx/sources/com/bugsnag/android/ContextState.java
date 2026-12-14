package com.bugsnag.android;

import com.bugsnag.android.internal.StateObserver;
import java.util.Iterator;

/* JADX INFO: compiled from: ContextState.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/bugsnag/android/ContextState;", "Lcom/bugsnag/android/BaseObservable;", "<init>", "()V", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContextState extends BaseObservable {
    private static final String MANUAL = "__BUGSNAG_MANUAL_CONTEXT__";
    public String automaticContext;
    public String manualContext;

    public final void emitObservableEvent() {
        if (getObservers$bugsnag_android_core_release().isEmpty()) {
            return;
        }
        StateEvent.UpdateContext updateContext = new StateEvent.UpdateContext(getContext());
        Iterator<T> it = getObservers$bugsnag_android_core_release().iterator();
        while (it.hasNext()) {
            ((StateObserver) it.next()).onStateChange(updateContext);
        }
    }

    public final String getContext() {
        String str = this.automaticContext;
        if (str == MANUAL) {
            str = null;
        }
        return str == null ? this.manualContext : str;
    }
}
