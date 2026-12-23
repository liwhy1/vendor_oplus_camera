#!/bin/bash

# The camera boot jars (oplus-fwk-ext and oplus-support-wrapper) define
# classes in the oplus.* and com.oplus.* packages.
ALLOW_LIST=build/soong/scripts/check_boot_jars/package_allowed_list.txt
for PKG in 'com\.oplus\..*' 'oplus\..*'; do
    if ! grep -Fxq "$PKG" "$ALLOW_LIST"; then
        echo "$PKG" >> "$ALLOW_LIST"
        echo "Added $PKG to $ALLOW_LIST."
    fi
done
