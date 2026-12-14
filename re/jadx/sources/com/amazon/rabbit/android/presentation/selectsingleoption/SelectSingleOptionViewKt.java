package com.amazon.rabbit.android.presentation.selectsingleoption;

import android.view.View;
import com.amazon.rabbit.android.presentation.widget.RabbitRadioListItemView;
import com.amazon.rds.list.item.RDSCustomListItem;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectSingleOptionView.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a$\u0010\u0000\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002\u001a\u001c\u0010\b\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004H\u0002\u001a$\u0010\t\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a$\u0010\n\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a$\u0010\u000b\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\f"}, d2 = {"hideAllButItem", "", "Ljava/util/ArrayList;", "Lcom/amazon/rds/list/item/RDSCustomListItem;", "Lkotlin/collections/ArrayList;", ViewProps.POSITION, "", "unHideAllItems", "unSelectAllItems", "hideItem", "unHideItem", "unSelectItem", "RabbitAndroidCommon_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SelectSingleOptionViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideAllButItem(ArrayList<RDSCustomListItem> arrayList, int i2) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            hideItem(arrayList, i3);
        }
        unHideItem(arrayList, i2);
    }

    private static final void hideItem(ArrayList<RDSCustomListItem> arrayList, int i2) {
        arrayList.get(i2).getContentView().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unHideAllItems(ArrayList<RDSCustomListItem> arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            unHideItem(arrayList, i2);
        }
    }

    private static final void unHideItem(ArrayList<RDSCustomListItem> arrayList, int i2) {
        arrayList.get(i2).getContentView().setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unSelectAllItems(ArrayList<RDSCustomListItem> arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            unSelectItem(arrayList, i2);
        }
    }

    private static final void unSelectItem(ArrayList<RDSCustomListItem> arrayList, int i2) {
        View childAt = arrayList.get(i2).getContentView().getChildAt(0);
        if (childAt instanceof RabbitRadioListItemView) {
            ((RabbitRadioListItemView) childAt).onItemUnselected();
        }
    }
}
