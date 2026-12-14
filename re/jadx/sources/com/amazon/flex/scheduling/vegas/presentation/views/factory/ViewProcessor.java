package com.amazon.flex.scheduling.vegas.presentation.views.factory;

import android.content.Context;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.flex.scheduling.vegas.presentation.views.card.ViewActionDelegate;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewProcessor.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000*\u0004\b\u0000\u0010\u0001*\f\b\u0001\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00032\u00020\u0004J1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u000b\u001a\u00028\u0001H&¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/views/factory/ViewProcessor;", "Row", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/amazon/flex/scheduling/vegas/presentation/views/card/ViewActionDelegate;", "", "processRows", "", "Landroid/view/View;", "context", "Landroid/content/Context;", "rows", "delegate", "(Landroid/content/Context;Ljava/util/List;Lcom/amazon/flex/scheduling/vegas/presentation/views/card/ViewActionDelegate;)Ljava/util/List;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ViewProcessor<Row, T extends ViewActionDelegate<?>> {
    List<View> processRows(Context context, List<? extends Row> rows, T delegate);
}
