package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes22.dex */
@CheckReturnValue
interface MessageInfo {
    MessageLite getDefaultInstance();

    ProtoSyntax getSyntax();

    boolean isMessageSetWireFormat();
}
