package com.amazonaws.services.cloudwatch.model.transform;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import com.amazonaws.services.cloudwatch.model.DimensionFilter;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

/* JADX INFO: loaded from: classes18.dex */
class DimensionFilterStaxUnmarshaller implements Unmarshaller<DimensionFilter, StaxUnmarshallerContext> {
    private static DimensionFilterStaxUnmarshaller instance;

    public static DimensionFilterStaxUnmarshaller getInstance() {
        if (instance == null) {
            instance = new DimensionFilterStaxUnmarshaller();
        }
        return instance;
    }

    @Override // com.amazonaws.transform.Unmarshaller
    public DimensionFilter unmarshall(StaxUnmarshallerContext staxUnmarshallerContext) throws Exception {
        DimensionFilter dimensionFilter = new DimensionFilter();
        int currentDepth = staxUnmarshallerContext.getCurrentDepth();
        int i2 = currentDepth + 1;
        if (staxUnmarshallerContext.isStartOfDocument()) {
            i2 = currentDepth + 3;
        }
        while (true) {
            int iNextEvent = staxUnmarshallerContext.nextEvent();
            if (iNextEvent == 1) {
                break;
            }
            if (iNextEvent != 2) {
                if (iNextEvent == 3 && staxUnmarshallerContext.getCurrentDepth() < currentDepth) {
                    break;
                }
            } else if (staxUnmarshallerContext.testExpression(StandardDeliveryMetrics.NAME, i2)) {
                dimensionFilter.setName(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext));
            } else if (staxUnmarshallerContext.testExpression("Value", i2)) {
                dimensionFilter.setValue(SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext));
            }
        }
        return dimensionFilter;
    }
}
