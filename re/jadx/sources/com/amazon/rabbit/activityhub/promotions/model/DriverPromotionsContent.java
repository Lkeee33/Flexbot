package com.amazon.rabbit.activityhub.promotions.model;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.network.ImageSections;
import com.amazon.rabbit.activityhub.promotionsV3.model.PromotionV3;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverPromotionsContent.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0013J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0013HÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/activityhub/promotions/model/DriverPromotionsContent;", "", ImageSections.PROMOTIONS, "", "Lcom/amazon/rabbit/activityhub/promotions/model/PromotionV2;", "promotionsV3", "Lcom/amazon/rabbit/activityhub/promotionsV3/model/PromotionV3;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getPromotions", "()Ljava/util/List;", "getPromotionsV3", "hasInProgressPromotion", "", "now", "Ljava/time/ZonedDateTime;", "hasInProgressPromotionV3", "getPromotionV3", "id", "", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverPromotionsContent {
    public static final int $stable = 8;
    private final List<PromotionV2> promotions;
    private final List<PromotionV3> promotionsV3;

    /* JADX WARN: Multi-variable type inference failed */
    public DriverPromotionsContent(List<? extends PromotionV2> list, List<PromotionV3> list2) {
        this.promotions = list;
        this.promotionsV3 = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DriverPromotionsContent copy$default(DriverPromotionsContent driverPromotionsContent, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = driverPromotionsContent.promotions;
        }
        if ((i2 & 2) != 0) {
            list2 = driverPromotionsContent.promotionsV3;
        }
        return driverPromotionsContent.copy(list, list2);
    }

    public final List<PromotionV2> component1() {
        return this.promotions;
    }

    public final List<PromotionV3> component2() {
        return this.promotionsV3;
    }

    public final DriverPromotionsContent copy(List<? extends PromotionV2> promotions, List<PromotionV3> promotionsV3) {
        return new DriverPromotionsContent(promotions, promotionsV3);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverPromotionsContent)) {
            return false;
        }
        DriverPromotionsContent driverPromotionsContent = (DriverPromotionsContent) other;
        return Intrinsics.areEqual(this.promotions, driverPromotionsContent.promotions) && Intrinsics.areEqual(this.promotionsV3, driverPromotionsContent.promotionsV3);
    }

    public final PromotionV3 getPromotionV3(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<PromotionV3> list = this.promotionsV3;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((PromotionV3) obj2).getId(), id)) {
                obj = obj2;
                break;
            }
        }
        return (PromotionV3) obj;
    }

    public final List<PromotionV2> getPromotions() {
        return this.promotions;
    }

    public final List<PromotionV3> getPromotionsV3() {
        return this.promotionsV3;
    }

    public final boolean hasInProgressPromotion(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        List<PromotionV2> list = this.promotions;
        if (list != null) {
            List<PromotionV2> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (PromotionV2 promotionV2 : list2) {
                if ((promotionV2 instanceof PromotionV2.P0) && ((PromotionV2.P0) promotionV2).isInProgress(now)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean hasInProgressPromotionV3(ZonedDateTime now) {
        Intrinsics.checkNotNullParameter(now, "now");
        List<PromotionV3> list = this.promotionsV3;
        if (list != null) {
            List<PromotionV3> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((PromotionV3) it.next()).isInProgress(now)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        List<PromotionV2> list = this.promotions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PromotionV3> list2 = this.promotionsV3;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("DriverPromotionsContent(promotions=", ", promotionsV3=", CrashDetailKeys.CLOSED_PARENTHESIS, this.promotions, this.promotionsV3);
    }
}
