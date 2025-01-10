FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI += " \
        file://0001-dts-allwinner-cubietruck-plus-Enforce-consistent-MMC.patch \
        file://krnl_dbg.cfg \
"
