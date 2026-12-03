# Holoscan SDK for NVIDIA Tegra (Jetson) platforms

This dynamic layer provides `packagegroup-demo-holoscan`, which
`demo-image-holoscan` installs:

| package | contents |
|---|---|
| `packagegroup-demo-holoscan` | the [Holoscan SDK](https://github.com/nvidia-holoscan/holoscan-sdk), its Python bindings and Holoscan Camera |
| `packagegroup-demo-holoscan-tests` | their examples, benchmarks and ptests |

meta-tegra-community only provides the Holoscan recipes when the
[meta-iceoryx2](https://github.com/nvidia-holoscan/meta-iceoryx2) layer
is in the build, so `demo-image-holoscan` is skipped without that layer.

## Build with tegra-demo-distro

From the distro checkout's root, initialize the pinned submodules and
check out the provider layer for Holoscan 5.1:

```sh
git submodule update --init --recursive && (
    cd repos &&
    git clone --branch holoscan-sdk-5.1.0 --single-branch \
        https://github.com/nvidia-holoscan/meta-iceoryx2 &&
    cd ../layers &&
    ln -s ../repos/meta-iceoryx2
)
```

For a validation candidate, use the provider repository and tag specified
in its QA plan.

Configure and build the image for Jetson AGX Thor:

```sh
. ./setup-env --machine jetson-agx-thor-devkit \
    --distro tegrademo-extended build-holoscan-5.1
bitbake-layers add-layer ../layers/meta-iceoryx2
bitbake demo-image-holoscan
```

See the community-layer README at
`repos/meta-tegra-community/dynamic-layers/meta-iceoryx2/README.md` for
ptest configuration and target-side validation.

## Isaac OS benchmark host configuration

`demo-image-isaac-os` adds Isaac OS applications and target tests to the
Holoscan image. On `jetson-agx-thor-devkit` (T5000), it includes
`isaac-os-host-tuning` by default. Other machines retain their existing
package selection.

The Isaac OS image boots to `multi-user.target` by default. Desktop
packages remain installed; start `xserver-nodm.service` when graphical
tests are needed. Other image recipes keep their existing default targets.

Follow the community layer's [Isaac OS host optimization instructions](../../../../repos/meta-tegra-community/dynamic-layers/meta-iceoryx2/recipes-isaac-os/README.md#host-optimization-for-agx-thor-t5000)
for the exact `local.conf` settings, the included `isaac-os-host-tuning`
package, and user verification or corrective steps after flashing.
Keep those settings in a dedicated benchmark build directory because the
kernel arguments and power-mode defaults also affect other images built there.

## SDK

The standard SDK of the image cross-builds Holoscan applications:

```
bitbake demo-image-holoscan -c populate_sdk
```

Install it from `tmp/deploy/sdk/`, source its `environment-setup-*`
script, and configure an application with CMake against the Holoscan
package in the SDK sysroot. `packagegroup-demo-holoscan-tests` and
Jetson IO are not part of the SDK.
