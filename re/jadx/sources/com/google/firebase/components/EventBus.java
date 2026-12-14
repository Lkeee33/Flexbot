package com.google.firebase.components;

import androidx.annotation.GuardedBy;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import com.google.firebase.messaging.FirebaseMessaging$AutoInit$$ExternalSyntheticLambda0;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes14.dex */
public final class EventBus implements Subscriber, Publisher {
    public final Executor defaultExecutor;

    @GuardedBy("this")
    public final HashMap handlerMap = new HashMap();

    @GuardedBy("this")
    public ArrayDeque pendingEvents = new ArrayDeque();

    public EventBus(Executor executor) {
        this.defaultExecutor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$publish$0(Map.Entry entry, Event event) {
        ((EventHandler) entry.getKey()).handle();
    }

    @Override // com.google.firebase.events.Subscriber
    public final void subscribe(FirebaseMessaging$AutoInit$$ExternalSyntheticLambda0 firebaseMessaging$AutoInit$$ExternalSyntheticLambda0) {
        Executor executor = this.defaultExecutor;
        synchronized (this) {
            try {
                Preconditions.checkNotNull(DataCollectionDefaultChange.class);
                Preconditions.checkNotNull(firebaseMessaging$AutoInit$$ExternalSyntheticLambda0);
                Preconditions.checkNotNull(executor);
                if (!this.handlerMap.containsKey(DataCollectionDefaultChange.class)) {
                    this.handlerMap.put(DataCollectionDefaultChange.class, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.handlerMap.get(DataCollectionDefaultChange.class)).put(firebaseMessaging$AutoInit$$ExternalSyntheticLambda0, executor);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
