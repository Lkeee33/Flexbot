package com.amazon.rabbit.instruction.client.kotlin.infrastructure;

import com.amazon.rabbit.android.dvic.business.photostore.PhotoHTTPURLNetworking;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RequestMethod.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/instruction/client/kotlin/infrastructure/RequestMethod;", "", "<init>", "(Ljava/lang/String;I)V", "GET", "DELETE", "HEAD", "OPTIONS", "PATCH", "POST", PhotoHTTPURLNetworking.UPLOAD_REQUEST_METHOD, "RabbitInstructionServiceClient-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RequestMethod {
    GET,
    DELETE,
    HEAD,
    OPTIONS,
    PATCH,
    POST,
    PUT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<RequestMethod> getEntries() {
        return $ENTRIES;
    }
}
