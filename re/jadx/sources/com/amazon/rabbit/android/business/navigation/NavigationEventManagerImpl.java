package com.amazon.rabbit.android.business.navigation;

import androidx.compose.runtime.internal.StabilityInferred;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.functions.Predicate;
import io.reactivex.rxjava3.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationEventManagerImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\"\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0016R!\u0010\u0004\u001a\u0015\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u00060\u0005¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/business/navigation/NavigationEventManagerImpl;", "Lcom/amazon/rabbit/android/business/navigation/NavigationEventManager;", "<init>", "()V", "navigationSubject", "Lio/reactivex/rxjava3/subjects/PublishSubject;", "Lcom/amazon/rabbit/android/business/navigation/NavigationEvent;", "kotlin.jvm.PlatformType", "Lio/reactivex/rxjava3/annotations/NonNull;", "observeNavigationEvents", "Lio/reactivex/rxjava3/core/Observable;", "source", "", "Lcom/amazon/rabbit/android/business/navigation/Source;", "([Lcom/amazon/rabbit/android/business/navigation/Source;)Lio/reactivex/rxjava3/core/Observable;", "notify", "", "event", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationEventManagerImpl implements NavigationEventManager {
    public static final int $stable = 8;
    private final PublishSubject<NavigationEvent> navigationSubject;

    public NavigationEventManagerImpl() {
        PublishSubject<NavigationEvent> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.navigationSubject = publishSubjectCreate;
    }

    @Override // com.amazon.rabbit.android.business.navigation.NavigationEventManager
    public void notify(NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.navigationSubject.onNext(event);
    }

    @Override // com.amazon.rabbit.android.business.navigation.NavigationEventManager
    public Observable<NavigationEvent> observeNavigationEvents(final Source... source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Observable<NavigationEvent> observableFilter = this.navigationSubject.filter(new Predicate() { // from class: com.amazon.rabbit.android.business.navigation.NavigationEventManagerImpl.observeNavigationEvents.1
            @Override // io.reactivex.rxjava3.functions.Predicate
            public final boolean test(NavigationEvent navigationEvent) {
                return ArraysKt___ArraysKt.contains(source, navigationEvent.getSource());
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }
}
