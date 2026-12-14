package com.amazon.rabbit.activityhub.resources;

import com.amazon.rabbit.activityhub.achievements.model.BadgeFromJson;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: BadgesService.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/activityhub/resources/BadgesService;", "Lcom/amazon/rabbit/activityhub/resources/DataSetter;", "", "Lcom/amazon/rabbit/activityhub/achievements/model/BadgeFromJson;", "getAllBadges", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BadgesService extends DataSetter<List<? extends BadgeFromJson>> {
    List<BadgeFromJson> getAllBadges();
}
