package com.amazon.maps.engagement.model;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationStrategy.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/engagement/model/NavigationStrategy;", "", "determineNextDestination", "Lcom/amazon/maps/engagement/model/SheetNavigation;", "responses", "", "Lcom/amazon/maps/engagement/model/FeedbackResponse;", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NavigationStrategy {
    SheetNavigation determineNextDestination(List<FeedbackResponse> responses);
}
