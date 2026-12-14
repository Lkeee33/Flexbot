package com.amazon.rds.list.item;

import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: RDSPrimaryListItem.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&J \u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&J \u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rds/list/item/RDSPrimaryListItemClickListener;", "", "onParentItemClicked", "", ViewProps.POSITION, "", "listItem", "Lcom/amazon/rds/list/item/RDSPrimaryListItem;", "onActionItemClicked", "onCheckBoxItemChecked", "isChecked", "", "onRadioButtonItemChecked", "onToggleItemChecked", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RDSPrimaryListItemClickListener {
    void onActionItemClicked(int position, RDSPrimaryListItem listItem);

    void onCheckBoxItemChecked(int position, RDSPrimaryListItem listItem, boolean isChecked);

    void onParentItemClicked(int position, RDSPrimaryListItem listItem);

    void onRadioButtonItemChecked(int position, RDSPrimaryListItem listItem, boolean isChecked);

    void onToggleItemChecked(int position, RDSPrimaryListItem listItem, boolean isChecked);
}
