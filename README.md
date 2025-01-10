# Setup

Initialize build folder with the following command to use configuration files from custom layer:

`yocto/ $ TEMPLATECONF=meta-cubietruck_plus/conf/templates/default . poky/oe-init-build-env build-try-default`

# Build

`build/ $ bitbake core-image-minimal`

# Image creation

`build/ $ wic create sunxi-sdcard-image -e core-image-minimal`

# Write image to SD-Card

`build/ $ sudo dd if=sunxi-sdcard-image.wks-<timestamp>-mmcblk0.direct of=<sdcard> && sync`
