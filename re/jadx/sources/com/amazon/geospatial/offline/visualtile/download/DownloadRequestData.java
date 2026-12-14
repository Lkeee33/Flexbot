package com.amazon.geospatial.offline.visualtile.download;

import com.amazon.geospatial.offline.visualtile.Source;
import com.amazon.geospatial.offline.visualtile.VisualTilesMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadRequestData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestData;", "", "cellBasedRegionId", "", "source", "Lcom/amazon/geospatial/offline/visualtile/Source;", "regionIds", "", "", "downloadUrl", "tempArchiveFilePath", "requestType", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;", "metadata", "Lcom/amazon/geospatial/offline/visualtile/VisualTilesMetadata;", "<init>", "(Ljava/lang/String;Lcom/amazon/geospatial/offline/visualtile/Source;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;Lcom/amazon/geospatial/offline/visualtile/VisualTilesMetadata;)V", "getCellBasedRegionId", "()Ljava/lang/String;", "getSource", "()Lcom/amazon/geospatial/offline/visualtile/Source;", "getRegionIds", "()Ljava/util/List;", "getDownloadUrl", "getTempArchiveFilePath", "getRequestType", "()Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;", "getMetadata", "()Lcom/amazon/geospatial/offline/visualtile/VisualTilesMetadata;", "setMetadata", "(Lcom/amazon/geospatial/offline/visualtile/VisualTilesMetadata;)V", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class DownloadRequestData {
    private final String cellBasedRegionId;
    private final String downloadUrl;
    private VisualTilesMetadata metadata;
    private final List<Long> regionIds;
    private final DownloadRequestType requestType;
    private final Source source;
    private final String tempArchiveFilePath;

    public DownloadRequestData(String cellBasedRegionId, Source source, List<Long> regionIds, String downloadUrl, String tempArchiveFilePath, DownloadRequestType requestType, VisualTilesMetadata metadata) {
        Intrinsics.checkNotNullParameter(cellBasedRegionId, "cellBasedRegionId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(regionIds, "regionIds");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(tempArchiveFilePath, "tempArchiveFilePath");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.cellBasedRegionId = cellBasedRegionId;
        this.source = source;
        this.regionIds = regionIds;
        this.downloadUrl = downloadUrl;
        this.tempArchiveFilePath = tempArchiveFilePath;
        this.requestType = requestType;
        this.metadata = metadata;
    }

    public String getCellBasedRegionId() {
        return this.cellBasedRegionId;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final VisualTilesMetadata getMetadata() {
        return this.metadata;
    }

    public List<Long> getRegionIds() {
        return this.regionIds;
    }

    public final DownloadRequestType getRequestType() {
        return this.requestType;
    }

    public Source getSource() {
        return this.source;
    }

    public String getTempArchiveFilePath() {
        return this.tempArchiveFilePath;
    }

    public final void setMetadata(VisualTilesMetadata visualTilesMetadata) {
        Intrinsics.checkNotNullParameter(visualTilesMetadata, "<set-?>");
        this.metadata = visualTilesMetadata;
    }
}
