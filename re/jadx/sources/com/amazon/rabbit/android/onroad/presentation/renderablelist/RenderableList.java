package com.amazon.rabbit.android.onroad.presentation.renderablelist;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.treeadapter.TreeNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RenderableList.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eR\u0016\u0010\u0003\u001a\u00028\u0000X\u0084\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/renderablelist/RenderableList;", ExifInterface.GPS_DIRECTION_TRUE, "", "data", "listConstructor", "Lcom/amazon/rabbit/android/onroad/presentation/renderablelist/RenderableListConstructor;", "<init>", "(Ljava/lang/Object;Lcom/amazon/rabbit/android/onroad/presentation/renderablelist/RenderableListConstructor;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getListConstructor", "()Lcom/amazon/rabbit/android/onroad/presentation/renderablelist/RenderableListConstructor;", "getRootViewNode", "Lcom/amazon/treeadapter/TreeNode;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RenderableList<T> {
    private final T data;
    private final RenderableListConstructor<T> listConstructor;

    public RenderableList(T t2, RenderableListConstructor<T> listConstructor) {
        Intrinsics.checkNotNullParameter(listConstructor, "listConstructor");
        this.data = t2;
        this.listConstructor = listConstructor;
        listConstructor.createViewTree(t2);
    }

    public final T getData() {
        return this.data;
    }

    public final RenderableListConstructor<T> getListConstructor() {
        return this.listConstructor;
    }

    public final TreeNode getRootViewNode() {
        return this.listConstructor.getRootNode();
    }
}
