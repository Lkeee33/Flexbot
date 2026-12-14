package com.amazon.rabbit.remoteconfig.evaluator.parser;

import com.amazon.rabbit.remoteconfig.evaluator.model.FeatureFlag;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConfigParser.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/remoteconfig/evaluator/parser/ConfigParser;", "", "parse", "", "Lcom/amazon/rabbit/remoteconfig/evaluator/model/FeatureFlag;", "rawJson", "", "", "appVersion", "appconfig-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConfigParser {

    /* JADX INFO: compiled from: ConfigParser.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ List parse$default(ConfigParser configParser, Map map, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parse");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return configParser.parse(map, str);
    }

    List<FeatureFlag> parse(Map<String, ? extends Object> rawJson, String appVersion);
}
