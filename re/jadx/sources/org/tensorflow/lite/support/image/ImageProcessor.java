package org.tensorflow.lite.support.image;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.tensorflow.lite.support.common.SequentialProcessor;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;

/* JADX INFO: loaded from: classes21.dex */
public final class ImageProcessor extends SequentialProcessor<TensorImage> {

    public static class Builder extends SequentialProcessor.Builder<TensorImage> {
        public final void add(ImageOperator imageOperator) {
            SupportPreconditions.checkNotNull(imageOperator, "Adding null Op is illegal.");
            ArrayList arrayList = this.operatorList;
            arrayList.add(imageOperator);
            String name = imageOperator.getClass().getName();
            HashMap map = this.operatorIndex;
            if (!map.containsKey(name)) {
                map.put(name, new ArrayList());
            }
            ((List) map.get(name)).add(Integer.valueOf(arrayList.size() - 1));
        }
    }
}
