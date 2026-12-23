package com.oplus.orms.info;

public class OrmsNotifyParam {

    public int msgSrc;
    public int msgType;
    public int param1;
    public int param2;
    public int param3;
    public String param4;

    public OrmsNotifyParam() {}

    public OrmsNotifyParam(int msgSrc, int msgType) {
        this.msgSrc = msgSrc;
        this.msgType = msgType;
    }

    public OrmsNotifyParam(int msgSrc, int msgType, int param1, int param2, int param3,
            String param4) {
        this.msgSrc = msgSrc;
        this.msgType = msgType;
        this.param1 = param1;
        this.param2 = param2;
        this.param3 = param3;
        this.param4 = param4;
    }
}
