package com.amazon.maps.engagement.navigation;

import com.amazon.maps.engagement.model.NavigationStrategy;
import com.amazon.maps.engagement.model.SheetNavigation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseNavigationStrategy.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0004R\u0014\u0010\b\u001a\u00020\tX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/maps/engagement/navigation/BaseNavigationStrategy;", "Lcom/amazon/maps/engagement/model/NavigationStrategy;", "<init>", "()V", "createNextSheetNavigation", "Lcom/amazon/maps/engagement/model/SheetNavigation$NextSheet;", "sheetId", "", "completeNavigation", "Lcom/amazon/maps/engagement/model/SheetNavigation$Complete;", "getCompleteNavigation", "()Lcom/amazon/maps/engagement/model/SheetNavigation$Complete;", "MapsEngagementAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseNavigationStrategy implements NavigationStrategy {
    private final SheetNavigation.Complete completeNavigation = SheetNavigation.Complete.INSTANCE;

    public final SheetNavigation.NextSheet createNextSheetNavigation(String sheetId) {
        Intrinsics.checkNotNullParameter(sheetId, "sheetId");
        return new SheetNavigation.NextSheet(sheetId);
    }

    public final SheetNavigation.Complete getCompleteNavigation() {
        return this.completeNavigation;
    }
}
