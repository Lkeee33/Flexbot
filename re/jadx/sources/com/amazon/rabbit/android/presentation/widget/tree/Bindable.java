package com.amazon.rabbit.android.presentation.widget.tree;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.presentation.widget.tree.ItemNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: Bindable.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/widget/tree/Bindable;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNode;", "", "bind", "", "node", "(Lcom/amazon/rabbit/android/presentation/widget/tree/ItemNode;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Bindable<T extends ItemNode> {
    void bind(T node);
}
