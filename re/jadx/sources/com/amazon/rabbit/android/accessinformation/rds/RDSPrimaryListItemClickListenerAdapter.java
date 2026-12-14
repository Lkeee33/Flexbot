package com.amazon.rabbit.android.accessinformation.rds;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rds.list.item.RDSPrimaryListItem;
import com.amazon.rds.list.item.RDSPrimaryListItemClickListener;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSPrimaryListItemClickListenerAdapter.kt */
/* JADX INFO: loaded from: classes27.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/rds/RDSPrimaryListItemClickListenerAdapter;", "Lcom/amazon/rds/list/item/RDSPrimaryListItemClickListener;", "<init>", "()V", "onActionItemClicked", "", ViewProps.POSITION, "", "listItem", "Lcom/amazon/rds/list/item/RDSPrimaryListItem;", "onCheckBoxItemChecked", "isChecked", "", "onParentItemClicked", "onRadioButtonItemChecked", "onToggleItemChecked", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RDSPrimaryListItemClickListenerAdapter implements RDSPrimaryListItemClickListener {
    public static final int $stable = 0;

    @Override // com.amazon.rds.list.item.RDSPrimaryListItemClickListener
    public void onActionItemClicked(int position, RDSPrimaryListItem listItem) {
        Intrinsics.checkNotNullParameter(listItem, "listItem");
    }

    @Override // com.amazon.rds.list.item.RDSPrimaryListItemClickListener
    public void onCheckBoxItemChecked(int position, RDSPrimaryListItem listItem, boolean isChecked) {
        Intrinsics.checkNotNullParameter(listItem, "listItem");
    }

    @Override // com.amazon.rds.list.item.RDSPrimaryListItemClickListener
    public void onParentItemClicked(int position, RDSPrimaryListItem listItem) {
        Intrinsics.checkNotNullParameter(listItem, "listItem");
    }

    @Override // com.amazon.rds.list.item.RDSPrimaryListItemClickListener
    public void onRadioButtonItemChecked(int position, RDSPrimaryListItem listItem, boolean isChecked) {
        Intrinsics.checkNotNullParameter(listItem, "listItem");
    }

    @Override // com.amazon.rds.list.item.RDSPrimaryListItemClickListener
    public void onToggleItemChecked(int position, RDSPrimaryListItem listItem, boolean isChecked) {
        Intrinsics.checkNotNullParameter(listItem, "listItem");
    }
}
