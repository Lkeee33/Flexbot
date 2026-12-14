package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.adapter;

import com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.event.InternalEvent;
import org.json.JSONException;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public interface EventAdapter<T> {
    T translateFromEvent(InternalEvent internalEvent);

    InternalEvent translateToEvent(T t2) throws JSONException;
}
