package com.mrousavy.camera.react;

import androidx.camera.view.PreviewView;
import com.squareup.workflow1.StatefulWorkflow;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.selfie.SelfieWorkflow;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class CameraView$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ CameraView$$ExternalSyntheticLambda1(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return CameraView.createPreviewView$lambda$0$0((Ref$BooleanRef) this.f$0, (CameraView) this.f$1, (PreviewView.StreamState) obj);
            default:
                return SelfieWorkflow.renderSubmit$lambda$114$lambda$112((SelfieWorkflow) this.f$0, (StatefulWorkflow.RenderContext) this.f$1, (WorkflowAction.Updater) obj);
        }
    }
}
