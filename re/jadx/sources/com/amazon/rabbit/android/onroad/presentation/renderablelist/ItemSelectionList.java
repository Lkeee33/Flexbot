package com.amazon.rabbit.android.onroad.presentation.renderablelist;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemSelectionList.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\tH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&J\r\u0010\u0011\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000bH&¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/renderablelist/ItemSelectionList;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/android/onroad/presentation/renderablelist/RenderableList;", "data", "listConstructor", "Lcom/amazon/rabbit/android/onroad/presentation/renderablelist/RenderableListConstructor;", "<init>", "(Ljava/lang/Object;Lcom/amazon/rabbit/android/onroad/presentation/renderablelist/RenderableListConstructor;)V", "onCheckBoxToggled", "Lcom/amazon/treeadapter/TreeNode;", "checkBoxId", "", "selectAllItems", "areAllItemsSelected", "", "getNumberOfSelectedItems", "", "getSelectedItems", "()Ljava/lang/Object;", "searchItems", "inputText", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ItemSelectionList<T> extends RenderableList<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemSelectionList(T t2, RenderableListConstructor<T> listConstructor) {
        super(t2, listConstructor);
        Intrinsics.checkNotNullParameter(listConstructor, "listConstructor");
    }

    public abstract boolean areAllItemsSelected();

    public abstract int getNumberOfSelectedItems();

    public abstract T getSelectedItems();

    public abstract TreeNode onCheckBoxToggled(String checkBoxId);

    public abstract TreeNode searchItems(String inputText);

    public abstract TreeNode selectAllItems();
}
