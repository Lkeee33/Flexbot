package com.squareup.picasso;

import android.graphics.Bitmap;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes19.dex */
public abstract class Action<T> {
    public boolean cancelled;
    public final String key;
    public final int memoryPolicy;
    public final boolean noFade;
    public final Picasso picasso;
    public final Request request;
    public final Action tag;
    public final RequestWeakReference target;
    public boolean willReplay;

    public static class RequestWeakReference<M> extends WeakReference<M> {
        public final Action action;

        public RequestWeakReference(Action action, M m2, ReferenceQueue<? super M> referenceQueue) {
            super(m2, referenceQueue);
            this.action = action;
        }
    }

    public Action(Picasso picasso, Object obj, Request request, int i2, String str, boolean z2) {
        this.picasso = picasso;
        this.request = request;
        this.target = obj == null ? null : new RequestWeakReference(this, obj, picasso.referenceQueue);
        this.memoryPolicy = i2;
        this.noFade = z2;
        this.key = str;
        this.tag = this;
    }

    public void cancel() {
        this.cancelled = true;
    }

    public abstract void complete(Bitmap bitmap, Picasso.LoadedFrom loadedFrom);

    public abstract void error();

    public final T getTarget() {
        RequestWeakReference requestWeakReference = this.target;
        if (requestWeakReference == null) {
            return null;
        }
        return (T) requestWeakReference.get();
    }
}
