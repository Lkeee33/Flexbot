package coil3;

import android.view.View;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.aead.AesEaxProtoSerialization;
import com.google.crypto.tink.internal.KeyParser;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.internal.Serialization;
import com.squareup.workflow1.ui.ViewRegistryKt$buildView$1$2$1;
import com.squareup.workflow1.ui.ViewStarter;
import com.squareup.workflow1.ui.WorkflowViewStub;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class EventListener$Factory$$ExternalSyntheticLambda0 implements EventListener.Factory, KeyParser.KeyParsingFunction, ViewStarter {
    public static String m(int i2, int i3, String str, String str2) {
        return str + i2 + str2 + i3;
    }

    @Override // com.google.crypto.tink.internal.KeyParser.KeyParsingFunction
    public Key parseKey(Serialization serialization, SecretKeyAccess secretKeyAccess) {
        return AesEaxProtoSerialization.parseKey((ProtoKeySerialization) serialization, secretKeyAccess);
    }

    @Override // com.squareup.workflow1.ui.ViewStarter
    public void startView(View view, ViewRegistryKt$buildView$1$2$1.AnonymousClass1 anonymousClass1) {
        WorkflowViewStub.m20793update$lambda4(view, anonymousClass1);
    }
}
