package com.amazon.accesspointdx.common.interfaces;

/* JADX INFO: loaded from: classes22.dex */
public interface WeblabProvider {

    public enum Treatment {
        C,
        T1,
        T2,
        T3,
        T4
    }

    Treatment getTreatment(String str);
}
