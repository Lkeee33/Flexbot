package com.amazon.rabbit.android.motivation.data.model;

import com.amazon.rabbit.android.guidance.MediaType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ElementType.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/motivation/data/model/ElementType;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "TEXT", MediaType.IMAGE, "ALERT", "GENERIC_CARD", "STREAK", "IMPROVEMENT", "ACHIEVEMENT", "PROMOTION", "TOAST", "FLEXIBLE_SPACE", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ElementType {
    TEXT("TEXT"),
    IMAGE(MediaType.IMAGE),
    ALERT("ALERT"),
    GENERIC_CARD("TEMPLATE_1"),
    STREAK("STREAK"),
    IMPROVEMENT("IMPROVEMENT"),
    ACHIEVEMENT("ACHIEVEMENT"),
    PROMOTION("PROMOTION"),
    TOAST("TOAST"),
    FLEXIBLE_SPACE("FLEXIBLE_SPACE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String id;

    ElementType(String str) {
        this.id = str;
    }

    public static EnumEntries<ElementType> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }
}
