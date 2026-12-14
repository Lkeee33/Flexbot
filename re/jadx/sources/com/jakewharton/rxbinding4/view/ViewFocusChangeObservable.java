package com.jakewharton.rxbinding4.view;

import android.view.View;
import com.jakewharton.rxbinding4.InitialValueObservable;
import io.reactivex.rxjava3.android.MainThreadDisposable;
import io.reactivex.rxjava3.core.Observer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewFocusChangeObservable.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class ViewFocusChangeObservable extends InitialValueObservable<Boolean> {
    public final View view;

    /* JADX INFO: compiled from: ViewFocusChangeObservable.kt */
    public static final class Listener extends MainThreadDisposable implements View.OnFocusChangeListener {
        public final Observer<? super Boolean> observer;
        public final View view;

        public Listener(View view, Observer<? super Boolean> observer) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(observer, "observer");
            this.view = view;
            this.observer = observer;
        }

        @Override // io.reactivex.rxjava3.android.MainThreadDisposable
        public final void onDispose() {
            this.view.setOnFocusChangeListener(null);
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View v2, boolean z2) {
            Intrinsics.checkParameterIsNotNull(v2, "v");
            if (isDisposed()) {
                return;
            }
            this.observer.onNext(Boolean.valueOf(z2));
        }
    }

    public ViewFocusChangeObservable(View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.view = view;
    }

    @Override // com.jakewharton.rxbinding4.InitialValueObservable
    public final Boolean getInitialValue() {
        return Boolean.valueOf(this.view.hasFocus());
    }

    @Override // com.jakewharton.rxbinding4.InitialValueObservable
    public final void subscribeListener(Observer<? super Boolean> observer) {
        Intrinsics.checkParameterIsNotNull(observer, "observer");
        View view = this.view;
        Listener listener = new Listener(view, observer);
        observer.onSubscribe(listener);
        view.setOnFocusChangeListener(listener);
    }
}
