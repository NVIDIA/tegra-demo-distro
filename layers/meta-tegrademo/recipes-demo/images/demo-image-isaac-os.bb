require demo-image-holoscan.bb

SUMMARY = "NVIDIA Isaac OS demonstration image"
DESCRIPTION = "Headless Holoscan demonstration image with Isaac OS applications and tests."

REQUIRED_DISTRO_FEATURES:append = " systemd"

SYSTEMD_DEFAULT_TARGET = "multi-user.target"

CORE_IMAGE_BASE_INSTALL += " \
    isaac-os \
    nsight-systems \
    ${@bb.utils.contains('DISTRO_FEATURES', 'ptest', 'isaac-os-ptest', '', d)} \
    tegra-tools-jetson-clocks \
    kernel-module-cdc-acm \
    kernel-module-ftdi-sio \
    kernel-module-cp210x \
"

# This profile assumes the T5000's 14-core CPU layout.
CORE_IMAGE_BASE_INSTALL:append:jetson-agx-thor-devkit = " isaac-os-host-tuning"
