package com.amazon.rabbit.android.bunny;

import com.amazon.bunny.datamodels.feature.FeatureOuterClass;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: DefaultRabbitFeatureValuesProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/bunny/RabbitFeatureValuesProvider;", "", "getAllFeatures", "", "Lcom/amazon/bunny/datamodels/feature/FeatureOuterClass$Feature;", "enableRemoteFeatureForBunny", "", "feature", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteFeature;", "disableRemoteFeatureForBunny", "enableRemoteBooleanGate", "name", "", "valueSource", "Lkotlin/Function0;", "", "disableRemoteBooleanGate", "RabbitBunnyIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RabbitFeatureValuesProvider {
    void disableRemoteBooleanGate(String name);

    void disableRemoteFeatureForBunny(RemoteFeature feature);

    void enableRemoteBooleanGate(String name, Function0<Boolean> valueSource);

    void enableRemoteFeatureForBunny(RemoteFeature feature);

    List<FeatureOuterClass.Feature> getAllFeatures();
}
