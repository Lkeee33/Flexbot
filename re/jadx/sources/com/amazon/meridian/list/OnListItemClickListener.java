package com.amazon.meridian.list;

import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: MeridianListAdapter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&J \u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/meridian/list/OnListItemClickListener;", "", "onParentItemClicked", "", ViewProps.POSITION, "", "listItem", "Lcom/amazon/meridian/list/MeridianListItem;", "onActionItemClicked", "onCheckBoxItemChecked", "isChecked", "", "onToggleItemChecked", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OnListItemClickListener {
    void onActionItemClicked(int position, MeridianListItem listItem);

    void onCheckBoxItemChecked(int position, MeridianListItem listItem, boolean isChecked);

    void onParentItemClicked(int position, MeridianListItem listItem);

    void onToggleItemChecked(int position, MeridianListItem listItem, boolean isChecked);
}
