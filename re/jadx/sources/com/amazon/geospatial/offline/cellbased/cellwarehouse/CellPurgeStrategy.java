package com.amazon.geospatial.offline.cellbased.cellwarehouse;

import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CellWarehouseImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellwarehouse/CellPurgeStrategy;", "", "<init>", "()V", "OlderThan", "MaximumSizeOnDisk", "Lcom/amazon/geospatial/offline/cellbased/cellwarehouse/CellPurgeStrategy$MaximumSizeOnDisk;", "Lcom/amazon/geospatial/offline/cellbased/cellwarehouse/CellPurgeStrategy$OlderThan;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CellPurgeStrategy {

    /* JADX INFO: compiled from: CellWarehouseImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellwarehouse/CellPurgeStrategy$MaximumSizeOnDisk;", "Lcom/amazon/geospatial/offline/cellbased/cellwarehouse/CellPurgeStrategy;", "maxSize", "", "<init>", "(I)V", "getMaxSize", "()I", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MaximumSizeOnDisk extends CellPurgeStrategy {
        private final int maxSize;

        public MaximumSizeOnDisk(int i2) {
            super(null);
            this.maxSize = i2;
        }

        public final int getMaxSize() {
            return this.maxSize;
        }
    }

    /* JADX INFO: compiled from: CellWarehouseImpl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellwarehouse/CellPurgeStrategy$OlderThan;", "Lcom/amazon/geospatial/offline/cellbased/cellwarehouse/CellPurgeStrategy;", InquiryField.DateField.TYPE, "Ljava/util/Calendar;", "<init>", "(Ljava/util/Calendar;)V", "getDate", "()Ljava/util/Calendar;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OlderThan extends CellPurgeStrategy {
        private final Calendar date;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OlderThan(Calendar date) {
            super(null);
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
        }

        public final Calendar getDate() {
            return this.date;
        }
    }

    private CellPurgeStrategy() {
    }

    public /* synthetic */ CellPurgeStrategy(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
