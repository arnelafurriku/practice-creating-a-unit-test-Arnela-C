package org.example;

public class ConsentCodeUtil {

    public String baseCodeFromVersionCode(String versionCode) {
        if (versionCode == null || versionCode.isBlank()) {
            throw new IllegalArgumentException("versionCode must not be null/blank");
        }

        int lastDot = versionCode.lastIndexOf('.');
        if (lastDot == -1) {
            return versionCode;
        }

        // if dot is the last char like "DOC." -> treat as invalid
        if (lastDot == versionCode.length() - 1) {
            throw new IllegalArgumentException("versionCode must not end with '.'");
        }

        return versionCode.substring(0, lastDot);
    }
}