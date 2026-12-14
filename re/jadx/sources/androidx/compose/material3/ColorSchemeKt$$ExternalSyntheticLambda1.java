package androidx.compose.material3;

import com.amazon.lastmile.itinerary.models.ItemQuestions;
import com.amazon.lastmile.itinerary.models.RawOperatorPackageNoteDetailsData;
import com.amazon.location.mock.LocationSystemStatusManager;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.widgets.homescreen.String0_commonMainKt;
import com.amplifyframework.api.aws.AWSApiSchemaRegistry;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class ColorSchemeKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ColorSchemeKt$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(ColorSchemeKt.LocalTonalElevationEnabled$lambda$2());
            case 1:
                return File.separator;
            case 2:
                return ItemQuestions._childSerializers$_anonymous_();
            case 3:
                return RawOperatorPackageNoteDetailsData._childSerializers$_anonymous_();
            case 4:
                return LocationSystemStatusManager.stopSystemStatusNotifications$lambda$0$2();
            case 5:
                return Integer.valueOf(com.amazon.rabbit.android.accessinformation.R.drawable.amazon_access_ftux_illustration_indigo);
            case 6:
                return Drawable0_commonMainKt.ic_dvcr_driver_side_default_delegate$lambda$0();
            case 7:
                return String0_commonMainKt.connected_vehicle_delegate$lambda$0();
            default:
                return AWSApiSchemaRegistry.modelSchemaMap_delegate$lambda$0();
        }
    }
}
