package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform;

import com.amazon.rabbit.android.data.unifieddeliveryservices.wasteservices.form.EWasteFormDao;
import dagger.internal.Binding;
import dagger.internal.Linker;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes27.dex */
public final class WasteFormDataManager$$InjectAdapter extends Binding<WasteFormDataManager> implements Provider<WasteFormDataManager> {
    private Binding<EWasteFormDao> eWasteFormDao;

    public WasteFormDataManager$$InjectAdapter() {
        super("com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.WasteFormDataManager", "members/com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.util.wasteform.WasteFormDataManager", false, WasteFormDataManager.class);
    }

    @Override // dagger.internal.Binding
    public void attach(Linker linker) {
        this.eWasteFormDao = linker.requestBinding("com.amazon.rabbit.android.data.unifieddeliveryservices.wasteservices.form.EWasteFormDao", WasteFormDataManager.class, WasteFormDataManager$$InjectAdapter.class.getClassLoader());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public WasteFormDataManager get() {
        return new WasteFormDataManager(this.eWasteFormDao.get());
    }

    @Override // dagger.internal.Binding
    public void getDependencies(Set<Binding<?>> set, Set<Binding<?>> set2) {
        set.add(this.eWasteFormDao);
    }
}
