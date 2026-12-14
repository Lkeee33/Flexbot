package com.reactcommunity.rndatetimepicker;

import android.view.View;
import com.amazon.location.engine.source.fusion.LocationFusionStrategy;
import com.amazon.location.engine.source.fusion.WeightedScoreStrategy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class RNMaterialDatePicker$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ String f$0;

    public /* synthetic */ RNMaterialDatePicker$$ExternalSyntheticLambda1(String str, int i2) {
        this.$r8$classId = i2;
        this.f$0 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean yearPickerFirst$lambda$0$0$0$0;
        int i2 = this.$r8$classId;
        String str = this.f$0;
        switch (i2) {
            case 0:
                yearPickerFirst$lambda$0$0$0$0 = RNMaterialDatePicker.setYearPickerFirst$lambda$0$0$0$0(str, (View) obj);
                break;
            default:
                yearPickerFirst$lambda$0$0$0$0 = WeightedScoreStrategy.evaluate$lambda$0(str, (LocationFusionStrategy.ProviderSnapshot) obj);
                break;
        }
        return Boolean.valueOf(yearPickerFirst$lambda$0$0$0$0);
    }
}
