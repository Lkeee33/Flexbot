package com.amazon.android.dagger.application;

import android.app.Application;
import android.content.Context;
import com.amazon.android.dagger.DaggerAndroid;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerApplication extends Application {
    public abstract Set<Object> configure(Set<Object> set);

    public void createGraph(Context context) {
        Set<Object> setConfigure = configure(new HashSet());
        setConfigure.add(new ContextModule(context));
        DaggerAndroid.createGraph(setConfigure.toArray());
    }

    @Override // android.app.Application
    public void onCreate() {
        createGraph(getBaseContext());
    }
}
