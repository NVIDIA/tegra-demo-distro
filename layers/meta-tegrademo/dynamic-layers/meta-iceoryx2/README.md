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

## SDK

The standard SDK of the image cross-builds Holoscan applications:

```
bitbake demo-image-holoscan -c populate_sdk
```

Install it from `tmp/deploy/sdk/`, source its `environment-setup-*`
script, and configure an application with CMake against the Holoscan
package in the SDK sysroot. `packagegroup-demo-holoscan-tests` and
Jetson IO are not part of the SDK.
