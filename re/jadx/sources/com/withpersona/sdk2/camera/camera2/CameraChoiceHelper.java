package com.withpersona.sdk2.camera.camera2;

import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: CameraChoiceHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/withpersona/sdk2/camera/camera2/CameraChoiceHelper;", "", "<init>", "()V", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CameraChoiceHelper {
    public List<CameraChoice> badCameraChoices = CollectionsKt__CollectionsKt.emptyList();

    @Inject
    public CameraChoiceHelper() {
    }
}
