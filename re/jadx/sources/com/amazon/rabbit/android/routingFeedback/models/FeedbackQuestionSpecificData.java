package com.amazon.rabbit.android.routingFeedback.models;

import com.amazon.rabbit.android.routingFeedback.models.routing.RoutingLocation;
import kotlin.Metadata;

/* JADX INFO: compiled from: FeedbackDataModels.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/models/FeedbackQuestionSpecificData;", "", "driverLocation", "Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;", "getDriverLocation", "()Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;", "setDriverLocation", "(Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;)V", "timestampForUserClick", "", "getTimestampForUserClick", "()Ljava/lang/String;", "setTimestampForUserClick", "(Ljava/lang/String;)V", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeedbackQuestionSpecificData {
    RoutingLocation getDriverLocation();

    String getTimestampForUserClick();

    void setDriverLocation(RoutingLocation routingLocation);

    void setTimestampForUserClick(String str);
}
