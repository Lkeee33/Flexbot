package com.amazon.switchyard.logging.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes18.dex */
public final class TimeHelper$$InjectAdapter extends Binding<TimeHelper> implements Provider<TimeHelper> {
    public TimeHelper$$InjectAdapter() {
        super("com.amazon.switchyard.logging.util.TimeHelper", "members/com.amazon.switchyard.logging.util.TimeHelper", false, TimeHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public TimeHelper get() {
        return new TimeHelper();
    }
}
