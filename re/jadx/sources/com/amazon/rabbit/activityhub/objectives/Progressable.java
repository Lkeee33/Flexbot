package com.amazon.rabbit.activityhub.objectives;

import kotlin.Metadata;

/* JADX INFO: compiled from: Progressable.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/objectives/Progressable;", "Lcom/amazon/rabbit/activityhub/objectives/Completable;", "progress", "Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;", "getProgress", "()Lcom/amazon/rabbit/activityhub/objectives/ObjectiveProgress;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Progressable extends Completable {
    ObjectiveProgress getProgress();
}
