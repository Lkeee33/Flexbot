package com.amazon.android.dagger;

import dagger.ObjectGraph;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class DaggerAndroid {
    private static final CountDownLatch DAGGER_OBJECT_GRAPH_LATCH = new CountDownLatch(1);
    private static volatile ObjectGraph graph = null;

    private DaggerAndroid() {
    }

    public static void awaitGraphCreation() throws InterruptedException {
        DAGGER_OBJECT_GRAPH_LATCH.await();
    }

    public static synchronized ObjectGraph createGraph(Object... objArr) {
        graph = ObjectGraph.create(objArr);
        graph.injectStatics();
        DAGGER_OBJECT_GRAPH_LATCH.countDown();
        return graph;
    }

    public static synchronized ObjectGraph getGraph() {
        try {
            if (graph == null) {
                graph = createGraph(new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
        return graph;
    }

    public static synchronized void inject(Object obj) {
        getGraph().inject(obj);
    }

    public static void setGraph(ObjectGraph objectGraph) {
        graph = objectGraph;
    }
}
