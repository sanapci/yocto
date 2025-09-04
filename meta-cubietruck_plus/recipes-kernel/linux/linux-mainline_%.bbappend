FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += " \
        file://0001-dts-allwinner-cubietruck-plus-Enforce-consistent-MMC.patch \
        file://ap6330.cfg \
        file://usb3530.cfg \
        file://krnl_dbg.cfg \
"
