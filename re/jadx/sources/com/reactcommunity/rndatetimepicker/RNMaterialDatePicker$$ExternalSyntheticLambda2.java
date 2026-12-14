package com.reactcommunity.rndatetimepicker;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.google.android.material.datepicker.MaterialDatePicker;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes17.dex */
public final /* synthetic */ class RNMaterialDatePicker$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ MaterialDatePicker f$0;
    public final /* synthetic */ RNDate f$1;
    public final /* synthetic */ RNMaterialDatePicker f$2;
    public final /* synthetic */ LiveData f$3;
    public final /* synthetic */ AppCompatActivity f$4;

    public /* synthetic */ RNMaterialDatePicker$$ExternalSyntheticLambda2(MaterialDatePicker materialDatePicker, RNDate rNDate, RNMaterialDatePicker rNMaterialDatePicker, LiveData liveData, AppCompatActivity appCompatActivity) {
        this.f$0 = materialDatePicker;
        this.f$1 = rNDate;
        this.f$2 = rNMaterialDatePicker;
        this.f$3 = liveData;
        this.f$4 = appCompatActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return RNMaterialDatePicker.setYearPickerFirst$lambda$0$0(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (LifecycleOwner) obj);
    }
}
