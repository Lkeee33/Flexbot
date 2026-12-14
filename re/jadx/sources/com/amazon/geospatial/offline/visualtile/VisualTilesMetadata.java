package com.amazon.geospatial.offline.visualtile;

import com.amazon.geospatial.offline.visualtile.download.DownloadRequestType;
import com.amazonaws.services.s3.internal.Constants;

/* JADX INFO: compiled from: VisualTilesMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001aX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u00020\u001eX¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0012\u0010#\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0012\u0010&\u001a\u00020\u001eX¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010 ¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/amazon/geospatial/offline/visualtile/VisualTilesMetadata;", "", "metadataType", "Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;", "getMetadataType", "()Lcom/amazon/geospatial/offline/visualtile/download/DownloadRequestType;", Constants.URL_ENCODING, "", "getUrl", "()Ljava/lang/String;", "expires", "", "getExpires", "()Ljava/lang/Long;", "modified", "getModified", "setModified", "(Ljava/lang/Long;)V", "etag", "getEtag", "setEtag", "(Ljava/lang/String;)V", "dataFilePath", "getDataFilePath", "setDataFilePath", "data", "", "getData", "()[B", "compressed", "", "getCompressed", "()I", "setCompressed", "(I)V", "accessed", "getAccessed", "()J", "mustRevalidate", "getMustRevalidate", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VisualTilesMetadata {
    long getAccessed();

    int getCompressed();

    byte[] getData();

    String getDataFilePath();

    String getEtag();

    Long getExpires();

    DownloadRequestType getMetadataType();

    Long getModified();

    int getMustRevalidate();

    String getUrl();

    void setCompressed(int i2);

    void setDataFilePath(String str);

    void setEtag(String str);

    void setModified(Long l2);
}
