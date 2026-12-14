package com.amazon.rabbit.android.business.weblabs;

/* JADX INFO: loaded from: classes28.dex */
public interface WeblabId {
    public static final String TREATMENT_CONTROL = "C";
    public static final String TREATMENT_EIGHTH_VARIATION = "T8";
    public static final String TREATMENT_FIFTH_VARIATION = "T5";
    public static final String TREATMENT_FIRST_VARIATION = "T1";
    public static final String TREATMENT_FOURTH_VARIATION = "T4";
    public static final String TREATMENT_SECOND_VARIATION = "T2";
    public static final String TREATMENT_SEVENTH_VARIATION = "T7";
    public static final String TREATMENT_SIXTH_VARIATION = "T6";
    public static final String TREATMENT_THIRD_VARIATION = "T3";

    String getDefaultTreatment();

    String getName();

    String getTag();

    WeblabClientType getType();
}
