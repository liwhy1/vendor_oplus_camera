package android.content.res;

import oplus.content.res.OplusExtraConfiguration;

public class OplusBaseConfiguration {

    public OplusExtraConfiguration mOplusExtraConfiguration;

    public OplusBaseConfiguration() {
        mOplusExtraConfiguration = new OplusExtraConfiguration();
    }

    public OplusExtraConfiguration getOplusExtraConfiguration() {
        return mOplusExtraConfiguration;
    }
}
