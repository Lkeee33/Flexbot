package com.amazon.camel.droid.serializers.interceptors;

import com.amazon.camel.droid.serializers.model.MessageHandle;

/* JADX INFO: loaded from: classes23.dex */
public interface Interceptor<T> {
    T onReceive(MessageHandle messageHandle);
}
