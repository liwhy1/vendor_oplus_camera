#
# SPDX-FileCopyrightText: The LineageOS Project
# SPDX-License-Identifier: Apache-2.0
#

from extract_utils.main import (
    ExtractUtils,
    ExtractUtilsModule,
)
from extract_utils.fixups_blob import (
    blob_fixup,
    blob_fixups_user_type,
)
from extract_utils.fixups_lib import (
    lib_fixups,
    lib_fixups_user_type,
)

namespace_imports = [
]

def lib_fixup_odm_suffix(lib: str, partition: str, *args, **kwargs):
    return f'{lib}_{partition}' if partition == 'odm' else None

lib_fixups: lib_fixups_user_type = {
    **lib_fixups,
    (
        'libVDBlurless',
        'libadsprpc',
        'libneuron_runtime',
        'libYTCommon',
    ): lib_fixup_odm_suffix,
}

blob_fixups: blob_fixups_user_type = {
    ('odm/lib64/libCOppLceTonemapAPI.so',
    'odm/lib64/libadsprpc.so',
    'odm/lib64/libYTCommon_odm.so',
    'vendor/lib64/libadsprpc.so',
    'vendor/lib64/libcdsprpc.so'): blob_fixup()
        .replace_needed('libstdc++.so', 'libstdc++_vendor.so'),
    'odm/lib64/liboplusblur_capture_api.so': blob_fixup()
        .sig_replace('68 7E 14 1B 00 7D 40 93', '68 7E 14 1B 00 01 01 91')
        .sig_replace('00 7D 09 9B', '00 25 09 9B'),
    ('odm/lib64/libAncHumBokehPost.so',
    'odm/lib64/libAncHumBokeh.so',
    'odm/lib64/libAncHumVideoBasePost.so',
    'odm/lib64/libAncHumVideoBase.so'): blob_fixup()
        .clear_symbol_version('AHardwareBuffer_allocate')
        .clear_symbol_version('AHardwareBuffer_lock')
        .clear_symbol_version('AHardwareBuffer_release')
        .clear_symbol_version('AHardwareBuffer_unlock'),
    ('system_ext/lib64/libapuwareutils_v2.mtk.so',
    'system_ext/lib64/libcsextimpl.so',
    'system_ext/lib64/liboplus_10bitHeif.so',
    'system_ext/lib64/liboplusheifwriter.so',
    'system_ext/lib64/libsingle_camera_bokeh_native.so'): blob_fixup()
        .clear_symbol_version('ANativeWindow_setBuffersGeometry')
        .clear_symbol_version('ANativeWindowBuffer_getHardwareBuffer')
        .clear_symbol_version('AHardwareBuffer_getNativeHandle')
        .clear_symbol_version('AHardwareBuffer_describe')
        .clear_symbol_version('AHardwareBuffer_acquire')
        .clear_symbol_version('AHardwareBuffer_allocate')
        .clear_symbol_version('AHardwareBuffer_lock')
        .clear_symbol_version('AHardwareBuffer_release')
        .clear_symbol_version('AHardwareBuffer_unlock'),
}  # fmt: skip

module = ExtractUtilsModule(
    'camera',
    'oplus',
    namespace_imports=namespace_imports,
    blob_fixups=blob_fixups,
)

if __name__ == '__main__':
    utils = ExtractUtils.device(module)
    utils.run()
