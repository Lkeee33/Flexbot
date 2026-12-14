package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import aws.smithy.kotlin.runtime.net.url.Url;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.rabbit.android.polaroid.attributes.PhotoAttributeManagerImpl;
import com.amazon.rabbit.lmp.earnings.data.ItemizedEarningsDataProviderFactory;
import com.amazon.rabbit.lmp.earnings.gateway.models.GetEarningsForInvoiceResponse;
import com.amazon.rabbit.platform.data.SQLDatabaseStorageImpl;
import com.amplifyframework.predictions.aws.service.AWSTranslateService;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SheetState$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ SheetState$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(SheetState._init_$lambda$0((SheetValue) obj));
            case 1:
                return androidx.compose.material.ExposedDropdownMenuDefaults.TrailingIcon$lambda$1$0((SemanticsPropertyReceiver) obj);
            case 2:
                return Url.copy$lambda$3((Url.Builder) obj);
            case 3:
                return ItineraryQueries.clearSubstops$lambda$0((Function1) obj);
            case 4:
                return PhotoAttributeManagerImpl.recordAvailablePhotos$lambda$0((String) obj);
            case 5:
                return ItemizedEarningsDataProviderFactory.ItemizedEarningsDataProvider.loadData$lambda$1((GetEarningsForInvoiceResponse) obj);
            case 6:
                return SQLDatabaseStorageImpl.createNewColumns$lambda$0$0((SQLDatabaseStorageImpl.TableColumn) obj);
            default:
                return AWSTranslateService.translate$lambda$1((Throwable) obj);
        }
    }
}
