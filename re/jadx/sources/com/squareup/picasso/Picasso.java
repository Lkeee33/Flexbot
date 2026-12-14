package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import qrcode.color.Colors;

/* JADX INFO: loaded from: classes19.dex */
public final class Picasso {
    static final String TAG = "Picasso";
    public final Cache cache;
    public final Context context;
    public final Dispatcher dispatcher;
    public final ReferenceQueue<Object> referenceQueue;
    public final List<RequestHandler> requestHandlers;
    public final RequestTransformer requestTransformer;
    public final Stats stats;
    public final WeakHashMap targetToAction;
    public final WeakHashMap targetToDeferredRequestCreator;
    static final Handler HANDLER = new AnonymousClass1(Looper.getMainLooper());
    static volatile Picasso singleton = null;

    /* JADX INFO: renamed from: com.squareup.picasso.Picasso$1, reason: invalid class name */
    public static class AnonymousClass1 extends Handler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 3) {
                Action action = (Action) message.obj;
                action.picasso.getClass();
                action.picasso.cancelExistingRequest(action.getTarget());
                return;
            }
            if (i2 != 8) {
                if (i2 != 13) {
                    throw new AssertionError("Unknown handler message received: " + message.what);
                }
                List list = (List) message.obj;
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Action action2 = (Action) list.get(i3);
                    Picasso picasso = action2.picasso;
                    picasso.getClass();
                    Bitmap bitmapQuickMemoryCacheCheck = MemoryPolicy.shouldReadFromMemoryCache(action2.memoryPolicy) ? picasso.quickMemoryCacheCheck(action2.key) : null;
                    if (bitmapQuickMemoryCacheCheck != null) {
                        picasso.deliverAction(bitmapQuickMemoryCacheCheck, LoadedFrom.MEMORY, action2);
                    } else {
                        picasso.enqueueAndSubmit(action2);
                    }
                }
                return;
            }
            List list2 = (List) message.obj;
            int size2 = list2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                BitmapHunter bitmapHunter = (BitmapHunter) list2.get(i4);
                Picasso picasso2 = bitmapHunter.picasso;
                picasso2.getClass();
                Action action3 = bitmapHunter.action;
                ArrayList arrayList = bitmapHunter.actions;
                boolean z2 = (arrayList == null || arrayList.isEmpty()) ? false : true;
                if (action3 != null || z2) {
                    Uri uri = bitmapHunter.data.uri;
                    Bitmap bitmap = bitmapHunter.result;
                    LoadedFrom loadedFrom = bitmapHunter.loadedFrom;
                    if (action3 != null) {
                        picasso2.deliverAction(bitmap, loadedFrom, action3);
                    }
                    if (z2) {
                        int size3 = arrayList.size();
                        for (int i5 = 0; i5 < size3; i5++) {
                            picasso2.deliverAction(bitmap, loadedFrom, (Action) arrayList.get(i5));
                        }
                    }
                }
            }
        }
    }

    public static class Builder {
        public Cache cache;
        public final Context context;
        public Downloader downloader;
        public ArrayList requestHandlers;
        public PicassoExecutorService service;
        public RequestTransformer transformer;

        public Builder(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.context = context.getApplicationContext();
        }

        public final Picasso build() {
            Downloader downloader = this.downloader;
            Context context = this.context;
            if (downloader == null) {
                this.downloader = Utils.createDefaultDownloader(context);
            }
            if (this.cache == null) {
                this.cache = new LruCache(context);
            }
            if (this.service == null) {
                this.service = new PicassoExecutorService();
            }
            if (this.transformer == null) {
                this.transformer = RequestTransformer.IDENTITY;
            }
            Stats stats = new Stats(this.cache);
            return new Picasso(context, new Dispatcher(context, this.service, Picasso.HANDLER, this.downloader, this.cache, stats), this.cache, this.transformer, this.requestHandlers, stats);
        }
    }

    public static class CleanupThread extends Thread {
        public final Handler handler;
        public final ReferenceQueue<Object> referenceQueue;

        public CleanupThread(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.referenceQueue = referenceQueue;
            this.handler = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Handler handler = this.handler;
            Process.setThreadPriority(10);
            while (true) {
                try {
                    Action.RequestWeakReference requestWeakReference = (Action.RequestWeakReference) this.referenceQueue.remove(1000L);
                    Message messageObtainMessage = handler.obtainMessage();
                    if (requestWeakReference != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = requestWeakReference.action;
                        handler.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e2) {
                    handler.post(new Runnable() { // from class: com.squareup.picasso.Picasso.CleanupThread.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            throw new RuntimeException(e2);
                        }
                    });
                    return;
                }
            }
        }
    }

    public enum LoadedFrom {
        MEMORY(Colors.LIME),
        DISK(Colors.BLUE),
        NETWORK(-65536);

        final int debugColor;

        LoadedFrom(int i2) {
            this.debugColor = i2;
        }
    }

    public enum Priority {
        LOW,
        NORMAL,
        HIGH
    }

    public interface RequestTransformer {
        public static final RequestTransformer IDENTITY = new RequestTransformer() { // from class: com.squareup.picasso.Picasso.RequestTransformer.1
        };
    }

    public Picasso(Context context, Dispatcher dispatcher, Cache cache, RequestTransformer requestTransformer, ArrayList arrayList, Stats stats) {
        this.context = context;
        this.dispatcher = dispatcher;
        this.cache = cache;
        this.requestTransformer = requestTransformer;
        ArrayList arrayList2 = new ArrayList((arrayList != null ? arrayList.size() : 0) + 7);
        arrayList2.add(new ResourceRequestHandler(context));
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        arrayList2.add(new ContactsPhotoRequestHandler(context));
        arrayList2.add(new MediaStoreRequestHandler(context));
        arrayList2.add(new ContentStreamRequestHandler(context));
        arrayList2.add(new AssetRequestHandler(context));
        arrayList2.add(new FileRequestHandler(context));
        arrayList2.add(new NetworkRequestHandler(dispatcher.downloader, stats));
        this.requestHandlers = Collections.unmodifiableList(arrayList2);
        this.stats = stats;
        this.targetToAction = new WeakHashMap();
        this.targetToDeferredRequestCreator = new WeakHashMap();
        ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
        this.referenceQueue = referenceQueue;
        new CleanupThread(referenceQueue, HANDLER).start();
    }

    public static void setSingletonInstance(Picasso picasso) {
        synchronized (Picasso.class) {
            try {
                if (singleton != null) {
                    throw new IllegalStateException("Singleton instance already exists.");
                }
                singleton = picasso;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Picasso with(Context context) {
        if (singleton == null) {
            synchronized (Picasso.class) {
                try {
                    if (singleton == null) {
                        if (context == null) {
                            throw new IllegalArgumentException("Context must not be null.");
                        }
                        Context applicationContext = context.getApplicationContext();
                        Downloader downloaderCreateDefaultDownloader = Utils.createDefaultDownloader(applicationContext);
                        LruCache lruCache = new LruCache(applicationContext);
                        PicassoExecutorService picassoExecutorService = new PicassoExecutorService();
                        RequestTransformer requestTransformer = RequestTransformer.IDENTITY;
                        Stats stats = new Stats(lruCache);
                        singleton = new Picasso(applicationContext, new Dispatcher(applicationContext, picassoExecutorService, HANDLER, downloaderCreateDefaultDownloader, lruCache, stats), lruCache, requestTransformer, null, stats);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return singleton;
    }

    public final void cancelExistingRequest(Object obj) {
        Utils.checkMain();
        Action action = (Action) this.targetToAction.remove(obj);
        if (action != null) {
            action.cancel();
            Dispatcher.DispatcherHandler dispatcherHandler = this.dispatcher.handler;
            dispatcherHandler.sendMessage(dispatcherHandler.obtainMessage(2, action));
        }
        if (obj instanceof ImageView) {
            if (((DeferredRequestCreator) this.targetToDeferredRequestCreator.remove((ImageView) obj)) != null) {
                throw null;
            }
        }
    }

    public final void deliverAction(Bitmap bitmap, LoadedFrom loadedFrom, Action action) {
        if (action.cancelled) {
            return;
        }
        if (!action.willReplay) {
            this.targetToAction.remove(action.getTarget());
        }
        if (bitmap == null) {
            action.error();
        } else {
            if (loadedFrom == null) {
                throw new AssertionError("LoadedFrom cannot be null.");
            }
            action.complete(bitmap, loadedFrom);
        }
    }

    public final void enqueueAndSubmit(Action action) {
        Object target = action.getTarget();
        if (target != null) {
            WeakHashMap weakHashMap = this.targetToAction;
            if (weakHashMap.get(target) != action) {
                cancelExistingRequest(target);
                weakHashMap.put(target, action);
            }
        }
        Dispatcher.DispatcherHandler dispatcherHandler = this.dispatcher.handler;
        dispatcherHandler.sendMessage(dispatcherHandler.obtainMessage(1, action));
    }

    public final RequestCreator load(String str) {
        if (str == null) {
            return new RequestCreator(this, null, 0);
        }
        if (str.trim().length() != 0) {
            return new RequestCreator(this, Uri.parse(str), 0);
        }
        throw new IllegalArgumentException("Path must not be empty.");
    }

    public final Bitmap quickMemoryCacheCheck(String str) {
        Bitmap bitmap = this.cache.get(str);
        Stats stats = this.stats;
        if (bitmap != null) {
            stats.handler.sendEmptyMessage(0);
            return bitmap;
        }
        stats.handler.sendEmptyMessage(1);
        return bitmap;
    }
}
