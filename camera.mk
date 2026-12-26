#
# SPDX-FileCopyrightText: The LineageOS Project
# SPDX-License-Identifier: Apache-2.0
#

OPLUS_PATH := vendor/oplus/camera

# Oplus packages
PRODUCT_PACKAGES += \
    oplus-fwk-ext \
    oplus-support-wrapper \
    orms_core_config \
    OplusCamera \
    OplusGallery \
    OplusAppPlatform

PRODUCT_BOOT_JARS += \
    oplus-fwk-ext \
    oplus-support-wrapper

TARGET_USES_OPLUS_CAMERA := true

BOARD_ROOT_EXTRA_SYMLINKS += /odm:/data/user/0/com.oplus.camera/files/odm

OPLUS_CAMERA_PROPERTIES := \
    ro.oplus.system.camera.flashlight=com.oplus.motor.flashlight \
    ro.oplus.camera.video_beauty.prefix=oplus.video.beauty. \
    persist.vendor.camera.privapp.list=com.oplus.camera \
    persist.sys.assert.panic=true \
    persist.log.tag.VendorTagDescriptor=S \
    persist.log.tag.OCAM_Util=S

PRODUCT_VENDOR_PROPERTIES += $(OPLUS_CAMERA_PROPERTIES)
PRODUCT_PRODUCT_PROPERTIES += $(OPLUS_CAMERA_PROPERTIES)

# Sepolicy
include vendor/oplus/camera/sepolicy/SEPolicy.mk

# Inherit from vendor blobs
$(call inherit-product, vendor/oplus/camera/camera-vendor.mk)
