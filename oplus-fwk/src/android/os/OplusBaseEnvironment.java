package android.os;

import java.io.File;

public class OplusBaseEnvironment {

    public static final boolean NOT_ALLOW_EXT4_ACCESS = true;

    public OplusBaseEnvironment() {}

    public static File getOplusCustomDirectory() {
        return new File("/my_company");
    }

    public static File getOplusEngineerDirectory() {
        return new File("/oplus_engineering");
    }

    public static File getOplusProductDirectory() {
        return new File("/oplus_product");
    }

    public static File getOplusVersionDirectory() {
        return new File("/oplus_version");
    }
}
