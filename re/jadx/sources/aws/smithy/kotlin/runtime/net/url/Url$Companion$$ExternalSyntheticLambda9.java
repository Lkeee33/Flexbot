package aws.smithy.kotlin.runtime.net.url;

import app.cash.sqldelight.db.SqlCursor;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function9;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class Url$Companion$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ Url$Companion$$ExternalSyntheticLambda9(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Url.Companion.parse$lambda$11$lambda$6$lambda$5((Url.Builder) this.f$0, (UrlEncoding) this.f$1, (String) obj);
            default:
                return ItineraryQueries.getStopsByIds$lambda$0((Function9) this.f$0, (ItineraryQueries) this.f$1, (SqlCursor) obj);
        }
    }
}
