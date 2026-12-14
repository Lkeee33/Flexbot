package com.amazon.rabbit.remoteconfig.evaluator;

import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConfigEvaluator.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H&J(\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/evaluator/ConfigEvaluator;", "", "evaluatorId", "", "getEvaluatorId", "()Ljava/lang/String;", "load", "", "configBytes", "", "appVersion", "evaluate", "", "context", "validate", "Lcom/amazon/rabbit/remoteconfig/evaluator/ValidationResult;", "getAllDefinedKeys", "", "appconfig-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConfigEvaluator {

    /* JADX INFO: compiled from: ConfigEvaluator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void load$default(ConfigEvaluator configEvaluator, byte[] bArr, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        configEvaluator.load(bArr, str);
    }

    Map<String, String> evaluate(Map<String, String> context);

    Set<String> getAllDefinedKeys();

    String getEvaluatorId();

    void load(byte[] configBytes, String appVersion);

    ValidationResult validate(byte[] configBytes);
}
