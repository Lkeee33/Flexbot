package com.amazon.rabbit.android.data.routeinjection;

import androidx.annotation.WorkerThread;
import com.amazon.rabbit.itinerarycontract.WorkflowConstruct;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: RouteInjectionDataManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H'J\b\u0010\u0007\u001a\u00020\bH'J\n\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\n\u001a\u00020\bH&J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\bH'J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011H'¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/routeinjection/RouteInjectionDataManager;", "", "compareRouteInjectionWorkflowConstructs", "", "oldRouteInjectionWorkflowConstruct", "Lcom/amazon/rabbit/itinerarycontract/WorkflowConstruct;", "newRouteInjectionWorkflowConstruct", "isRouteInjectionPlanned", "", "getCachedRouteInjectionWorkflowConstruct", "isRouteInjectionPlannedCached", "getCachedInjectionWindowStartMillis", "", "()Ljava/lang/Long;", "readAndCacheWorkflowConstructForRouteInjection", "isBeforeItineraryRefresh", "getNextInjectionWindow", "Lkotlin/Pair;", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteInjectionDataManager {

    /* JADX INFO: compiled from: RouteInjectionDataManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Long getCachedInjectionWindowStartMillis(RouteInjectionDataManager routeInjectionDataManager) {
            return RouteInjectionDataManager.super.getCachedInjectionWindowStartMillis();
        }
    }

    @WorkerThread
    void compareRouteInjectionWorkflowConstructs(WorkflowConstruct oldRouteInjectionWorkflowConstruct, WorkflowConstruct newRouteInjectionWorkflowConstruct);

    default Long getCachedInjectionWindowStartMillis() {
        return null;
    }

    WorkflowConstruct getCachedRouteInjectionWorkflowConstruct();

    @WorkerThread
    Pair<String, String> getNextInjectionWindow();

    @WorkerThread
    boolean isRouteInjectionPlanned();

    boolean isRouteInjectionPlannedCached();

    @WorkerThread
    WorkflowConstruct readAndCacheWorkflowConstructForRouteInjection(boolean isBeforeItineraryRefresh);
}
