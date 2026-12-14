package com.amazon.flex.scheduling.vegas.presentation.composablecatalog;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import com.amazon.flex.scheduling.vegas.presentation.VegasViewEvent;
import com.amazon.flex.scheduling.vegas.presentation.models.VegasRow;
import com.amazon.flex.scheduling.vegas.presentation.views.card.ViewActionDelegate;
import com.amazon.rabbit.android.error.ErrorCode;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposableCatalog.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H&J#\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH'¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/vegas/presentation/composablecatalog/ComposableEntry;", "DataModel", "Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;", "", "canHandle", "", "item", "Content", "", "viewActionDelegate", "Lcom/amazon/flex/scheduling/vegas/presentation/views/card/ViewActionDelegate;", "Lcom/amazon/flex/scheduling/vegas/presentation/VegasViewEvent;", "(Lcom/amazon/flex/scheduling/vegas/presentation/models/VegasRow;Lcom/amazon/flex/scheduling/vegas/presentation/views/card/ViewActionDelegate;Landroidx/compose/runtime/Composer;I)V", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ComposableEntry<DataModel extends VegasRow> {
    @FunctionKeyMeta(endOffset = 992, key = -1802185942, startOffset = ErrorCode.WAYFINDING_LOADING_STOP_DATA_ERROR)
    @Composable
    void Content(VegasRow vegasRow, ViewActionDelegate<VegasViewEvent> viewActionDelegate, Composer composer, int i2);

    boolean canHandle(VegasRow item);
}
