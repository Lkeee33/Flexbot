package com.amazon.rabbit.activityhub.challenges.model;

import com.amazon.rabbit.activityhub.objectives.ObjectiveProgress;
import com.amazon.rabbit.activityhub.objectives.ObjectiveType;
import java.time.ZonedDateTime;
import kotlin.Metadata;

/* JADX INFO: compiled from: Challenge.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/challenges/model/Challenge;", "", "id", "", "getId", "()Ljava/lang/String;", "objectiveType", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "getObjectiveType", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveType;", "lastUpdatedDateTime", "Ljava/time/ZonedDateTime;", "getLastUpdatedDateTime", "()Ljava/time/ZonedDateTime;", "progress", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;", "getProgress", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Challenge {
    String getId();

    ZonedDateTime getLastUpdatedDateTime();

    ObjectiveType getObjectiveType();

    ObjectiveProgress getProgress();
}
