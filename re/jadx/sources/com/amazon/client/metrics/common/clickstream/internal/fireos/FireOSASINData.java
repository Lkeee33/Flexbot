package com.amazon.client.metrics.common.clickstream.internal.fireos;

import com.amazon.client.metrics.clickstream.ASINData;
import com.amazon.client.metrics.common.DataPoint;
import com.amazon.client.metrics.common.DataPointConverter;
import com.amazon.client.metrics.common.clickstream.internal.IASINData;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public class FireOSASINData implements IASINData {
    private final ASINData mDelegateASINData;

    public FireOSASINData(ASINData aSINData) {
        if (aSINData == null) {
            throw new NullPointerException("Delegate FirstParty ASINData may not be null");
        }
        this.mDelegateASINData = aSINData;
    }

    public FireOSASINData(String str, long j2) {
        this.mDelegateASINData = new ASINData(str, j2);
    }

    @Override // com.amazon.client.metrics.common.clickstream.internal.IASINData
    public List<DataPoint> getDatapoints() {
        return DataPointConverter.convertFirstPartyToCommon((List<com.amazon.client.metrics.DataPoint>) this.mDelegateASINData.getDatapoints());
    }

    public ASINData getDelegateASINData() {
        return this.mDelegateASINData;
    }

    @Override // com.amazon.client.metrics.common.clickstream.internal.IASINData
    public String getGroupingASIN() {
        return this.mDelegateASINData.getGroupingASIN();
    }

    @Override // com.amazon.client.metrics.common.clickstream.internal.IASINData
    public String getProductGLID() {
        return this.mDelegateASINData.getProductGLID();
    }
}
