package com.amazon.flex.rabbit.sentinel.utils;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes23.dex */
public final class EventDataHelper$$InjectAdapter extends Binding<EventDataHelper> implements Provider<EventDataHelper> {
    public EventDataHelper$$InjectAdapter() {
        super("com.amazon.flex.rabbit.sentinel.utils.EventDataHelper", "members/com.amazon.flex.rabbit.sentinel.utils.EventDataHelper", false, EventDataHelper.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public EventDataHelper get() {
        return new EventDataHelper();
    }
}
