package com.amazon.rabbit.doorstepservices.data;

import android.content.res.AssetManager;
import com.amazon.rabbit.data.synchronizers.LocalStateMachineBundle;
import com.amazon.rabbit.platform.data.DataSyncSource;
import com.amazon.rabbit.platform.data.StateMachineDataSource;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: LocalStateMachineDataSynchronizer.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H&R\u001e\u0010\u0005\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/data/LocalStateMachineDataSynchronizer;", "Lcom/amazon/rabbit/platform/data/DataSyncSource;", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "<init>", "()V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager$RabbitAndroidDoorStepServices_release", "()Landroid/content/res/AssetManager;", "setAssetManager$RabbitAndroidDoorStepServices_release", "(Landroid/content/res/AssetManager;)V", "getSyncData", "", "getInputStream", "Ljava/io/InputStream;", "filePath", "", "getStateMachineAssets", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LocalStateMachineDataSynchronizer implements DataSyncSource<StateMachineDataSource> {

    @Inject
    public AssetManager assetManager;

    /* JADX INFO: renamed from: com.amazon.rabbit.doorstepservices.data.LocalStateMachineDataSynchronizer$getSyncData$1, reason: invalid class name */
    /* JADX INFO: compiled from: LocalStateMachineDataSynchronizer.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\n\u0010\b\u001a\u00020\tH\u0096\u0082\u0004J\n\u0010\n\u001a\u00020\u0002H\u0096\u0082\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"com/amazon/rabbit/doorstepservices/data/LocalStateMachineDataSynchronizer$getSyncData$1", "", "Lcom/amazon/rabbit/platform/data/StateMachineDataSource;", "currentIndex", "", "stateMachineAssetNames", "", "Lcom/amazon/rabbit/data/synchronizers/LocalStateMachineBundle;", "hasNext", "", "next", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<StateMachineDataSource>, KMappedMarker {
        private int currentIndex;
        private final List<LocalStateMachineBundle> stateMachineAssetNames;

        public AnonymousClass1() {
            this.stateMachineAssetNames = LocalStateMachineDataSynchronizer.this.getStateMachineAssets();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.currentIndex < this.stateMachineAssetNames.size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public StateMachineDataSource next() {
            List<LocalStateMachineBundle> list = this.stateMachineAssetNames;
            int i2 = this.currentIndex;
            this.currentIndex = i2 + 1;
            LocalStateMachineBundle localStateMachineBundle = list.get(i2);
            String stateMachineName = localStateMachineBundle.getStateMachineName();
            String stateMachineFilePath = localStateMachineBundle.getStateMachineFilePath();
            InputStream inputStream = stateMachineFilePath != null ? LocalStateMachineDataSynchronizer.this.getInputStream(stateMachineFilePath) : null;
            String aspectFilePath = localStateMachineBundle.getAspectFilePath();
            return new StateMachineDataSource(stateMachineName, inputStream, aspectFilePath != null ? LocalStateMachineDataSynchronizer.this.getInputStream(aspectFilePath) : null, null, 8, null);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream getInputStream(String filePath) throws Exception {
        try {
            InputStream inputStreamOpen = getAssetManager$RabbitAndroidDoorStepServices_release().open(filePath);
            Intrinsics.checkNotNull(inputStreamOpen);
            return inputStreamOpen;
        } catch (Exception e2) {
            FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m(e2, "Exception processing StateMachine file: ", filePath, "LocalStateMachineDataSynchronizer");
            throw e2;
        }
    }

    public final AssetManager getAssetManager$RabbitAndroidDoorStepServices_release() {
        AssetManager assetManager = this.assetManager;
        if (assetManager != null) {
            return assetManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetManager");
        return null;
    }

    public abstract List<LocalStateMachineBundle> getStateMachineAssets();

    @Override // com.amazon.rabbit.platform.data.DataSyncSource
    public Iterator<StateMachineDataSource> getSyncData() {
        return new AnonymousClass1();
    }

    public final void setAssetManager$RabbitAndroidDoorStepServices_release(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "<set-?>");
        this.assetManager = assetManager;
    }
}
