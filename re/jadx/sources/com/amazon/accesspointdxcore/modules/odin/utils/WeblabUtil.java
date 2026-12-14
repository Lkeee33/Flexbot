package com.amazon.accesspointdxcore.modules.odin.utils;

import com.amazon.accesspointdx.common.interfaces.WeblabProvider;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
public class WeblabUtil {
    private final WeblabProvider weblabProvider;

    @Inject
    public WeblabUtil(WeblabProvider weblabProvider) {
        this.weblabProvider = weblabProvider;
    }

    public WeblabProvider.Treatment getTreatmentOrDefault(String str) {
        if (str == null) {
            throw new NullPointerException("weblabName is marked non-null but is null");
        }
        try {
            return this.weblabProvider.getTreatment(str) != null ? this.weblabProvider.getTreatment(str) : WeblabProvider.Treatment.C;
        } catch (Exception unused) {
            return WeblabProvider.Treatment.C;
        }
    }
}
