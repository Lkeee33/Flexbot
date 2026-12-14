package kotlin.time;

import com.amazon.eva.core.secsv2.SecsV2HttpClientImpl;
import com.amazon.geospatial.itinerary.persistence.MultiPolygonSerializer;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.mobile.attestation.KeyStoreKt;
import com.amazon.rabbit.android.dvic.business.photostore.PhotoHTTPURLNetworking;
import com.amazon.rabbit.dvic.kmp.impl.certifyrepairs.manual.ManualCertifyConfirmModalKt;
import com.amazon.rabbit.dvic.kmp.impl.certifyrepairs.manual.ManualCertifyRepairsPresenter;
import com.amazon.rabbit.platform.data.SQLDatabaseStorageImpl;
import com.amazon.rabbit.remoteconfig.dao.ConfigQueries;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonBuilder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class InstantKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ InstantKt$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(InstantKt.parseIso$lambda$4(((Character) obj).charValue()));
            case 1:
                return SecsV2HttpClientImpl.httpClient$lambda$0$0$0((JsonBuilder) obj);
            case 2:
                return MultiPolygonSerializer.coordinatesToWkt$lambda$0((List) obj);
            case 3:
                return ItineraryQueries.addSubstopPosition$lambda$1((Function1) obj);
            case 4:
                return KeyStoreKt.retry$lambda$1(((Integer) obj).intValue());
            case 5:
                return PhotoHTTPURLNetworking.uploadConnectionFactory$lambda$0((String) obj);
            case 6:
                return ManualCertifyConfirmModalKt.ManualCertifyConfirmModal$lambda$0$0((ManualCertifyRepairsPresenter.Model.Event) obj);
            case 7:
                return SQLDatabaseStorageImpl.deleteRecords$lambda$0$0((String) obj);
            default:
                return ConfigQueries.insertConfigCacheEntry$lambda$1((Function1) obj);
        }
    }
}
