package com.amazon.client.metrics.common.clickstream;

import com.amazon.client.metrics.common.DataPoint;
import com.amazon.client.metrics.common.clickstream.internal.IASINData;
import com.amazon.client.metrics.common.clickstream.internal.android.AndroidASINData;
import com.amazon.client.metrics.common.clickstream.internal.fireos.FireOSASINData;
import com.amazon.client.metrics.common.internal.util.DevicePlatformIdentifierUtil;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public class ASINData implements IASINData {
    private final IASINData mDelegateASINData;

    public ASINData(IASINData iASINData) {
        if (iASINData == null) {
            throw new NullPointerException("Delegate ASINData may not be null");
        }
        this.mDelegateASINData = iASINData;
    }

    public ASINData(String str, long j2) {
        if (DevicePlatformIdentifierUtil.getInstance().isDevicePlatformFireOS()) {
            this.mDelegateASINData = new FireOSASINData(str, j2);
        } else {
            this.mDelegateASINData = new AndroidASINData(str, j2);
        }
    }

    @Override // com.amazon.client.metrics.common.clickstream.internal.IASINData
    public List<DataPoint> getDatapoints() {
        return this.mDelegateASINData.getDatapoints();
    }

    public IASINData getDelegateASINData() {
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
