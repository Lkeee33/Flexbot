package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.TransportImpl;
import com.google.android.datatransport.runtime.TransportImpl$$ExternalSyntheticLambda0;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.datatransport.runtime.backends.BackendRegistry;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultScheduler implements Scheduler {
    private static final Logger LOGGER = Logger.getLogger(TransportRuntime.class.getName());
    public final BackendRegistry backendRegistry;
    public final EventStore eventStore;
    public final Executor executor;
    public final SynchronizationGuard guard;
    public final WorkScheduler workScheduler;

    public static void $r8$lambda$e6JsNcl7eJ_uvseaJMOS9AGgb2A(final DefaultScheduler defaultScheduler, final TransportContext transportContext, TransportImpl$$ExternalSyntheticLambda0 transportImpl$$ExternalSyntheticLambda0, EventInternal eventInternal) {
        try {
            TransportBackend transportBackend = defaultScheduler.backendRegistry.get(transportContext.getBackendName());
            if (transportBackend != null) {
                final EventInternal eventInternalDecorate = transportBackend.decorate(eventInternal);
                defaultScheduler.guard.runCriticalSection(new SynchronizationGuard.CriticalSection() { // from class: com.google.android.datatransport.runtime.scheduling.DefaultScheduler$$ExternalSyntheticLambda1
                    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
                    public final Object execute() {
                        EventInternal eventInternal2 = eventInternalDecorate;
                        DefaultScheduler defaultScheduler2 = this.f$0;
                        EventStore eventStore = defaultScheduler2.eventStore;
                        TransportContext transportContext2 = transportContext;
                        eventStore.persist(transportContext2, eventInternal2);
                        defaultScheduler2.workScheduler.schedule(transportContext2, 1);
                        return null;
                    }
                });
                TransportImpl.lambda$send$0(null);
                return;
            }
            String str = "Transport backend '" + transportContext.getBackendName() + "' is not registered";
            LOGGER.warning(str);
            TransportImpl.lambda$send$0(new IllegalArgumentException(str));
        } catch (Exception e2) {
            LOGGER.warning("Error scheduling event " + e2.getMessage());
            TransportImpl.lambda$send$0(e2);
        }
    }

    @Inject
    public DefaultScheduler(Executor executor, BackendRegistry backendRegistry, WorkScheduler workScheduler, EventStore eventStore, SynchronizationGuard synchronizationGuard) {
        this.executor = executor;
        this.backendRegistry = backendRegistry;
        this.workScheduler = workScheduler;
        this.eventStore = eventStore;
        this.guard = synchronizationGuard;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.Scheduler
    public final void schedule(final TransportContext transportContext, final EventInternal eventInternal, final TransportImpl$$ExternalSyntheticLambda0 transportImpl$$ExternalSyntheticLambda0) {
        this.executor.execute(new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.DefaultScheduler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DefaultScheduler.$r8$lambda$e6JsNcl7eJ_uvseaJMOS9AGgb2A(this.f$0, transportContext, transportImpl$$ExternalSyntheticLambda0, eventInternal);
            }
        });
    }
}
