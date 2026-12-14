package com.amazon.rabbit.android.log.crash;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class AppForegroundDetector$$InjectAdapter extends Binding<AppForegroundDetector> implements Provider<AppForegroundDetector> {
    public AppForegroundDetector$$InjectAdapter() {
        super("com.amazon.rabbit.android.log.crash.AppForegroundDetector", "members/com.amazon.rabbit.android.log.crash.AppForegroundDetector", true, AppForegroundDetector.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public AppForegroundDetector get() {
        return new AppForegroundDetector();
    }
}
