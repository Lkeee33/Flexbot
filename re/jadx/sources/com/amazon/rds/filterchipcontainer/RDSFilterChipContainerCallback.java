package com.amazon.rds.filterchipcontainer;

import com.amazon.rds.filterchip.RDSFilterChip;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: RDSFilterChipContainer.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rds/filterchipcontainer/RDSFilterChipContainerCallback;", "", "onFilterChipAdded", "", "filterChipType", "Lcom/amazon/rds/filterchip/RDSFilterChip$FilterChipType;", ViewProps.POSITION, "", "onFilterChipDismissed", "onFilterChipSelected", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RDSFilterChipContainerCallback {
    void onFilterChipAdded(RDSFilterChip.FilterChipType filterChipType, int position);

    void onFilterChipDismissed(RDSFilterChip.FilterChipType filterChipType, int position);

    void onFilterChipSelected(RDSFilterChip.FilterChipType filterChipType, int position);
}
