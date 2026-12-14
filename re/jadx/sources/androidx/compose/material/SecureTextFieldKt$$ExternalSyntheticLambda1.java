package androidx.compose.material;

import android.content.Context;
import androidx.compose.material.pullrefresh.PullRefreshIndicatorKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import aws.smithy.kotlin.runtime.http.config.HttpEngineConfig;
import aws.smithy.kotlin.runtime.http.engine.HttpClientEngineConfig;
import com.amazon.flex.scheduling.offers.offerdetails.OfferDetailsAdapter;
import com.amazon.lastmile.itinerary.models.utils.ItinerarySerializationUtils;
import com.amazon.rabbit.platform.tasks.presenter.MoleculePresenterAdapterBuilder;
import com.amazon.safeguard.enforcementprovider.eva.EVAEnforcementFetcherImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonBuilder;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.scope.Scope;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SecureTextFieldKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SecureTextFieldKt$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SecureTextFieldKt.OutlinedSecureTextField_0vce7ms$lambda$2$0((SemanticsPropertyReceiver) obj);
            case 1:
                return PullRefreshIndicatorKt.CircularArrowIndicator_iJQMabo$lambda$3$0((SemanticsPropertyReceiver) obj);
            case 2:
                return HttpEngineConfig.Builder.httpClient$lambda$1((HttpClientEngineConfig.Builder) obj);
            case 3:
                return OfferDetailsAdapter.getPrimaryButtonTextProvider$lambda$2((Context) obj);
            case 4:
                return ItinerarySerializationUtils.dataModelKotlinxJson$lambda$0((JsonBuilder) obj);
            case 5:
                return MoleculePresenterAdapterBuilder.build$lambda$0((BaseModel) obj);
            default:
                return EVAEnforcementFetcherImpl.evaConsumer$lambda$0((Scope) obj);
        }
    }
}
