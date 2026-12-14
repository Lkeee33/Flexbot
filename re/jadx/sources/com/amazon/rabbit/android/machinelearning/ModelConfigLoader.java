package com.amazon.rabbit.android.machinelearning;

import android.content.Context;
import com.amazon.android.dagger.DaggerAndroid;
import com.amazon.rabbit.android.machinelearning.data.Config;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelConfigLoader.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/machinelearning/ModelConfigLoader;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "loadConfigForModelType", "Lcom/amazon/rabbit/android/machinelearning/ModelConfig;", "type", "Lcom/amazon/rabbit/android/machinelearning/ModelType;", "filenameForType", "", "RabbitAndroidMachineLearning_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ModelConfigLoader {
    private final Context context;

    /* JADX INFO: compiled from: ModelConfigLoader.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ModelType.values().length];
            try {
                iArr[ModelType.BODHI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ModelConfigLoader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        DaggerAndroid.inject(this);
    }

    private final String filenameForType(ModelType type) {
        if (WhenMappings.$EnumSwitchMapping$0[type.ordinal()] == 1) {
            return "BodhiConfig.json";
        }
        throw new NoWhenBranchMatchedException();
    }

    public ModelConfig loadConfigForModelType(ModelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Config config = (Config) new Gson().fromJson(Utils.INSTANCE.loadAssetContent(this.context, filenameForType(type)), new TypeToken<Config>() { // from class: com.amazon.rabbit.android.machinelearning.ModelConfigLoader$loadConfigForModelType$configType$1
        }.getType());
        String modelVersion = config.getModelVersion();
        if (modelVersion == null) {
            modelVersion = "";
        }
        String modelFile = config.getModelFile();
        if (modelFile == null) {
            modelFile = "";
        }
        String strValueOf = String.valueOf(config.getModelFile());
        String strValueOf2 = String.valueOf(config.getLabelFile());
        Number inputImageMean = config.getInputImageMean();
        float fFloatValue = inputImageMean != null ? inputImageMean.floatValue() : 0.0f;
        Number inputImageStd = config.getInputImageStd();
        return new ModelConfig(type, modelVersion, modelFile, strValueOf, strValueOf2, fFloatValue, inputImageStd != null ? inputImageStd.floatValue() : 1.0f);
    }
}
