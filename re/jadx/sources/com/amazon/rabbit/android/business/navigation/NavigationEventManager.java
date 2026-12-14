package com.amazon.rabbit.android.business.navigation;

import io.reactivex.rxjava3.core.Observable;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationEventManager.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007H&¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/navigation/NavigationEventManager;", "", "observeNavigationEvents", "Lio/reactivex/rxjava3/core/Observable;", "Lcom/amazon/rabbit/android/business/navigation/NavigationEvent;", "source", "", "Lcom/amazon/rabbit/android/business/navigation/Source;", "([Lcom/amazon/rabbit/android/business/navigation/Source;)Lio/reactivex/rxjava3/core/Observable;", "notify", "", "event", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NavigationEventManager {
    void notify(NavigationEvent event);

    Observable<NavigationEvent> observeNavigationEvents(Source... source);
}
