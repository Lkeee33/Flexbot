package com.amazon.geospatial.offline.cellbased.monitor.util;

import dagger.internal.Binding;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes24.dex */
public final class CellsCalculatorUtil$$InjectAdapter extends Binding<CellsCalculatorUtil> implements Provider<CellsCalculatorUtil> {
    public CellsCalculatorUtil$$InjectAdapter() {
        super("com.amazon.geospatial.offline.cellbased.monitor.util.CellsCalculatorUtil", "members/com.amazon.geospatial.offline.cellbased.monitor.util.CellsCalculatorUtil", false, CellsCalculatorUtil.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // dagger.internal.Binding, javax.inject.Provider
    public CellsCalculatorUtil get() {
        return new CellsCalculatorUtil();
    }
}
