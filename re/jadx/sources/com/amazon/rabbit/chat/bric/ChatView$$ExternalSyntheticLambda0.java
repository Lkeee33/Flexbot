package com.amazon.rabbit.chat.bric;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt;
import androidx.compose.ui.unit.Density;
import com.amazon.mobile.attestation.AttestationHttpInterceptorKt;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.serviceschecklist.ServicesChecklistTreeGenerator;
import com.amazon.rabbit.android.data.unifieddeliveryservices.DeliveryService;
import com.amazon.rabbit.android.googleplayservices.UpdateAPKGooglePlayActivity;
import com.amazon.rabbit.android.pod.pond.CheckPhotoOnNonDeliveryEnabledTaskHandlerInteractor;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.mrousavy.camera.core.CameraConfiguration;
import com.mrousavy.camera.core.CameraSession_ConfigurationKt;
import com.mrousavy.camera.core.types.CameraDeviceFormat;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ChatView$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ChatView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return ChatView.initializeAdapter$lambda$0((ChatView) obj2, (String) obj);
            case 1:
                return TextFieldSelectionManager_androidKt.textFieldMagnifier$lambda$0$4$0$0((Function0) obj2, (Density) obj);
            case 2:
                return AttestationHttpInterceptorKt.AnonymousClass2.processRequest$lambda$2$1$0((Ref$IntRef) obj2, ((Integer) obj).intValue());
            case 3:
                return ServicesChecklistTreeGenerator.createDeliveryServicesNode$lambda$0((ServicesChecklistTreeGenerator) obj2, (DeliveryService) obj);
            case 4:
                return UpdateAPKGooglePlayActivity.checkAppUpdateStatus$lambda$0((UpdateAPKGooglePlayActivity) obj2, (AppUpdateInfo) obj);
            case 5:
                return CheckPhotoOnNonDeliveryEnabledTaskHandlerInteractor.checkPhotoEnabled$lambda$6((CheckPhotoOnNonDeliveryEnabledTaskHandlerInteractor) obj2, ((Boolean) obj).booleanValue());
            case 6:
                return Boolean.valueOf(CameraSession_ConfigurationKt.configureOutputs$lambda$3$0((CameraConfiguration) obj2, (CameraDeviceFormat) obj));
            default:
                return ProtoBufSchemaGenerator.generateMessageField$lambda$13((ProtoBufSchemaGenerator.TypeDefinition) obj2, ((Integer) obj).intValue());
        }
    }
}
