package com.oplus.media;

import java.io.FileDescriptor;

public class OplusHeifWriter {

    public OplusHeifWriter() {}

    public boolean createPrimaryImage(int width, int height, int format, int maxImages,
            int usage, int quality, int extra) {
        return false;
    }

    public boolean processPrimaryImage(byte[] primary, byte[] secondary, FileDescriptor fd) {
        return false;
    }
}
