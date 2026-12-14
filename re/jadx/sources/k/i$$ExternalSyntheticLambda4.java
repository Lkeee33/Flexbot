package k;

import android.content.Context;
import aws.smithy.kotlin.runtime.http.auth.AwsHttpSigner;
import com.amazon.flex.scheduling.offers.offerdetails.OfferDetailsAdapter;
import com.amazon.lastmile.mobile.workflow.WorkflowComposableKt;
import com.amazon.rabbit.platform.tasks.presenter.ExtensionsKt;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import org.koin.core.definition.BeanDefinition;
import software.amazon.app.platform.presenter.BaseModel;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class i$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ i$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return AbstractC3563i.b((BeanDefinition) obj);
            case 1:
                return Boolean.valueOf(AwsHttpSigner.Config.shouldSignHeader$lambda$0((String) obj));
            case 2:
                return OfferDetailsAdapter.getPrimaryButtonTextProvider$lambda$0((Context) obj);
            case 3:
                return WorkflowComposableKt.WorkflowComposable$lambda$0$0((Result) obj);
            default:
                return ExtensionsKt.buildPresenterAdapter$lambda$1((BaseModel) obj);
        }
    }
}
