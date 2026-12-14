package org.tensorflow.lite.support.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.tensorflow.lite.support.image.ImageProcessor;

/* JADX INFO: loaded from: classes21.dex */
public class SequentialProcessor<T> {
    public final Map<String, List<Integer>> operatorIndex;
    public final List<Operator<T>> operatorList;

    public static class Builder<T> {
        public final ArrayList operatorList = new ArrayList();
        public final HashMap operatorIndex = new HashMap();
    }

    public SequentialProcessor(ImageProcessor.Builder builder) {
        this.operatorList = builder.operatorList;
        this.operatorIndex = Collections.unmodifiableMap(builder.operatorIndex);
    }
}
