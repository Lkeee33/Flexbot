package com.amazon.rabbit.activityhub.achievements.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.network.ImageSections;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverAchievementContent.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0004J\u001d\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0004HÖ\u0081\u0004R%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/activityhub/achievements/model/DriverAchievementContent;", "", ImageSections.ACHIEVEMENTS, "", "", "", "Lcom/amazon/rabbit/activityhub/achievements/model/Achievement;", "lastUpdatedTimestamp", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "getAchievements", "()Ljava/util/Map;", "getLastUpdatedTimestamp", "()Ljava/lang/String;", "achievementsList", "getAchievementsList", "()Ljava/util/List;", "getAchievement", "id", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverAchievementContent {
    public static final int $stable = 8;
    private final Map<String, List<Achievement>> achievements;
    private final String lastUpdatedTimestamp;

    /* JADX WARN: Multi-variable type inference failed */
    public DriverAchievementContent(Map<String, ? extends List<Achievement>> map, String lastUpdatedTimestamp) {
        Intrinsics.checkNotNullParameter(lastUpdatedTimestamp, "lastUpdatedTimestamp");
        this.achievements = map;
        this.lastUpdatedTimestamp = lastUpdatedTimestamp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DriverAchievementContent copy$default(DriverAchievementContent driverAchievementContent, Map map, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = driverAchievementContent.achievements;
        }
        if ((i2 & 2) != 0) {
            str = driverAchievementContent.lastUpdatedTimestamp;
        }
        return driverAchievementContent.copy(map, str);
    }

    private final List<Achievement> getAchievementsList() {
        Collection<List<Achievement>> collectionValues;
        List<Achievement> listFlatten;
        Map<String, List<Achievement>> map = this.achievements;
        return (map == null || (collectionValues = map.values()) == null || (listFlatten = CollectionsKt__IterablesKt.flatten(collectionValues)) == null) ? CollectionsKt__CollectionsKt.emptyList() : listFlatten;
    }

    public final Map<String, List<Achievement>> component1() {
        return this.achievements;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public final DriverAchievementContent copy(Map<String, ? extends List<Achievement>> achievements, String lastUpdatedTimestamp) {
        Intrinsics.checkNotNullParameter(lastUpdatedTimestamp, "lastUpdatedTimestamp");
        return new DriverAchievementContent(achievements, lastUpdatedTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverAchievementContent)) {
            return false;
        }
        DriverAchievementContent driverAchievementContent = (DriverAchievementContent) other;
        return Intrinsics.areEqual(this.achievements, driverAchievementContent.achievements) && Intrinsics.areEqual(this.lastUpdatedTimestamp, driverAchievementContent.lastUpdatedTimestamp);
    }

    public final Achievement getAchievement(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = getAchievementsList().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((Achievement) next).getId(), id)) {
                return (Achievement) next;
            }
        }
        next = null;
        return (Achievement) next;
    }

    public final Map<String, List<Achievement>> getAchievements() {
        return this.achievements;
    }

    public final String getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public int hashCode() {
        Map<String, List<Achievement>> map = this.achievements;
        return this.lastUpdatedTimestamp.hashCode() + ((map == null ? 0 : map.hashCode()) * 31);
    }

    public String toString() {
        return "DriverAchievementContent(achievements=" + this.achievements + ", lastUpdatedTimestamp=" + this.lastUpdatedTimestamp + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
