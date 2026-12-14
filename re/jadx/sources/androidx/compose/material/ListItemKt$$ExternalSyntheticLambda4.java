package androidx.compose.material;

import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import aws.smithy.kotlin.runtime.serde.json.JsonDeserializer;
import com.amazon.rabbit.remoteconfig.evaluator.RuleBasedEvaluator;
import com.withpersona.sdk2.inquiry.steps.ui.components.VerifyPersonaButtonComponent;
import com.withpersona.sdk2.inquiry.ui.UiScreenRunner;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlinx.serialization.json.JsonBuilder;
import org.koin.core.definition.BeanDefinition;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ListItemKt$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ListItemKt.ListItem$lambda$0$0((SemanticsPropertyReceiver) obj);
            case 1:
                return Boolean.valueOf(androidx.compose.foundation.gestures.AnchoredDraggableKt.AlwaysDrag$lambda$0((PointerType) obj));
            case 2:
                return Boolean.valueOf(androidx.compose.material3.DrawerState._init_$lambda$0((androidx.compose.material3.DrawerValue) obj));
            case 3:
                return Long.valueOf(JsonDeserializer.deserializeLong$lambda$3((String) obj));
            case 4:
                return RuleBasedEvaluator.json$lambda$0((JsonBuilder) obj);
            case 5:
                return UiScreenRunner.onVerifyPersonaClick$lambda$5((VerifyPersonaButtonComponent) obj);
            default:
                return BeanDefinition.toString$lambda$1$lambda$0((KClass) obj);
        }
    }
}
