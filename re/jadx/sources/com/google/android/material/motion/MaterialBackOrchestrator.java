package com.google.android.material.motion;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.BackEventCompat;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class MaterialBackOrchestrator {

    @Nullable
    public final BackCallbackDelegate backCallbackDelegate = createBackCallbackDelegate();

    @NonNull
    public final MaterialBackHandler backHandler;

    @NonNull
    public final View view;

    @RequiresApi(33)
    public static class Api33BackCallbackDelegate implements BackCallbackDelegate {

        @Nullable
        public OnBackInvokedCallback onBackInvokedCallback;

        private Api33BackCallbackDelegate() {
        }

        public /* synthetic */ Api33BackCallbackDelegate(int i2) {
            this();
        }

        public OnBackInvokedCallback createOnBackInvokedCallback(@NonNull final MaterialBackHandler materialBackHandler) {
            Objects.requireNonNull(materialBackHandler);
            return new OnBackInvokedCallback() { // from class: com.google.android.material.motion.MaterialBackOrchestrator$Api33BackCallbackDelegate$$ExternalSyntheticLambda0
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    materialBackHandler.handleBackInvoked();
                }
            };
        }
    }

    @RequiresApi(34)
    public static class Api34BackCallbackDelegate extends Api33BackCallbackDelegate {
        private Api34BackCallbackDelegate() {
            super(0);
        }

        public /* synthetic */ Api34BackCallbackDelegate(int i2) {
            this();
        }

        @Override // com.google.android.material.motion.MaterialBackOrchestrator.Api33BackCallbackDelegate
        public final OnBackInvokedCallback createOnBackInvokedCallback(@NonNull final MaterialBackHandler materialBackHandler) {
            return new OnBackAnimationCallback() { // from class: com.google.android.material.motion.MaterialBackOrchestrator.Api34BackCallbackDelegate.1
                public final void onBackCancelled() {
                    if (Api34BackCallbackDelegate.this.onBackInvokedCallback != null) {
                        materialBackHandler.cancelBackProgress();
                    }
                }

                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    materialBackHandler.handleBackInvoked();
                }

                public final void onBackProgressed(@NonNull BackEvent backEvent) {
                    if (Api34BackCallbackDelegate.this.onBackInvokedCallback != null) {
                        materialBackHandler.updateBackProgress(new BackEventCompat(backEvent));
                    }
                }

                public final void onBackStarted(@NonNull BackEvent backEvent) {
                    if (Api34BackCallbackDelegate.this.onBackInvokedCallback != null) {
                        materialBackHandler.startBackProgress(new BackEventCompat(backEvent));
                    }
                }
            };
        }
    }

    public interface BackCallbackDelegate {
    }

    public MaterialBackOrchestrator(@NonNull MaterialBackHandler materialBackHandler, @NonNull View view) {
        this.backHandler = materialBackHandler;
        this.view = view;
    }

    @Nullable
    private static BackCallbackDelegate createBackCallbackDelegate() {
        int i2 = 0;
        return Build.VERSION.SDK_INT >= 34 ? new Api34BackCallbackDelegate(i2) : new Api33BackCallbackDelegate(i2);
    }

    public final void startListeningForBackCallbacks(boolean z2) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        BackCallbackDelegate backCallbackDelegate = this.backCallbackDelegate;
        if (backCallbackDelegate != null) {
            Api33BackCallbackDelegate api33BackCallbackDelegate = (Api33BackCallbackDelegate) backCallbackDelegate;
            if (api33BackCallbackDelegate.onBackInvokedCallback == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = this.view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackCreateOnBackInvokedCallback = api33BackCallbackDelegate.createOnBackInvokedCallback(this.backHandler);
                api33BackCallbackDelegate.onBackInvokedCallback = onBackInvokedCallbackCreateOnBackInvokedCallback;
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z2 ? 1000000 : 0, onBackInvokedCallbackCreateOnBackInvokedCallback);
            }
        }
    }

    public final void stopListeningForBackCallbacks() {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        BackCallbackDelegate backCallbackDelegate = this.backCallbackDelegate;
        if (backCallbackDelegate != null) {
            Api33BackCallbackDelegate api33BackCallbackDelegate = (Api33BackCallbackDelegate) backCallbackDelegate;
            if (api33BackCallbackDelegate.onBackInvokedCallback == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = this.view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(api33BackCallbackDelegate.onBackInvokedCallback);
            api33BackCallbackDelegate.onBackInvokedCallback = null;
        }
    }
}
