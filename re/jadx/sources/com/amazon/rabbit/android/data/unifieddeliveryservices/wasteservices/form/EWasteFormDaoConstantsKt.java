package com.amazon.rabbit.android.data.unifieddeliveryservices.wasteservices.form;

import kotlin.Metadata;

/* JADX INFO: compiled from: EWasteFormDaoConstants.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b\"\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"EWASTE_FORM_DB_NAME", "", "EWASTE_FORM_DATA_TABLE", "COL_PRIMARY_KEY", "COL_DATA", "EWASTE_FORM_DATA_COLUMNS", "", "getEWASTE_FORM_DATA_COLUMNS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "EWASTE_FORM_DATABASE_VERSION", "", "EWASTE_FORM_DATABASE_SCHEMA", "RabbitAndroidFramework_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EWasteFormDaoConstantsKt {
    public static final String COL_DATA = "data";
    public static final String COL_PRIMARY_KEY = "primarykey";
    public static final String EWASTE_FORM_DATABASE_SCHEMA = "ewasteformdb_schema.sql";
    public static final int EWASTE_FORM_DATABASE_VERSION = 1;
    private static final String[] EWASTE_FORM_DATA_COLUMNS = {"primarykey", "data"};
    public static final String EWASTE_FORM_DATA_TABLE = "ewasteformdata";
    public static final String EWASTE_FORM_DB_NAME = "ewasteformdb";

    public static final String[] getEWASTE_FORM_DATA_COLUMNS() {
        return EWASTE_FORM_DATA_COLUMNS;
    }
}
