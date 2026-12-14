package com.amazon.rabbit.android.machinelearning;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModelDataHandler.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tH&J\u0010\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H&J\b\u0010\u001b\u001a\u00020\u000fH&J\b\u0010\u001c\u001a\u00020\u000fH&J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/machinelearning/ModelDataHandler;", "", "deviceType", "Lcom/amazon/rabbit/android/machinelearning/DeviceType;", "getDeviceType", "()Lcom/amazon/rabbit/android/machinelearning/DeviceType;", "setDeviceType", "(Lcom/amazon/rabbit/android/machinelearning/DeviceType;)V", "numThreads", "", "getNumThreads", "()I", "setNumThreads", "(I)V", "loadModel", "", "config", "Lcom/amazon/rabbit/android/machinelearning/ModelConfig;", "isModelLoaded", "", "prepareImage", "bitmap", "Landroid/graphics/Bitmap;", "sensorOrientation", "runModel", "", "Lcom/amazon/rabbit/android/machinelearning/ModelInference;", "clearImage", "close", "getModelType", "Lcom/amazon/rabbit/android/machinelearning/ModelType;", "RabbitAndroidMachineLearning_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ModelDataHandler {

    /* JADX INFO: compiled from: ModelDataHandler.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static ModelType getModelType(ModelDataHandler modelDataHandler) {
            return ModelDataHandler.super.getModelType();
        }
    }

    void clearImage();

    void close();

    DeviceType getDeviceType();

    default ModelType getModelType() {
        return null;
    }

    int getNumThreads();

    boolean isModelLoaded();

    void loadModel(ModelConfig config);

    void prepareImage(Bitmap bitmap, int sensorOrientation);

    List<ModelInference> runModel();

    void setDeviceType(DeviceType deviceType);

    void setNumThreads(int i2);
}
