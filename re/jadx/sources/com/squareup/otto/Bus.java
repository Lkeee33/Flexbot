package com.squareup.otto;

import a.G$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes19.dex */
public class Bus {
    public static final String DEFAULT_IDENTIFIER = "default";
    private final ThreadEnforcer enforcer;
    private final ThreadLocal<ConcurrentLinkedQueue<EventWithHandler>> eventsToDispatch;
    private final Map<Class<?>, Set<Class<?>>> flattenHierarchyCache;
    private final HandlerFinder handlerFinder;
    private final ConcurrentMap<Class<?>, Set<EventHandler>> handlersByType;
    private final String identifier;
    private final ThreadLocal<Boolean> isDispatching;
    private final ConcurrentMap<Class<?>, EventProducer> producersByType;

    /* JADX INFO: renamed from: com.squareup.otto.Bus$1, reason: invalid class name */
    public class AnonymousClass1 extends ThreadLocal<ConcurrentLinkedQueue<EventWithHandler>> {
        @Override // java.lang.ThreadLocal
        public final ConcurrentLinkedQueue<EventWithHandler> initialValue() {
            return new ConcurrentLinkedQueue<>();
        }
    }

    /* JADX INFO: renamed from: com.squareup.otto.Bus$2, reason: invalid class name */
    public class AnonymousClass2 extends ThreadLocal<Boolean> {
        @Override // java.lang.ThreadLocal
        public final /* bridge */ /* synthetic */ Boolean initialValue() {
            return Boolean.FALSE;
        }
    }

    public static class EventWithHandler {
        public final Object event;
        public final EventHandler handler;

        public EventWithHandler(Object obj, EventHandler eventHandler) {
            this.event = obj;
            this.handler = eventHandler;
        }
    }

    public Bus() {
        this("default");
    }

    public Bus(ThreadEnforcer threadEnforcer) {
        this(threadEnforcer, "default");
    }

    public Bus(ThreadEnforcer threadEnforcer, String str) {
        this(threadEnforcer, str, HandlerFinder.ANNOTATED);
    }

    public Bus(ThreadEnforcer threadEnforcer, String str, HandlerFinder handlerFinder) {
        this.handlersByType = new ConcurrentHashMap();
        this.producersByType = new ConcurrentHashMap();
        this.eventsToDispatch = new AnonymousClass1();
        this.isDispatching = new AnonymousClass2();
        this.flattenHierarchyCache = new HashMap();
        this.enforcer = threadEnforcer;
        this.identifier = str;
        this.handlerFinder = handlerFinder;
    }

    public Bus(String str) {
        this(ThreadEnforcer.MAIN, str);
    }

    private void dispatchProducerResultToHandler(EventHandler eventHandler, EventProducer eventProducer) {
        try {
            eventProducer.getClass();
            try {
                Object objInvoke = eventProducer.method.invoke(eventProducer.target, null);
                if (objInvoke == null) {
                    return;
                }
                try {
                    eventHandler.handleEvent(objInvoke);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Could not dispatch event " + objInvoke.getClass().toString() + " from " + eventProducer + " to handler " + eventHandler, e2);
                }
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            } catch (InvocationTargetException e4) {
                if (!(e4.getCause() instanceof Error)) {
                    throw e4;
                }
                throw ((Error) e4.getCause());
            }
        } catch (InvocationTargetException e5) {
            throw new RuntimeException("Producer " + eventProducer + " threw an exception.", e5);
        }
    }

    private Set<Class<?>> getClassesFor(Class<?> cls) {
        LinkedList linkedList = new LinkedList();
        HashSet hashSet = new HashSet();
        linkedList.add(cls);
        while (!linkedList.isEmpty()) {
            Class cls2 = (Class) linkedList.remove(0);
            hashSet.add(cls2);
            Class superclass = cls2.getSuperclass();
            if (superclass != null) {
                linkedList.add(superclass);
            }
        }
        return hashSet;
    }

    public void dispatch(Object obj, EventHandler eventHandler) {
        try {
            eventHandler.handleEvent(obj);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException("Could not dispatch event: " + obj.getClass() + " to handler " + eventHandler, e2);
        }
    }

    public void dispatchQueuedEvents() {
        if (this.isDispatching.get().booleanValue()) {
            return;
        }
        this.isDispatching.set(Boolean.TRUE);
        while (true) {
            try {
                EventWithHandler eventWithHandlerPoll = this.eventsToDispatch.get().poll();
                if (eventWithHandlerPoll == null) {
                    this.isDispatching.set(Boolean.FALSE);
                    return;
                }
                dispatch(eventWithHandlerPoll.event, eventWithHandlerPoll.handler);
            } catch (Throwable th) {
                this.isDispatching.set(Boolean.FALSE);
                throw th;
            }
        }
    }

    public void enqueueEvent(Object obj, EventHandler eventHandler) {
        this.eventsToDispatch.get().offer(new EventWithHandler(obj, eventHandler));
    }

    public Set<Class<?>> flattenHierarchy(Class<?> cls) {
        Set<Class<?>> set = this.flattenHierarchyCache.get(cls);
        if (set != null) {
            return set;
        }
        Set<Class<?>> classesFor = getClassesFor(cls);
        this.flattenHierarchyCache.put(cls, classesFor);
        return classesFor;
    }

    public Set<EventHandler> getHandlersForEventType(Class<?> cls) {
        return this.handlersByType.get(cls);
    }

    public EventProducer getProducerForEventType(Class<?> cls) {
        return this.producersByType.get(cls);
    }

    public void post(Object obj) {
        this.enforcer.enforce(this);
        Iterator<Class<?>> it = flattenHierarchy(obj.getClass()).iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            Set<EventHandler> handlersForEventType = getHandlersForEventType(it.next());
            if (handlersForEventType != null && !handlersForEventType.isEmpty()) {
                Iterator<EventHandler> it2 = handlersForEventType.iterator();
                while (it2.hasNext()) {
                    enqueueEvent(obj, it2.next());
                }
                z2 = true;
            }
        }
        if (!z2 && !(obj instanceof DeadEvent)) {
            post(new DeadEvent(this, obj));
        }
        dispatchQueuedEvents();
    }

    public void register(Object obj) {
        Set<EventHandler> handlersForEventType;
        Set<EventHandler> setPutIfAbsent;
        this.enforcer.enforce(this);
        ((HandlerFinder.AnonymousClass1) this.handlerFinder).getClass();
        Map<Class<?>, EventProducer> mapFindAllProducers = AnnotatedHandlerFinder.findAllProducers(obj);
        for (Class<?> cls : mapFindAllProducers.keySet()) {
            EventProducer eventProducer = mapFindAllProducers.get(cls);
            if (this.producersByType.putIfAbsent(cls, eventProducer) != null) {
                throw new IllegalArgumentException(MetricSchema$$ExternalSyntheticOutline3.m(cls, "Producer method for type ", " already registered."));
            }
            Set<EventHandler> set = this.handlersByType.get(cls);
            if (set != null && !set.isEmpty()) {
                Iterator<EventHandler> it = set.iterator();
                while (it.hasNext()) {
                    dispatchProducerResultToHandler(it.next(), eventProducer);
                }
            }
        }
        ((HandlerFinder.AnonymousClass1) this.handlerFinder).getClass();
        Map<Class<?>, Set<EventHandler>> mapFindAllSubscribers = AnnotatedHandlerFinder.findAllSubscribers(obj);
        for (Class<?> cls2 : mapFindAllSubscribers.keySet()) {
            Set<EventHandler> copyOnWriteArraySet = this.handlersByType.get(cls2);
            if (copyOnWriteArraySet == null && (setPutIfAbsent = this.handlersByType.putIfAbsent(cls2, (copyOnWriteArraySet = new CopyOnWriteArraySet<>()))) != null) {
                copyOnWriteArraySet = setPutIfAbsent;
            }
            copyOnWriteArraySet.addAll(mapFindAllSubscribers.get(cls2));
        }
        for (Map.Entry<Class<?>, Set<EventHandler>> entry : mapFindAllSubscribers.entrySet()) {
            Class<?> key = entry.getKey();
            EventProducer eventProducer2 = this.producersByType.get(key);
            if (eventProducer2 != null && (handlersForEventType = getHandlersForEventType(key)) != null) {
                for (EventHandler eventHandler : entry.getValue()) {
                    if (handlersForEventType.contains(eventHandler)) {
                        dispatchProducerResultToHandler(eventHandler, eventProducer2);
                    }
                }
            }
        }
    }

    public String toString() {
        return G$$ExternalSyntheticOutline0.m(new StringBuilder("[Bus \""), this.identifier, "\"]");
    }

    public void unregister(Object obj) {
        this.enforcer.enforce(this);
        ((HandlerFinder.AnonymousClass1) this.handlerFinder).getClass();
        for (Map.Entry<Class<?>, EventProducer> entry : AnnotatedHandlerFinder.findAllProducers(obj).entrySet()) {
            Class<?> key = entry.getKey();
            EventProducer producerForEventType = getProducerForEventType(key);
            EventProducer value = entry.getValue();
            if (value == null || !value.equals(producerForEventType)) {
                throw new IllegalArgumentException("Missing event producer for an annotated method. Is " + obj.getClass() + " registered?");
            }
            this.producersByType.remove(key);
        }
        ((HandlerFinder.AnonymousClass1) this.handlerFinder).getClass();
        for (Map.Entry<Class<?>, Set<EventHandler>> entry2 : AnnotatedHandlerFinder.findAllSubscribers(obj).entrySet()) {
            Set<EventHandler> handlersForEventType = getHandlersForEventType(entry2.getKey());
            Set<EventHandler> value2 = entry2.getValue();
            if (handlersForEventType == null || !handlersForEventType.removeAll(value2)) {
                throw new IllegalArgumentException("Missing event handler for an annotated method. Is " + obj.getClass() + " registered?");
            }
        }
    }
}
