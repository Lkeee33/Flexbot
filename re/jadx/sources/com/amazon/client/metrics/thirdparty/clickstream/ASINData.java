package com.amazon.client.metrics.thirdparty.clickstream;

import com.amazon.client.metrics.thirdparty.DataPoint;
import com.amazon.client.metrics.thirdparty.clickstream.internal.ClickStreamData;
import com.amazon.client.metrics.thirdparty.clickstream.internal.ClickStreamHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes23.dex */
public class ASINData {
    String mGroupingASIN;
    Long mProductGLID;

    @Deprecated
    public ASINData() {
    }

    public ASINData(String str, long j2) {
        this.mGroupingASIN = str;
        this.mProductGLID = Long.valueOf(j2);
        if (!validate()) {
            throw new IllegalArgumentException("Grouping ASIN and Product GLID must not be null or empty");
        }
    }

    public List<DataPoint> getDatapoints() {
        ArrayList arrayList = new ArrayList();
        ClickStreamHelper.addDatapoint(arrayList, ClickStreamData.GROUPING_ASIN.getName(), this.mGroupingASIN);
        ClickStreamHelper.addDatapoint(arrayList, ClickStreamData.PRODUCT_GLID.getName(), this.mProductGLID.toString());
        return arrayList;
    }

    public String getGroupingASIN() {
        return this.mGroupingASIN;
    }

    public String getProductGLID() {
        return this.mProductGLID.toString();
    }

    public ASINData setGroupingASIN(String str) {
        this.mGroupingASIN = str;
        return this;
    }

    @Deprecated
    public ASINData setProductGLID(String str) {
        try {
            this.mProductGLID = Long.valueOf(Long.parseLong(str));
        } catch (NumberFormatException unused) {
        }
        return this;
    }

    public boolean validate() {
        String str = this.mGroupingASIN;
        return (str == null || str.isEmpty() || this.mProductGLID == null) ? false : true;
    }
}
