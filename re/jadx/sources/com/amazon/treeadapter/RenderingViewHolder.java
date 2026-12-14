package com.amazon.treeadapter;

import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RenderingViewHolder.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0000H$¢\u0006\u0002\u0010\u000eR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/treeadapter/RenderingViewHolder;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "valueClass", "Ljava/lang/Class;", "view", "Landroid/view/View;", "<init>", "(Ljava/lang/Class;Landroid/view/View;)V", "render", "", "value", "", "doRender", "(Ljava/lang/Object;)V", "TreeAdapter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RenderingViewHolder<T> extends RecyclerView.ViewHolder {
    private final Class<T> valueClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderingViewHolder(Class<T> valueClass, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(valueClass, "valueClass");
        Intrinsics.checkNotNullParameter(view, "view");
        this.valueClass = valueClass;
    }

    public abstract void doRender(T value);

    public final void render(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.valueClass.isInstance(value)) {
            T tCast = this.valueClass.cast(value);
            Intrinsics.checkNotNull(tCast);
            doRender(tCast);
        } else {
            throw new IllegalArgumentException(("Can't render node of type " + value.getClass() + " in " + getClass()).toString());
        }
    }
}
