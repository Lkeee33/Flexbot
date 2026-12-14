package com.amazon.lastmile.mobile.workflow;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: BackStack.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000H¦\u0004¢\u0006\u0002\u0010\u0012J\u0017\u0010\u000f\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H¦\u0004J\b\u0010\u0015\u001a\u00020\u000bH&J\u0016\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000H¦\u0004¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0007H¦\u0002¢\u0006\u0002\u0010\u0019R\u0014\u0010\u0003\u001a\u0004\u0018\u00018\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0012\u0010\r\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/workflow/BackStack;", ExifInterface.GPS_DIRECTION_TRUE, "", "topOrNull", "getTopOrNull", "()Ljava/lang/Object;", MetricsConfigurationConstants.SIZE_KEY, "", "getSize", "()I", "isEmpty", "", "()Z", "canPop", "getCanPop", "push", "", "screen", "(Ljava/lang/Object;)V", "screens", "", "pop", "replace", "get", "index", "(I)Ljava/lang/Object;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BackStack<T> {
    T get(int index);

    boolean getCanPop();

    int getSize();

    T getTopOrNull();

    boolean isEmpty();

    boolean pop();

    void push(T screen);

    void push(List<? extends T> screens);

    void replace(T screen);
}
