package com.amazon.lux.instrumentation.view;

import android.view.View;
import android.view.ViewParent;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.lux.api.LuxCollector;
import com.amazon.lux.api.LuxComponent;
import com.amazon.lux.api.LuxInstrumentable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewExtensions.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006\u001a3\u0010\u0007\u001a\u0004\u0018\u0001H\b\"\u0004\b\u0000\u0010\b*\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002H\b0\nH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\f\u001a3\u0010\u0007\u001a\u0004\u0018\u0001H\b\"\u0004\b\u0000\u0010\b*\u0004\u0018\u00010\r2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002H\b0\nH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u000e\u001a3\u0010\u000f\u001a\u0004\u0018\u0001H\b\"\u0004\b\u0000\u0010\b*\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\b0\nH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\f*\f\b\u0002\u0010\u0011\"\u00020\u000b2\u00020\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"findLuxCollectors", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/lux/api/LuxCollector;", "Landroid/view/View;", "clazz", "Ljava/lang/Class;", "doIfLuxComponent", "R", "block", "Lkotlin/Function1;", "Lcom/amazon/lux/api/LuxComponent;", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroid/view/ViewParent;", "(Landroid/view/ViewParent;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "doIfLuxInstrumentable", "Lcom/amazon/lux/api/LuxInstrumentable;", "Patrick", "LuxAndroidMobileAnalytics_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ViewExtensionsKt {
    public static final <R> R doIfLuxComponent(View view, Function1<? super LuxComponent, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (view instanceof LuxComponent) {
            return block.invoke(view);
        }
        return null;
    }

    public static final <R> R doIfLuxComponent(ViewParent viewParent, Function1<? super LuxComponent, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (viewParent instanceof LuxComponent) {
            return block.invoke(viewParent);
        }
        return null;
    }

    public static final <R> R doIfLuxInstrumentable(View view, Function1<? super LuxInstrumentable, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (view instanceof LuxInstrumentable) {
            return block.invoke(view);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends LuxCollector<?>> List<T> findLuxCollectors(View view, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ArrayList arrayList = new ArrayList();
        if (view instanceof LuxComponent) {
            arrayList.addAll(CollectionsKt___CollectionsJvmKt.filterIsInstance(((LuxComponent) view).getComponentCollectors(), clazz));
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof LuxComponent) {
                arrayList.addAll(CollectionsKt___CollectionsJvmKt.filterIsInstance(((LuxComponent) parent).getComponentCollectors(), clazz));
            }
        }
        return arrayList;
    }
}
