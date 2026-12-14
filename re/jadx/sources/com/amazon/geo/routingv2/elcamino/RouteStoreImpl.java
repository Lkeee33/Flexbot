package com.amazon.geo.routingv2.elcamino;

import com.amazon.geo.client.navigation.FeedbackProvider;
import com.amazon.geo.client.navigation.RouteFeedbackData;
import com.amazon.geo.client.navigation.StoredRoute;
import com.amazon.geo.routingv2.util.AmazonRoutingModule;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteStoreImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0016J*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/RouteStoreImpl;", "Lcom/amazon/geo/routingv2/elcamino/RouteStore;", "feedbackProvider", "Lcom/amazon/geo/client/navigation/FeedbackProvider;", "<init>", "(Lcom/amazon/geo/client/navigation/FeedbackProvider;)V", "getPreviousRoutes", "Ljava/util/ArrayList;", "Lcom/amazon/geo/client/navigation/StoredRoute;", "Lkotlin/collections/ArrayList;", "storeAddress", "", "p0", "", "p1", "p2", "", "p3", "getRouteForAddressId", "convertRouteFeedbackDataToStoredRoute", "data", "Lcom/amazon/geo/client/navigation/RouteFeedbackData;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteStoreImpl extends RouteStore {
    private final FeedbackProvider feedbackProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public RouteStoreImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public RouteStoreImpl(FeedbackProvider feedbackProvider) {
        this.feedbackProvider = feedbackProvider;
    }

    public /* synthetic */ RouteStoreImpl(FeedbackProvider feedbackProvider, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? FeedbackProvider.createProvider(AmazonRoutingModule.INSTANCE.getElCaminoContextHolder().getElCaminoContext()) : feedbackProvider);
    }

    private final StoredRoute convertRouteFeedbackDataToStoredRoute(RouteFeedbackData data) {
        return new StoredRoute(data.getTimestamp(), data.getRouteId(), data.getSubRouteId(), data.getRequestId(), data.getLatitude(), data.getLongitude(), data.getAddress(), data.getAddressId());
    }

    @Override // com.amazon.geo.client.navigation.RouteStore
    public ArrayList<StoredRoute> getPreviousRoutes() {
        FeedbackProvider feedbackProvider = this.feedbackProvider;
        if (feedbackProvider == null) {
            return new ArrayList<>();
        }
        ArrayList<RouteFeedbackData> previousRoutes = feedbackProvider.getPreviousRoutes();
        Intrinsics.checkNotNullExpressionValue(previousRoutes, "getPreviousRoutes(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(previousRoutes, 10));
        for (RouteFeedbackData routeFeedbackData : previousRoutes) {
            Intrinsics.checkNotNull(routeFeedbackData);
            arrayList.add(convertRouteFeedbackDataToStoredRoute(routeFeedbackData));
        }
        return new ArrayList<>(arrayList);
    }

    @Override // com.amazon.geo.client.navigation.RouteStore
    public StoredRoute getRouteForAddressId(String p0) {
        ArrayList<RouteFeedbackData> previousRoutes;
        Object next;
        Intrinsics.checkNotNullParameter(p0, "p0");
        FeedbackProvider feedbackProvider = this.feedbackProvider;
        if (feedbackProvider != null && (previousRoutes = feedbackProvider.getPreviousRoutes()) != null) {
            Iterator<T> it = previousRoutes.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((RouteFeedbackData) next).getAddressId(), p0));
            RouteFeedbackData routeFeedbackData = (RouteFeedbackData) next;
            if (routeFeedbackData != null) {
                return convertRouteFeedbackDataToStoredRoute(routeFeedbackData);
            }
        }
        return null;
    }

    @Override // com.amazon.geo.client.navigation.RouteStore
    public void storeAddress(String p0, String p1, double p2, double p3) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        FeedbackProvider feedbackProvider = this.feedbackProvider;
        if (feedbackProvider != null) {
            feedbackProvider.storeAddress(p0, p1, p2, p3);
        }
    }
}
