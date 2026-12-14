package com.amazon.geospatial.offline.cellbased.cellwarehouse;

import com.amazon.geospatial.offline.cellbased.cellmodels.Cell;
import com.amazon.geospatial.offline.cellbased.cellmodels.CellDiskStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ICellWarehouseCallback.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellwarehouse/ICellWarehouseCallback;", "", "onUpdateCellDiskStatus", "", "cell", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;", "cellDiskStatus", "Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDiskStatus;", "(Lcom/amazon/geospatial/offline/cellbased/cellmodels/Cell;Lcom/amazon/geospatial/offline/cellbased/cellmodels/CellDiskStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICellWarehouseCallback {
    Object onUpdateCellDiskStatus(Cell cell, CellDiskStatus cellDiskStatus, Continuation<? super Unit> continuation);
}
