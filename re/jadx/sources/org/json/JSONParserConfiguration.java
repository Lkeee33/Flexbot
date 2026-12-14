package org.json;

/* JADX INFO: loaded from: classes21.dex */
public class JSONParserConfiguration extends ParserConfiguration {
    @Override // org.json.ParserConfiguration
    public JSONParserConfiguration clone() {
        return new JSONParserConfiguration();
    }

    @Override // org.json.ParserConfiguration
    public JSONParserConfiguration withMaxNestingDepth(int i2) {
        return (JSONParserConfiguration) super.withMaxNestingDepth(i2);
    }
}
