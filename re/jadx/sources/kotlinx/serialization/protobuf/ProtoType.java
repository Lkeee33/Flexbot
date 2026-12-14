package kotlinx.serialization.protobuf;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: ProtoTypes.kt */
/* JADX INFO: loaded from: classes20.dex */
@Target({})
@Retention(RetentionPolicy.RUNTIME)
public @interface ProtoType {
    ProtoIntegerType type();
}
