package com.amazon.meridian.compose.formfield;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MeridianFormField.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/meridian/compose/formfield/MeridianFormField;", "", "<init>", "()V", "Size", "compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MeridianFormField {
    public static final int $stable = 0;
    public static final MeridianFormField INSTANCE = new MeridianFormField();

    /* JADX INFO: compiled from: MeridianFormField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/meridian/compose/formfield/MeridianFormField$Size;", "", "<init>", "(Ljava/lang/String;I)V", "Medium", "Large", "Xlarge", "compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum Size {
        Medium,
        Large,
        Xlarge;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Size> getEntries() {
            return $ENTRIES;
        }
    }

    private MeridianFormField() {
    }
}
