package com.withpersona.sdk2.camera;

import android.view.View;
import com.withpersona.sdk2.inquiry.shared.VideoChunk;
import java.io.File;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: CameraController.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface CameraController {
    void destroy();

    void enableTorch(boolean z2);

    void focus();

    CameraProperties getCameraProperties();

    MutableStateFlow getCameraState();

    View getPreviewView();

    boolean isRecordingLocally();

    void prepare();

    void setAnalyzerEnabled(boolean z2);

    void setOnVideoChunkRecorded(Function1<? super VideoChunk, Unit> function1);

    /* JADX INFO: renamed from: startVideo-gIAlu-s, reason: not valid java name */
    Object mo20839startVideogIAlus(boolean z2, Continuation<? super Result<Boolean>> continuation);

    /* JADX INFO: renamed from: stopVideo-IoAF18A, reason: not valid java name */
    Object mo20840stopVideoIoAF18A(Continuation<? super Result<RecordingResult>> continuation);

    /* JADX INFO: renamed from: takePicture-IoAF18A, reason: not valid java name */
    Object mo20841takePictureIoAF18A(Continuation<? super Result<? extends File>> continuation);
}
