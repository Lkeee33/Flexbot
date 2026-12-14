package com.kizitonwose.calendar.view;

import android.view.View;
import com.kizitonwose.calendar.view.ViewContainer;

/* JADX INFO: compiled from: Binder.kt */
/* JADX INFO: loaded from: classes16.dex */
public interface Binder<Data, Container extends ViewContainer> {
    void bind(Container container, Data data);

    Container create(View view);
}
