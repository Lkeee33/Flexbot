package com.google.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes15.dex */
public final class OneofInfo {
    public final Field caseField;
    public final Field valueField;

    public OneofInfo(Field field, Field field2) {
        this.caseField = field;
        this.valueField = field2;
    }
}
