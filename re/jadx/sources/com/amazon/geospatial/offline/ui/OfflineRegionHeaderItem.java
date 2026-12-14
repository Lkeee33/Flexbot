package com.amazon.geospatial.offline.ui;

import android.content.Context;
import com.amazon.majixplatform.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OfflineRegionHeaderItem.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0096\u0082\u0004J\b\u0010\u000b\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/geospatial/offline/ui/OfflineRegionHeaderItem;", "Lcom/amazon/geospatial/offline/ui/OfflineRegionAdapterItem;", "context", "Landroid/content/Context;", "sectionOrder", "Lcom/amazon/geospatial/offline/ui/OfflineRegionHeaderSectionOrderEnum;", "<init>", "(Landroid/content/Context;Lcom/amazon/geospatial/offline/ui/OfflineRegionHeaderSectionOrderEnum;)V", "compareTo", "", "other", "getAdapterItemType", "getSectionOrder", "getHeaderName", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OfflineRegionHeaderItem extends OfflineRegionAdapterItem {
    private final Context context;
    private final OfflineRegionHeaderSectionOrderEnum sectionOrder;

    /* JADX INFO: compiled from: OfflineRegionHeaderItem.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfflineRegionHeaderSectionOrderEnum.values().length];
            try {
                iArr[OfflineRegionHeaderSectionOrderEnum.RECOMMENDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfflineRegionHeaderSectionOrderEnum.NEEDS_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OfflineRegionHeaderSectionOrderEnum.DOWNLOADED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OfflineRegionHeaderSectionOrderEnum.PENDING_AND_INPROGRESS_DOWNLOAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OfflineRegionHeaderSectionOrderEnum.NOT_DOWNLOADED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OfflineRegionHeaderItem(Context context, OfflineRegionHeaderSectionOrderEnum sectionOrder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionOrder, "sectionOrder");
        this.context = context;
        this.sectionOrder = sectionOrder;
    }

    @Override // java.lang.Comparable
    public int compareTo(OfflineRegionAdapterItem other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.sectionOrder.compareTo(other.getSectionOrder()) > 0) {
            return 1;
        }
        return (this.sectionOrder.compareTo(other.getSectionOrder()) >= 0 && getAdapterItemType() == other.getAdapterItemType()) ? 0 : -1;
    }

    @Override // com.amazon.geospatial.offline.ui.OfflineRegionAdapterItem
    public int getAdapterItemType() {
        return 0;
    }

    public final String getHeaderName() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.sectionOrder.ordinal()];
        if (i2 == 1) {
            String string = this.context.getString(R.string.offline_management_header_recommended_v2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i2 == 2) {
            String string2 = this.context.getString(R.string.offline_management_header_updates_v2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i2 == 3) {
            String string3 = this.context.getString(R.string.offline_management_header_downloaded_v2);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (i2 == 4) {
            String string4 = this.context.getString(R.string.offline_management_header_pending_v2);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        if (i2 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        String string5 = this.context.getString(R.string.offline_management_header_available_v2);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }

    @Override // com.amazon.geospatial.offline.ui.OfflineRegionAdapterItem
    public OfflineRegionHeaderSectionOrderEnum getSectionOrder() {
        return this.sectionOrder;
    }
}
